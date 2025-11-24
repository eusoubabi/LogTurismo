@echo off
REM LogTurismo - Build and Run Script (Windows)
REM This script compiles all Java sources and runs the application

setlocal enabledelayedexpansion

cd /d "%~dp0"

echo.
echo ========================================
echo  LogTurismo - Build and Run
echo ========================================
echo.

REM Check if JDK is available
java -version >nul 2>&1
if errorlevel 1 (
    echo ERROR: Java not found. Please install JDK 21 or newer.
    exit /b 1
)

echo [1] Compiling Java sources...
if exist bin rmdir /s /q bin
mkdir bin

REM Compile all Java files
for /r src %%f in (*.java) do (
    set "files=!files! "%%f""
)

javac -d bin -sourcepath src !files! 2>build_errors.txt
if errorlevel 1 (
    echo COMPILATION FAILED. See build_errors.txt for details.
    type build_errors.txt
    exit /b 1
)
echo [OK] Compilation successful

echo.
echo [2] Creating JAR file...
if not exist manifest.txt (
    (
        echo Main-Class: com.logturismo.Main
        echo.
    ) > manifest.txt
)

jar cfm LogTurismo.jar manifest.txt -C bin . 2>jar_errors.txt
if errorlevel 1 (
    echo JAR creation failed. See jar_errors.txt for details.
    type jar_errors.txt
    exit /b 1
)
echo [OK] JAR created: LogTurismo.jar

echo.
echo [3] Running application...
echo.

java -jar LogTurismo.jar

endlocal
