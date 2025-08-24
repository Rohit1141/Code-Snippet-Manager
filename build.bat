@echo off
echo ========================================
echo    Code Snippet Manager - Build Script
echo ========================================
echo.

echo Compiling Java files...
javac -encoding UTF-8 *.java

if %ERRORLEVEL% EQU 0 (
    echo.
    echo ✓ Compilation successful!
    echo.
    echo Choose an option:
    echo 1. Run the main application
    echo 2. Run the demo version
    echo 3. Exit
    echo.
    set /p choice="Enter your choice (1-3): "
    
    if "%choice%"=="1" (
        echo.
        echo Starting Code Snippet Manager...
        java CodeSnippetManager
    ) else if "%choice%"=="2" (
        echo.
        echo Starting Demo version...
        java Demo
    ) else if "%choice%"=="3" (
        echo Exiting...
        exit /b 0
    ) else (
        echo Invalid choice. Exiting...
        exit /b 1
    )
) else (
    echo.
    echo ✗ Compilation failed!
    echo Please check for syntax errors in your Java files.
    pause
    exit /b 1
)

pause
