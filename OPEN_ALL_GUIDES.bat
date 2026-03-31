@echo off
echo ========================================
echo   OPENING ALL HELPFUL GUIDES
echo ========================================
echo.
echo Opening guides in Notepad...
echo.

start notepad "FINAL_INSTRUCTIONS.txt"
timeout /t 1 /nobreak >nul

start notepad "DO_THIS_NOW.txt"
timeout /t 1 /nobreak >nul

start notepad "FIREBASE_CONSOLE_GUIDE.txt"
timeout /t 1 /nobreak >nul

echo.
echo ✅ All guides opened!
echo.
echo Read them in this order:
echo 1. FINAL_INSTRUCTIONS.txt (overview)
echo 2. DO_THIS_NOW.txt (quick start)
echo 3. FIREBASE_CONSOLE_GUIDE.txt (Firebase setup)
echo.
pause
