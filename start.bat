@echo off
REM Expense Tracker - Quick Start Script for Windows
REM This script helps you start both backend and frontend servers

echo.
echo ======================================
echo  Expense Tracker - Quick Start
echo ======================================
echo.

REM Check if databases setup is done
echo Checking prerequisites...

REM Check Java
java -version >nul 2>&1
if %errorlevel% neq 0 (
    echo ERROR: Java is not installed or not in PATH
    echo Please install Java 17 or higher from https://www.oracle.com/java/technologies/downloads/
    pause
    exit /b 1
)

REM Check Maven
mvn -version >nul 2>&1
if %errorlevel% neq 0 (
    echo ERROR: Maven is not installed or not in PATH
    echo Please install Maven from https://maven.apache.org/
    pause
    exit /b 1
)

REM Check Node
node --version >nul 2>&1
if %errorlevel% neq 0 (
    echo ERROR: Node.js is not installed or not in PATH
    echo Please install Node.js from https://nodejs.org/
    pause
    exit /b 1
)

REM Check NPM
npm --version >nul 2>&1
if %errorlevel% neq 0 (
    echo ERROR: NPM is not installed or not in PATH
    pause
    exit /b 1
)

echo ✓ All prerequisites found!
echo.

REM Start Backend
echo Starting Spring Boot Backend on port 8080...
cd backend
start cmd /k "mvn spring-boot:run"
cd ..
timeout /t 5 /nobreak

REM Start Frontend
echo Starting React Frontend on port 5173...
cd frontend
echo Installing dependencies if needed...
npm install --silent
start cmd /k "npm run dev"
cd ..

echo.
echo ======================================
echo       Services are starting...
echo ======================================
echo.
echo Backend:  http://localhost:8080
echo Frontend: http://localhost:5173
echo.
echo Opening application in browser...
timeout /t 3 /nobreak

REM Open in browser
start http://localhost:5173

echo.
echo ======================================
echo    Application is ready to use!
echo ======================================
echo.
echo To stop the servers, close the command windows.
echo.
pause
