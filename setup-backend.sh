#!/bin/bash

# GitHub Repository Explainer - Backend Setup Script
# This script sets up the Spring Boot backend

set -e

echo "================================"
echo "GitHub Explainer Backend Setup"
echo "================================"
echo ""

# Check for Java
echo "Checking for Java 17+..."
if ! command -v java &> /dev/null; then
    echo "Java is not installed. Installing Java 17..."
    sudo apt-get update
    sudo apt-get install -y openjdk-17-jdk-headless
else
    java_version=$(java -version 2>&1 | grep -i version | head -1)
    echo "✓ Found: $java_version"
fi

# Check for Maven
echo ""
echo "Checking for Maven..."
if ! command -v mvn &> /dev/null; then
    echo "Maven is not installed. Installing Maven..."
    sudo apt-get install -y maven
else
    maven_version=$(mvn -v | head -1)
    echo "✓ Found: $maven_version"
fi

# Navigate to backend directory
cd github-explainer-backend

echo ""
echo "Building Backend with Maven..."
echo "This may take a few minutes..."
mvn clean package -DskipTests

echo ""
echo "================================"
echo "Backend Setup Complete!"
echo "================================"
echo ""
echo "To run the backend, execute:"
echo "  cd github-explainer-backend"
echo "  mvn spring-boot:run"
echo ""
echo "The backend will be available at: http://localhost:8080"
echo ""
