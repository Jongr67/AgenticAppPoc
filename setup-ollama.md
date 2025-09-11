# 🦙 Setting Up Ollama for Free AI

## Step 1: Install Ollama

### Windows:
1. Download from: https://ollama.ai/download
2. Install the .exe file
3. Open Command Prompt and run: `ollama --version`

### Mac:
```bash
brew install ollama
```

### Linux:
```bash
curl -fsSL https://ollama.ai/install.sh | sh
```

## Step 2: Pull a Model
```bash
# For general AI tasks (recommended)
ollama pull llama2

# For coding tasks
ollama pull codellama

# For smaller/faster model
ollama pull mistral
```

## Step 3: Test Ollama
```bash
# Test the model
ollama run llama2 "Hello, how are you?"
```

## Step 4: Start Ollama Server
```bash
# Start the server (runs on port 11434)
ollama serve
```

## Step 5: Test API
```bash
# Test the API endpoint
curl http://localhost:11434/api/generate -d '{
  "model": "llama2",
  "prompt": "What is artificial intelligence?",
  "stream": false
}'
```

## Next Steps:
Once Ollama is running, I'll help you integrate it into your Spring Boot application!

