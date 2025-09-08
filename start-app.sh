#!/bin/bash

echo "Starting Agentic AI Application..."
echo

echo "[1/3] Starting Spring Boot Backend..."
mvn spring-boot:run &
BACKEND_PID=$!

echo "[2/3] Waiting for backend to start..."
sleep 15

echo "[3/3] Starting React Frontend..."
cd frontend
npm start &
FRONTEND_PID=$!

echo
echo "✅ Application started successfully!"
echo
echo "🌐 Frontend: http://localhost:3000"
echo "🔧 Backend:  http://localhost:8080"
echo "📊 Health:   http://localhost:8080/api/v1/ai-agent/health"
echo
echo "Press Ctrl+C to stop both services..."

# Function to cleanup on exit
cleanup() {
    echo
    echo "Stopping services..."
    kill $BACKEND_PID 2>/dev/null
    kill $FRONTEND_PID 2>/dev/null
    exit 0
}

# Set trap to cleanup on script exit
trap cleanup SIGINT SIGTERM

# Wait for user to stop
wait
