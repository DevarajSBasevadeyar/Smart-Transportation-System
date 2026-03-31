@echo off
REM Test Runner for Smart College Transportation System - Windows

echo 🧪 Smart College Transport System Tests
echo =======================================

REM Check if Node.js is installed
node --version >nul 2>&1
if %errorlevel% neq 0 (
    echo ❌ Node.js is not installed. Please install Node.js first.
    pause
    exit /b 1
)

echo 🚀 Starting test system...
echo.
echo This will:
echo 1. Set up test data in Firebase
echo 2. Simulate bus movements
echo 3. Generate safety alerts
echo.
echo Press Ctrl+C to stop the simulation
echo.

node test_system.js

pause