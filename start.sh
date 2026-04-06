#!/bin/bash

# Expense Tracker - Quick Start Script for Linux/macOS
# This script helps you start both backend and frontend servers

echo ""
echo "======================================"
echo "  Expense Tracker - Quick Start"
echo "======================================"
echo ""

# Check prerequisites
echo "Checking prerequisites..."

# Check Java
if ! command -v java &> /dev/null; then
    echo "ERROR: Java is not installed or not in PATH"
    echo "Please install Java 17 or higher from https://www.oracle.com/java/technologies/downloads/"
    exit 1
fi

# Check Maven
if ! command -v mvn &> /dev/null; then
    echo "ERROR: Maven is not installed or not in PATH"
    echo "Please install Maven from https://maven.apache.org/"
    exit 1
fi

# Check Node
if ! command -v node &> /dev/null; then
    echo "ERROR: Node.js is not installed or not in PATH"
    echo "Please install Node.js from https://nodejs.org/"
    exit 1
fi

# Check NPM
if ! command -v npm &> /dev/null; then
    echo "ERROR: NPM is not installed or not in PATH"
    exit 1
fi

echo "✓ All prerequisites found!"
echo ""

# Function to handle cleanup on exit
cleanup() {
    echo ""
    echo "======================================"
    echo "       Stopping services..."
    echo "======================================"
    echo ""
    kill $BACKEND_PID 2>/dev/null
    kill $FRONTEND_PID 2>/dev/null
    exit 0
}

# Set trap for cleanup
trap cleanup EXIT INT TERM

# Start Backend
echo "Starting Spring Boot Backend on port 8080..."
cd backend
mvn spring-boot:run &
BACKEND_PID=$!
cd ..
sleep 5

# Start Frontend
echo "Starting React Frontend on port 5173..."
cd frontend
echo "Installing dependencies if needed..."
npm install --silent
npm run dev &
FRONTEND_PID=$!
cd ..

echo ""
echo "======================================"
echo "      Services are starting..."
echo "======================================"
echo ""
echo "Backend:  http://localhost:8080"
echo "Frontend: http://localhost:5173"
echo ""
echo "Opening application in browser..."
sleep 3

# Open in browser (works on macOS and some Linux systems)
if command -v open &> /dev/null; then
    open http://localhost:5173
elif command -v xdg-open &> /dev/null; then
    xdg-open http://localhost:5173
fi

echo ""
echo "======================================"
echo "  Application is ready to use!"
echo "======================================"
echo ""
echo "Press Ctrl+C to stop the servers."
echo ""

# Wait for processes
wait
