@echo off
echo Opening SmartCollegeTransport in Android Studio...
echo.

REM Get the current directory
set PROJECT_PATH=%~dp0

REM Remove trailing backslash
set PROJECT_PATH=%PROJECT_PATH:~0,-1%

echo Project path: %PROJECT_PATH%
echo.

REM Open Android Studio with the project
start "" "C:\Program Files\Android\Android Studio\bin\studio64.exe" "%PROJECT_PATH%"

echo.
echo Android Studio is opening with your project...
echo.
echo If it doesn't load automatically:
echo 1. Click File -^> Open
echo 2. Navigate to: %PROJECT_PATH%
echo 3. Click OK
echo.
pause