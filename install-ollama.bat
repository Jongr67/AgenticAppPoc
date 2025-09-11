@echo off
echo 🦙 Installing Ollama for Free AI...
echo.

echo Step 1: Downloading Ollama...
echo Please visit: https://ollama.ai/download
echo Download the Windows installer and run it.
echo.
pause

echo Step 2: After installation, let's test Ollama...
ollama --version
if %errorlevel% neq 0 (
    echo ❌ Ollama not found. Please install it first.
    pause
    exit /b 1
)

echo ✅ Ollama is installed!
echo.

echo Step 3: Pulling Llama2 model (this may take a few minutes)...
ollama pull llama2

echo.
echo Step 4: Starting Ollama server...
echo Starting Ollama in background...
start /B ollama serve

echo.
echo ✅ Setup complete!
echo.
echo Your AI service is now running on: http://localhost:11434
echo.
echo Test it by running:
echo curl http://localhost:11434/api/generate -d "{\"model\": \"llama2\", \"prompt\": \"Hello!\", \"stream\": false}"
echo.
echo Or visit your app at: http://localhost:3000
echo.
pause

