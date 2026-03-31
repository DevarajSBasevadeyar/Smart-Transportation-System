@echo off
echo ========================================
echo  Smart College Transport Web Dashboard
echo ========================================
echo.
echo Starting web dashboard...
echo.

REM Try to open in default browser
start "" "login.html"

echo.
echo Dashboard opened in your default browser!
echo.
echo Login Credentials:
echo   Admin: admin / admin123
echo   User:  user / user123
echo.
echo Press any key to close this window...
pause >nul
