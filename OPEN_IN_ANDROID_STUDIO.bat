@echo off
REM Open Smart College Transportation System in Android Studio

echo Opening project in Android Studio...
echo.
echo Please wait for Android Studio to start...
echo Then wait for Gradle sync to complete (5-10 minutes first time)
echo.

start "" "C:\Program Files\Android\Android Studio\bin\studio64.exe" "%~dp0"

echo.
echo Android Studio is starting!
echo.
echo Next steps:
echo 1. Wait for Gradle sync to finish
echo 2. Click the green Run button (play icon) at the top
echo 3. Select a device (or create virtual device)
echo 4. App will install and launch!
echo.
echo Login with: admin@college.edu / password123
echo (Create user in Firebase first)
echo.
pause