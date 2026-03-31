package com.college.smarttransport.data.models

data class OperationAlert(
    val id: String = "",
    val busNo: String = "",
    val type: AlertType = AlertType.OVERSPEEDING,
    val timestamp: Long = 0L,
    val location: LatLng = LatLng(),
    val details: String = ""
)

enum class AlertType {
    OVERSPEEDING,
    ROUTE_DEVIATION,
    PROLONGED_STOP
}