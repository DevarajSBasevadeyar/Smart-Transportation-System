@echo off
echo ========================================
echo   DEPLOY FIREBASE RULES
echo   Smart College Transport System
echo ========================================
echo.
echo This will deploy Firebase Realtime Database rules
echo.
echo MANUAL STEPS (Firebase CLI not available):
echo.
echo 1. Open: https://console.firebase.google.com
echo 2. Select: smart-college-transport project
echo 3. Click: Realtime Database (left menu)
echo 4. Click: Rules tab (top)
echo 5. Replace with these rules:
echo.
echo {
echo   "rules": {
echo     "busLocations": {
echo       ".read": true,
echo       ".write": true
echo     },
echo     "routes": {
echo       ".read": true,
echo       ".write": "auth != null"
echo     }
echo   }
echo }
echo.
echo 6. Click: Publish
echo.
echo ✅ Rules allow public read/write for busLocations
echo ✅ This enables real-time tracking without authentication
echo.
pause
