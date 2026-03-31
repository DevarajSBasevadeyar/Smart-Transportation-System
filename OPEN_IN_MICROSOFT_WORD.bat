@echo off
echo Opening VTU Project Report in Microsoft Word...
echo.

REM Open the HTML file with Microsoft Word
start winword.exe "VTU_PROJECT_REPORT_COMPLETE.html"

echo.
echo If Word doesn't open automatically:
echo 1. Open Microsoft Word manually
echo 2. Click File -^> Open
echo 3. Browse to: VTU_PROJECT_REPORT_COMPLETE.html
echo 4. Select "All Files (*.*)" in file type dropdown
echo 5. Click Open
echo.
echo Then save as .docx format!
echo.
pause
