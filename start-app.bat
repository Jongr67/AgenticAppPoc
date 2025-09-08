@echo off
echo Starting Agentic AI Application...
echo.

echo [1/3] Starting Spring Boot Backend...
start "Agentic AI Backend" cmd /k "mvn spring-boot:run"

echo [2/3] Waiting for backend to start...
timeout /t 15 /nobreak > nul

echo [3/3] Starting React Frontend...
cd frontend
start "Agentic AI Frontend" cmd /k "npm start"

echo.
echo ✅ Application started successfully!
echo.
echo 🌐 Frontend: http://localhost:3000
echo 🔧 Backend:  http://localhost:8080
echo 📊 Health:   http://localhost:8080/api/v1/ai-agent/health
echo.
echo Press any key to exit...
pause > nul
