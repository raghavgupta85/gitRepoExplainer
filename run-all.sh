#!/bin/bash

# GitHub Repository Explainer - Run All Services Script
# This script starts the backend, frontend, and ensures Ollama is running

set -e

echo "================================"
echo "GitHub Explainer - Start All Services"
echo "================================"
echo ""

# Check if Ollama is running
echo "Checking Ollama status..."
if pgrep -x "ollama" > /dev/null; then
    echo "✓ Ollama is running"
else
    echo "! Ollama is not running. Please start it with:"
    echo "  ollama serve"
    echo ""
    exit 1
fi

echo ""
echo "Starting backend service..."
echo "Backend will run on http://localhost:8080"
echo ""

# Start backend in background
cd github-explainer-backend
mvn spring-boot:run &
BACKEND_PID=$!
cd ..

sleep 5

# Check if backend started
if ps -p $BACKEND_PID > /dev/null 2>&1; then
    echo "✓ Backend started (PID: $BACKEND_PID)"
else
    echo "! Error: Backend failed to start"
    exit 1
fi

echo ""
echo "Starting frontend development server..."
echo "Frontend will run on http://localhost:5173"
echo ""

# Start frontend in background
cd github-explainer-frontend
npm run dev &
FRONTEND_PID=$!
cd ..

sleep 3

# Check if frontend started
if ps -p $FRONTEND_PID > /dev/null 2>&1; then
    echo "✓ Frontend started (PID: $FRONTEND_PID)"
else
    echo "! Error: Frontend failed to start"
    kill $BACKEND_PID
    exit 1
fi

echo ""
echo "================================"
echo "All Services Running!"
echo "================================"
echo ""
echo "Frontend: http://localhost:5173"
echo "Backend:  http://localhost:8080"
echo "Ollama:   http://localhost:11434"
echo ""
echo "Press Ctrl+C to stop all services"
echo ""

# Wait for signals
wait $BACKEND_PID $FRONTEND_PID

echo ""
echo "Services stopped."
echo ""
