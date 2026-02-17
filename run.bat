@echo off
setlocal enabledelayedexpansion

:: 1. Clean old classes
if exist "bin" (
    echo [0/2] Cleaning old builds...
    rd /s /q bin
)
mkdir bin

:: 2. Verify Library
if not exist "lib\mysql-connector-j-8.4.0.jar" (
    echo [ERROR] MySQL Driver not found in lib folder!
    pause
    exit /b
)

:: 3. Compile
echo [1/2] Compiling sources...
set "SOURCES="
for /r src %%f in (*.java) do set SOURCES=!SOURCES! "%%f"
javac -d bin -cp "lib\mysql-connector-j-8.4.0.jar" !SOURCES!

if %ERRORLEVEL% NEQ 0 (
    echo [ERROR] Compilation failed.
    pause
    exit /b
)

:: 4. Run
echo [2/2] Launching Electricity Bill Payment System...
java -cp "bin;lib\mysql-connector-j-8.4.0.jar" com.ebps.Main
pause
