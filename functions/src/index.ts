import * as functions from "firebase-functions";
import * as admin from "firebase-admin";

admin.initializeApp();

interface BusLocation {
  busId: string;
  lat: number;
  lng: number;
  timestamp: number;
  speed: number;
}

interface RouteGeofence {
  routeId: string;
  name: string;
  pathCoords: Array<{lat: number; lng: number}>;
}

interface OperationAlert {
  busNo: string;
  type: "OVERSPEEDING" | "ROUTE_DEVIATION" | "PROLONGED_STOP";
  timestamp: number;
  location: {lat: number; lng: number};
  details: string;
}

// Speed limit in km/h
const SPEED_LIMIT = 40;
// Route deviation threshold in meters
const ROUTE_DEVIATION_THRESHOLD = 100;
// Prolonged stop threshold in minutes
const PROLONGED_STOP_THRESHOLD = 15;

/**
 * Cloud Function that triggers on bus location updates
 * Performs safety checks and logs alerts
 */
export const monitorBusLocation = functions.database
  .ref("/live_bus_locations/{busId}")
  .onWrite(async (change, context) => {
    const busId = context.params.busId;
    const newLocation = change.after.val() as BusLocation;

    if (!newLocation) {
      return null; // Location was deleted
    }

    const alerts: OperationAlert[] = [];

    try {
      // Check for overspeeding
      if (newLocation.speed > SPEED_LIMIT) {
        alerts.push({
          busNo: busId,
          type: "OVERSPEEDING",
          timestamp: Date.now(),
          location: {lat: newLocation.lat, lng: newLocation.lng},
          details: `Bus was traveling at ${newLocation.speed} km/h. Speed limit: ${SPEED_LIMIT} km/h.`,
        });
      }

      // Check for route deviation
      const routeDeviation = await checkRouteDeviation(busId, newLocation);
      if (routeDeviation) {
        alerts.push(routeDeviation);
      }

      // Check for prolonged stoppage
      const prolongedStop = await checkProlongedStop(busId, newLocation);
      if (prolongedStop) {
        alerts.push(prolongedStop);
      }

      // Save alerts to Firestore
      const batch = admin.firestore().batch();
      alerts.forEach((alert) => {
        const alertRef = admin.firestore().collection("operation_alerts").doc();
        batch.set(alertRef, alert);
      });

      if (alerts.length > 0) {
        await batch.commit();
        console.log(`Logged ${alerts.length} alerts for bus ${busId}`);
      }

      return null;
    } catch (error) {
      console.error("Error monitoring bus location:", error);
      return null;
    }
  });

/**
 * Check if bus has deviated from its designated route
 */
async function checkRouteDeviation(
  busId: string,
  location: BusLocation
): Promise<OperationAlert | null> {
  try {
    // Get route geofence for this bus
    const routeSnapshot = await admin.firestore()
      .collection("route_geofences")
      .where("routeId", "==", busId)
      .limit(1)
      .get();

    if (routeSnapshot.empty) {
      return null; // No geofence defined for this bus
    }

    const routeData = routeSnapshot.docs[0].data() as RouteGeofence;
    const pathCoords = routeData.pathCoords;

    if (!pathCoords || pathCoords.length === 0) {
      return null;
    }

    // Calculate minimum distance to route path
    let minDistance = Number.MAX_VALUE;
    for (let i = 0; i < pathCoords.length - 1; i++) {
      const distance = distanceToLineSegment(
        {lat: location.lat, lng: location.lng},
        pathCoords[i],
        pathCoords[i + 1]
      );
      minDistance = Math.min(minDistance, distance);
    }

    if (minDistance > ROUTE_DEVIATION_THRESHOLD) {
      return {
        busNo: busId,
        type: "ROUTE_DEVIATION",
        timestamp: Date.now(),
        location: {lat: location.lat, lng: location.lng},
        details: `Bus deviated ${Math.round(minDistance)}m from designated route. Threshold: ${ROUTE_DEVIATION_THRESHOLD}m.`,
      };
    }

    return null;
  } catch (error) {
    console.error("Error checking route deviation:", error);
    return null;
  }
}

/**
 * Check if bus has been stopped for too long at non-designated location
 */
