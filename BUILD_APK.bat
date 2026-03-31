@echo off
echo ========================================
echo Building Smart College Transport APK
echo ========================================
echo.

cd /d "%~dp0"

echo Cleaning previous builds...
call gradlew clean

echo.
echo Building APK...
call gradlew assembleDebug

echo.
echo ========================================
echo BUILD COMPLETE!
echo ========================================
echo.
echo APK Location:
echo %CD%\app\build\outputs\apk\debug\app-debug.apk
echo.
echo Transfer this APK to your Android phone and install it!
echo.
pause
