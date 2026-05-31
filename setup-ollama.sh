#!/bin/bash

# GitHub Repository Explainer - Ollama Setup Script
# This script installs Ollama and pulls the llama3 model

set -e

echo "================================"
echo "Ollama & AI Model Setup"
echo "================================"
echo ""

# Check for curl
if ! command -v curl &> /dev/null; then
    echo "curl is required. Installing..."
    sudo apt-get update
    sudo apt-get install -y curl
fi

# Check if Ollama is already installed
if command -v ollama &> /dev/null; then
    echo "✓ Ollama is already installed"
    ollama_version=$(ollama --version)
    echo "  Version: $ollama_version"
else
    echo "Installing Ollama..."
    curl -fsSL https://ollama.ai/install.sh | sh
fi

echo ""
echo "Starting Ollama service..."
echo ""
echo "Note: Ollama will start in the background."
echo "This may take a moment..."
echo ""

# Try to start ollama if it's not already running
if ! pgrep -x "ollama" > /dev/null; then
    echo "Starting ollama service..."
    nohup ollama serve > /tmp/ollama.log 2>&1 &
    sleep 5
fi

echo "Checking if Ollama is running..."
if pgrep -x "ollama" > /dev/null; then
    echo "✓ Ollama is running"
else
    echo "! Warning: Ollama may not have started properly"
    echo "  Try running: ollama serve"
fi

echo ""
echo "Pulling llama3 model..."
echo "This may take several minutes (model is ~4.7GB)..."
echo ""

ollama pull llama3

echo ""
echo "================================"
echo "Ollama Setup Complete!"
echo "================================"
echo ""
echo "Ollama is now running and llama3 model is downloaded."
echo ""
echo "Verify Ollama is working:"
echo "  curl http://localhost:11434/api/tags"
echo ""
echo "Keep Ollama running in the background while using the application."
echo "If Ollama stops, restart it with:"
echo "  ollama serve"
echo ""
