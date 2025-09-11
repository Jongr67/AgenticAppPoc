#!/bin/bash

echo "Setting OpenAI API Key for Agentic AI Application..."
echo

export OPENAI_API_KEY="your-openai-api-key-here"

echo "✅ API Key set successfully!"
echo
echo "🔑 API Key: ${OPENAI_API_KEY:0:20}..."
echo
echo "🚀 You can now start the application with:"
echo "   ./start-app.sh"
echo
echo "📊 Or test the API directly:"
echo "   curl http://localhost:8080/api/v1/simple/test-gpt4"
echo

