#!/bin/bash

# GitHub Repository Explainer - Frontend Setup Script
# This script sets up the React + Vite frontend

set -e

echo "================================"
echo "GitHub Explainer Frontend Setup"
echo "================================"
echo ""

# Check for Node.js
echo "Checking for Node.js..."
if ! command -v node &> /dev/null; then
    echo "Node.js is not installed. Installing Node.js 18+..."
    curl -fsSL https://deb.nodesource.com/setup_18.x | sudo -E bash -
    sudo apt-get install -y nodejs
else
    node_version=$(node -v)
    npm_version=$(npm -v)
    echo "✓ Found Node.js: $node_version"
    echo "✓ Found npm: $npm_version"
fi

# Navigate to frontend directory
cd github-explainer-frontend

echo ""
echo "Installing dependencies..."
npm install

echo ""
echo "Creating .env.local file..."
if [ ! -f .env.local ]; then
    cp .env.example .env.local
    echo "✓ Created .env.local (using defaults)"
else
    echo "✓ .env.local already exists"
fi

echo ""
echo "================================"
echo "Frontend Setup Complete!"
echo "================================"
echo ""
echo "To run the frontend development server, execute:"
echo "  cd github-explainer-frontend"
echo "  npm run dev"
echo ""
echo "The frontend will be available at: http://localhost:5173"
echo ""
echo "To build for production, run:"
echo "  npm run build"
echo ""