async function checkProlongedStop(
  busId: string,
  currentLocation: BusLocation
): Promise<OperationAlert | null> {
  try {
    // Get previous location from database
    const previousSnapshot = await admin.database()
      .ref(`/bus_location_history/${busId}`)
      .orderByKey()
      .limitToLast(1)
      .once("value");

    if (!previousSnapshot.exists()) {
      // Store current location as first entry
      await admin.database()
        .ref(`/bus_location_history/${busId}/${currentLocation.timestamp}`)
        .set(currentLocation);
      return null;
    }

    const previousData = previousSnapshot.val();
    const previousTimestamp = Object.keys(previousData)[0];
    const previousLocation = previousData[previousTimestamp] as BusLocation;

    // Calculate distance moved
    const distanceMoved = calculateDistance(
      {lat: previousLocation.lat, lng: previousLocation.lng},
      {lat: currentLocation.lat, lng: currentLocation.lng}
    );

    // If bus hasn't moved significantly (less than 50 meters)
    if (distanceMoved < 50) {
      const timeDiff = (currentLocation.timestamp - previousLocation.timestamp) / (1000 * 60); // minutes

      if (timeDiff > PROLONGED_STOP_THRESHOLD) {
        // Check if this is a designated bus stop (simplified check)
        const isDesignatedStop = await isAtDesignatedBusStop(currentLocation);

        if (!isDesignatedStop) {
          return {
            busNo: busId,
            type: "PROLONGED_STOP",
            timestamp: Date.now(),
            location: {lat: currentLocation.lat, lng: currentLocation.lng},
            details: `Bus stopped for ${Math.round(timeDiff)} minutes at non-designated location. Threshold: ${PROLONGED_STOP_THRESHOLD} minutes.`,
          };
        }
      }
    }

    // Update location history
    await admin.database()
      .ref(`/bus_location_history/${busId}/${currentLocation.timestamp}`)
      .set(currentLocation);

    return null;
  } catch (error) {
    console.error("Error checking prolonged stop:", error);
    return null;
  }
}

/**
 * Calculate distance between two points in meters
 */
function calculateDistance(
  point1: {lat: number; lng: number},
  point2: {lat: number; lng: number}
): number {
  const R = 6371e3; // Earth's radius in meters
  const φ1 = (point1.lat * Math.PI) / 180;
  const φ2 = (point2.lat * Math.PI) / 180;
  const Δφ = ((point2.lat - point1.lat) * Math.PI) / 180;
  const Δλ = ((point2.lng - point1.lng) * Math.PI) / 180;

  const a = Math.sin(Δφ / 2) * Math.sin(Δφ / 2) +
    Math.cos(φ1) * Math.cos(φ2) * Math.sin(Δλ / 2) * Math.sin(Δλ / 2);
  const c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));

  return R * c;
}

/**
 * Calculate distance from point to line segment
 */
function distanceToLineSegment(
  point: {lat: number; lng: number},
  lineStart: {lat: number; lng: number},
  lineEnd: {lat: number; lng: number}
): number {
  const A = point.lat - lineStart.lat;
  const B = point.lng - lineStart.lng;
  const C = lineEnd.lat - lineStart.lat;
  const D = lineEnd.lng - lineStart.lng;

  const dot = A * C + B * D;
  const lenSq = C * C + D * D;
  let param = -1;
  if (lenSq !== 0) {
    param = dot / lenSq;
  }

  let xx: number;
  let yy: number;

  if (param < 0) {
    xx = lineStart.lat;
    yy = lineStart.lng;
  } else if (param > 1) {
    xx = lineEnd.lat;
    yy = lineEnd.lng;
  } else {
    xx = lineStart.lat + param * C;
    yy = lineStart.lng + param * D;
  }

  return calculateDistance(point, {lat: xx, lng: yy});
}

/**
 * Check if bus is at a designated bus stop
 * This is a simplified implementation - in reality, you'd have a collection of bus stops
 */
async function isAtDesignatedBusStop(location: BusLocation): Promise<boolean> {
  try {
    // Get all bus stops from Firestore
    const stopsSnapshot = await admin.firestore()
      .collection("bus_stops")
      .get();

    if (stopsSnapshot.empty) {
      return false;
    }

    // Check if bus is within 50 meters of any bus stop
    for (const doc of stopsSnapshot.docs) {
      const stopData = doc.data();
      const distance = calculateDistance(
        {lat: location.lat, lng: location.lng},
        {lat: stopData.lat, lng: stopData.lng}
      );

      if (distance <= 50) {
        return true;
      }
    }

    return false;
  } catch (error) {
    console.error("Error checking designated bus stops:", error);
    return false;
  }
}