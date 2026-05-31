# GitHub Explainer - Backend

Spring Boot REST API backend for the GitHub Repository Explainer application.

## 🏗️ Architecture

### Components

- **RepoController**: REST endpoints for repository analysis and chat
- **RepositoryAnalyzerService**: Coordinates analysis workflow
- **GitHubService**: Fetches repository data from GitHub API
- **OllamaService**: Communicates with local Ollama instance
- **PromptBuilder**: Generates optimized prompts for AI analysis

### Data Flow

```
HTTP Request
    ↓
RepoController
    ↓
RepositoryAnalyzerService
    ├→ GitHubService (fetch repo files)
    ├→ OllamaService (analyze with AI)
    └→ Data Processing
    ↓
HTTP Response (JSON)
```

## 🚀 Quick Start

### Prerequisites

- Java 17+
- Maven 3.6+
- Ollama running on `http://localhost:11434`

### Build

```bash
mvn clean package
```

### Run

```bash
mvn spring-boot:run
```

Backend will be available at `http://localhost:8080`

## 📚 API Endpoints

### POST /api/repo/analyze

Analyze a GitHub repository.

**Request:**
```json
{
  "repositoryUrl": "https://github.com/owner/repo"
}
```

**Response:**
```json
{
  "repositoryName": "repo",
  "repositoryUrl": "https://github.com/owner/repo",
  "description": "Repository description",
  "explanation": "AI-generated explanation of what the repository does...",
  "techStack": ["Java", "Spring Boot", "Maven"],
  "architecture": {
    "Pattern": "MVC",
    "Build System": "Maven"
  },
  "setupInstructions": "Detailed setup instructions...",
  "analysisTime": 45000
}
```

### POST /api/repo/chat

Chat with AI about a repository.

**Request:**
```json
{
  "owner": "facebook",
  "repo": "react",
  "message": "How do I run this project?",
  "repositoryContext": "Repository analysis data..."
}
```

**Response:**
```json
{
  "message": "To run this project...",
  "owner": "facebook",
  "repo": "react",
  "responseTime": 12000
}
```

### GET /api/health

Check backend health.

**Response:**
```json
{
  "status": "ok",
  "timestamp": 1234567890,
  "service": "GitHub Explainer Backend",
  "version": "1.0.0"
}
```

### GET /api/health/ollama

Check Ollama status.

**Response:**
```json
{
  "ollama_available": true,
  "model": "llama3",
  "status": "ok",
  "models": "llama3, ..."
}
```

## 🔧 Configuration

Edit `src/main/resources/application.properties`:

```properties
# Server
server.port=8080

# Ollama Configuration
ollama.api.url=http://localhost:11434
ollama.model.name=llama3

# GitHub API
github.api.base=https://api.github.com

# Logging
logging.level.com.explainer=INFO
logging.level.org.springframework.web=DEBUG
```

## 📦 Dependencies

- **Spring Boot 3.1.5** - Web framework
- **Spring Web** - REST API support
- **Lombok** - Reduce boilerplate
- **Jackson** - JSON processing
- **Spring WebFlux** - Reactive HTTP client

## 🧪 Testing

### Check Backend Health

```bash
curl http://localhost:8080/api/health
```

### Check Ollama Connection

```bash
curl http://localhost:8080/api/health/ollama
```

### Test Repository Analysis

```bash
curl -X POST http://localhost:8080/api/repo/analyze \
  -H "Content-Type: application/json" \
  -d '{"repositoryUrl": "https://github.com/facebook/react"}'
```

## 🐛 Troubleshooting

### Ollama Connection Error

1. Ensure Ollama is running:
   ```bash
   curl http://localhost:11434/api/tags
   ```
2. Check `application.properties` has correct Ollama URL

### Java Version Error

Ensure Java 17+:
```bash
java -version
```

### Port 8080 Already in Use

Change port in `application.properties`:
```properties
server.port=8081
```

## 📁 Project Structure

```
src/
├── main/
│   ├── java/com/explainer/
│   │   ├── GitHubExplainerApplication.java
│   │   ├── controller/
│   │   │   ├── RepoController.java
│   │   │   └── HealthController.java
│   │   ├── service/
│   │   │   ├── GitHubService.java
│   │   │   ├── OllamaService.java
│   │   │   └── RepositoryAnalyzerService.java
│   │   ├── dto/
│   │   │   ├── RepoAnalyzeRequest.java
│   │   │   ├── RepoAnalyzeResponse.java
│   │   │   ├── ChatRequest.java
│   │   │   ├── ChatResponse.java
│   │   │   └── GitHubFileNode.java
│   │   └── util/
│   │       └── PromptBuilder.java
│   └── resources/
│       └── application.properties
└── test/
    └── java/com/explainer/
```

## 🎯 Implementation Details

### GitHub File Fetching

- Fetches README, configuration files, and source code
- Filters out: node_modules, build artifacts, lock files
- Respects GitHub API rate limits (60 requests/hour for public repos)

### AI Analysis

- Uses direct prompting (no RAG or embeddings)
- Generates context-aware responses
- Supports multiple types of analysis:
  - Repository explanation
  - Architecture analysis
  - Technology stack detection
  - Setup instructions
  - Chat responses

### Error Handling

- Validates input URLs
- Handles missing repositories gracefully
- Manages Ollama connection failures
- Provides descriptive error messages

## 🔐 Security Considerations

- No authentication required (public repositories only)
- Rate limiting recommended for production
- GitHub API token not stored (optional for higher limits)
- No sensitive data persisted

## 📈 Performance Notes

- First analysis: 45-120 seconds (model loading)
- Subsequent analyses: 15-45 seconds
- File fetching: Typically < 5 seconds
- AI inference: Depends on system resources
- Frontend caching recommended for production

## 🚀 Production Deployment

### Prerequisites
- Java 17 LTS
- Sufficient RAM (8GB+ recommended)
- HTTPS reverse proxy (Nginx/Apache)
- Docker (optional)

### Deployment Steps

1. Build production JAR:
   ```bash
   mvn clean package -DskipTests -Dspring.profiles.active=prod
   ```

2. Run with production settings:
   ```bash
   java -jar target/github-explainer-backend-1.0.0.jar
   ```

3. Configure reverse proxy for CORS and HTTPS

4. Monitor logs and health endpoints

## 📝 License

MIT License - See LICENSE file for details
