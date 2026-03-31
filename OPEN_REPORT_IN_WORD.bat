@echo off
echo ========================================
echo  OPENING VTU PROJECT REPORT IN WORD
echo ========================================
echo.
echo Opening the report document...
echo.

REM Try to open the RTF file in Word
start "" "OPEN_THIS_IN_WORD.rtf"

echo.
echo ========================================
echo  INSTRUCTIONS:
echo ========================================
echo.
echo 1. The document will open in Microsoft Word
echo 2. Click "File" -^> "Save As"
echo 3. Choose format: "Word Document (.docx)"
echo 4. Save with name: "VTU_Project_Report_Final.docx"
echo.
echo 5. Then copy content from these HTML files:
echo    - VTU_PROJECT_REPORT_COMPLETE.html
echo    - REPORT_CHAPTERS_3_TO_7.html
echo.
echo 6. Add your screenshots and diagrams
echo 7. Replace all [placeholders] with your info
echo.
echo ========================================
echo  COMPLETE CONTENT AVAILABLE IN:
echo ========================================
echo.
echo - VTU_PROJECT_REPORT_COMPLETE.html (Chapters 1-3)
echo - REPORT_CHAPTERS_3_TO_7.html (Detailed Ch 3)
echo - VTU_REPORT_CHAPTER2.md (Chapter 2 details)
echo - REPORT_COMPLETION_GUIDE.md (Instructions)
echo.
echo Open these files in a web browser to see
echo the complete formatted content!
echo.
pause
