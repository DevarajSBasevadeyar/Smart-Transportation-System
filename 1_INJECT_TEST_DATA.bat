@echo off
echo ========================================
echo   FIREBASE TEST DATA INJECTOR
echo   Smart College Transport System
echo ========================================
echo.
echo Opening Firebase test data injector...
echo.
start "" "INJECT_TEST_DATA.html"
echo.
echo ✅ Browser opened with test data injector
echo.
echo INSTRUCTIONS:
echo 1. Click any bus button to add test data
echo 2. Or click "Add All Test Buses" for multiple buses
echo 3. Or click "Start Live Simulation" for moving bus
echo.
echo After adding data:
echo - Open Android Studio
echo - Build and run the app
echo - Login: user / user123
echo - Click on a bus (e.g., KA-63-A-2501)
echo - Click "Track Live"
echo - You should see the bus marker on the map!
echo.
pause
