# Ollama Installation Script for Windows
Write-Host "🦙 Installing Ollama for Free AI..." -ForegroundColor Green
Write-Host ""

# Check if Ollama is already installed
try {
    $version = ollama --version 2>$null
    if ($version) {
        Write-Host "✅ Ollama is already installed: $version" -ForegroundColor Green
        Write-Host "Skipping installation..." -ForegroundColor Yellow
        exit 0
    }
} catch {
    Write-Host "Ollama not found, proceeding with installation..." -ForegroundColor Yellow
}

Write-Host "Step 1: Downloading Ollama installer..." -ForegroundColor Cyan
$downloadUrl = "https://ollama.ai/download/windows"
$installerPath = "$env:TEMP\ollama-windows-amd64.exe"

try {
    Write-Host "Downloading from: $downloadUrl" -ForegroundColor Gray
    Invoke-WebRequest -Uri $downloadUrl -OutFile $installerPath -UseBasicParsing
    Write-Host "✅ Download completed!" -ForegroundColor Green
} catch {
    Write-Host "❌ Download failed. Please download manually from: https://ollama.ai/download" -ForegroundColor Red
    Write-Host "Then run the installer and come back to this script." -ForegroundColor Yellow
    Read-Host "Press Enter when installation is complete"
}

Write-Host ""
Write-Host "Step 2: Running Ollama installer..." -ForegroundColor Cyan
try {
    Start-Process -FilePath $installerPath -Wait
    Write-Host "✅ Installation completed!" -ForegroundColor Green
} catch {
    Write-Host "❌ Installation failed. Please run the installer manually." -ForegroundColor Red
    Write-Host "Installer location: $installerPath" -ForegroundColor Gray
    Read-Host "Press Enter when installation is complete"
}

Write-Host ""
Write-Host "Step 3: Verifying installation..." -ForegroundColor Cyan
try {
    $version = ollama --version
    Write-Host "✅ Ollama installed successfully: $version" -ForegroundColor Green
} catch {
    Write-Host "❌ Ollama not found in PATH. Please restart your terminal and try again." -ForegroundColor Red
    Write-Host "Or add Ollama to your PATH manually." -ForegroundColor Yellow
    exit 1
}

Write-Host ""
Write-Host "Step 4: Pulling Llama2 model (this may take a few minutes)..." -ForegroundColor Cyan
try {
    ollama pull llama2
    Write-Host "✅ Llama2 model downloaded successfully!" -ForegroundColor Green
} catch {
    Write-Host "❌ Failed to download Llama2 model. You can try again later with: ollama pull llama2" -ForegroundColor Red
}

Write-Host ""
Write-Host "Step 5: Starting Ollama server..." -ForegroundColor Cyan
Write-Host "Starting Ollama in background..." -ForegroundColor Gray
Start-Process -FilePath "ollama" -ArgumentList "serve" -WindowStyle Hidden

Write-Host ""
Write-Host "🎉 Setup Complete!" -ForegroundColor Green
Write-Host ""
Write-Host "Your AI service is now running on: http://localhost:11434" -ForegroundColor Cyan
Write-Host ""
Write-Host "Test it by running:" -ForegroundColor Yellow
Write-Host "curl http://localhost:11434/api/generate -d '{\"model\": \"llama2\", \"prompt\": \"Hello!\", \"stream\": false}'" -ForegroundColor Gray
Write-Host ""
Write-Host "Or visit your app at: http://localhost:3000" -ForegroundColor Cyan
Write-Host ""
Read-Host "Press Enter to continue"

