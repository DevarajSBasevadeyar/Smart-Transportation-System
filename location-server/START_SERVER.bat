@echo off
echo ========================================
echo  Location Tracking Server
echo ========================================
echo.

REM Check if Node.js is installed
where node >nul 2>nul
if %ERRORLEVEL% NEQ 0 (
    echo ERROR: Node.js is not installed!
    echo.
    echo Please install Node.js from: https://nodejs.org/
    echo.
    pause
    exit /b 1
)

echo Node.js found!
echo.

REM Check if node_modules exists
if not exist "node_modules" (
    echo Installing dependencies...
    call npm install
    echo.
)

echo Starting location server...
echo.
echo Server will run on: http://localhost:3000
echo.
echo Keep this window open while tracking!
echo Press Ctrl+C to stop the server
echo.
echo ========================================
echo.

node server.js

pause
