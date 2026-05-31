# GitHub Repository Explainer & AI Chatbot

An intelligent web application that analyzes GitHub repositories and provides AI-powered insights. Use natural language to understand any open-source project, explore its tech stack, get setup instructions, and chat with an AI about the repository.

## 🎯 Features

- **Repository Analysis**: Get AI-generated summaries of what any GitHub repository does
- **Tech Stack Detection**: Automatically identify all technologies and frameworks used
- **Architecture Analysis**: Understand the project structure and design patterns
- **Setup Instructions**: Receive detailed step-by-step guides to run projects
- **AI Chatbot**: Ask follow-up questions and get intelligent answers about repositories
- **No Rate Limits**: Analyze unlimited repositories without authentication
- **Responsive Design**: Works seamlessly on desktop, tablet, and mobile devices

## 🏗️ Architecture

### System Overview

```
┌─────────────────────────────────────────────────────────────┐
│                    User Browser                              │
│  ┌──────────────────────────────────────────────────────┐   │
│  │         React + Vite (Frontend)                      │   │
│  │  - Home Page                                         │   │
│  │  - Repository Analyzer                              │   │
│  │  - Results Dashboard                                │   │
│  │  - AI Chat Interface                                │   │
│  └────────────────┬─────────────────────────────────────┘   │
└─────────────────┼──────────────────────────────────────────┘
                  │ HTTP Requests
                  ▼
┌─────────────────────────────────────────────────────────────┐
│        Spring Boot REST API Backend (Java 17)               │
│  ┌──────────────────────────────────────────────────────┐   │
│  │  Controllers                                         │   │
│  │  - RepoController (/api/repo/analyze, /chat)       │   │
│  │  - HealthController (/api/health)                  │   │
│  └──────────────────────────────────────────────────────┘   │
│  ┌──────────────────────────────────────────────────────┐   │
│  │  Services                                            │   │
│  │  - GitHubService (fetch repo files)                │   │
│  │  - OllamaService (AI inference)                    │   │
│  │  - RepositoryAnalyzerService (coordination)        │   │
│  └──────────────────────────────────────────────────────┘   │
└─────────────┬───────────────────────────────┬────────────────┘
              │                               │
              ▼                               ▼
    ┌──────────────────────┐      ┌─────────────────────┐
    │   GitHub API         │      │   Ollama API        │
    │                      │      │   (llama3 model)    │
    │ - Fetch README       │      │                     │
    │ - Fetch config files │      │ - Generate analysis │
    │ - Fetch source code  │      │ - Chat responses    │
    └──────────────────────┘      └─────────────────────┘
```

### Tech Stack

**Frontend**
- React 18 with TypeScript
- Vite for fast development and building
- React Router for navigation
- Axios for HTTP requests
- CSS3 for styling (mobile-responsive)

**Backend**
- Java 17 (LTS)
- Spring Boot 3.1.5
- Maven for dependency management
- Spring Web for REST API
- Lombok for reducing boilerplate
- Jackson for JSON serialization

**AI & External APIs**
- Ollama with llama3 model (local LLM)
- GitHub REST API v3
- RestTemplate for HTTP calls

## 📋 Prerequisites

Before you begin, ensure you have:

- **Linux/Zorin OS** system (or any Debian-based Linux)
- **Sudo access** for installing packages
- **Internet connection** for downloading dependencies and models
- **At least 10GB of free disk space** (for Ollama model)
- **At least 4GB of RAM** (8GB+ recommended)

## 🚀 Quick Start

### 1. Clone the Repository

```bash
git clone https://github.com/yourusername/github-explainer.git
cd github-explainer
```

### 2. Make Setup Scripts Executable

```bash
chmod +x setup-backend.sh
chmod +x setup-frontend.sh
chmod +x setup-ollama.sh
chmod +x run-all.sh
```

### 3. Setup Ollama and AI Model (Required First)

```bash
./setup-ollama.sh
```

This will:
- Install Ollama
- Download the llama3 model (~4.7GB)
- Start the Ollama service

**Keep Ollama running** - do not close this terminal!

### 4. In a New Terminal: Setup Backend

```bash
./setup-backend.sh
```

This will:
- Check for Java 17 (install if needed)
- Check for Maven (install if needed)
- Build the Spring Boot application

### 5. In Another Terminal: Setup Frontend

```bash
./setup-frontend.sh
```

This will:
- Check for Node.js (install if needed)
- Install npm dependencies
- Create `.env.local` with default configuration

### 6. Run All Services

```bash
./run-all.sh
```

Or manually in separate terminals:

**Terminal 1 (Ollama - already running)**
```bash
ollama serve
```

**Terminal 2 (Backend)**
```bash
cd github-explainer-backend
mvn spring-boot:run
```

**Terminal 3 (Frontend)**
```bash
cd github-explainer-frontend
npm run dev
```

### 7. Access the Application

Open your browser and navigate to:
```
http://localhost:5173
```

## 📖 Usage

### Analyze a Repository

1. Click "Analyze Repository" or go to `/analyze`
2. Enter a GitHub repository URL:
   - Example: `https://github.com/facebook/react`
   - Or: `github.com/microsoft/vscode`
3. Wait for the AI analysis (usually 30-120 seconds)
4. View the results:
   - Repository overview
   - Technology stack
   - Setup instructions
   - Architecture analysis

### Chat with the AI

1. After analyzing a repository, scroll to the chat section
2. Ask questions like:
   - "How do I run this project?"
   - "What are the main features?"
   - "Which databases does this use?"
   - "How is authentication implemented?"
3. The AI will provide context-aware answers based on the repository

### Sample Repositories to Try

Great starting points for testing:

- **facebook/react** - JavaScript UI library
- **microsoft/vscode** - Code editor
- **kubernetes/kubernetes** - Container orchestration
- **golang/go** - Programming language
- **netflix/conductor** - Workflow orchestration
- **tensorflow/tensorflow** - Machine learning framework
- **rust-lang/rust** - Programming language

## 🔧 Configuration

### Backend Configuration

Edit `github-explainer-backend/src/main/resources/application.properties`:

```properties
server.port=8080                           # Backend port
ollama.api.url=http://localhost:11434      # Ollama API endpoint
ollama.model.name=llama3                   # AI model name
```

### Frontend Configuration

Create/edit `github-explainer-frontend/.env.local`:

```properties
VITE_API_URL=http://localhost:8080         # Backend API URL
```

## 📦 API Documentation

### Analyze Repository

**Endpoint:** `POST /api/repo/analyze`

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
  "explanation": "AI-generated explanation...",
  "techStack": ["Java", "Spring Boot", "Maven"],
  "architecture": {
    "Pattern": "MVC",
    "Build System": "Maven"
  },
  "setupInstructions": "Step-by-step setup...",
  "analysisTime": 45000
}
```

### Chat About Repository

**Endpoint:** `POST /api/repo/chat`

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

### Health Check

**Endpoint:** `GET /api/health`

**Endpoint:** `GET /api/health/ollama`

## 🛠️ Troubleshooting

### Issue: "Ollama is not available"

**Solution:**
1. Check if Ollama is running:
   ```bash
   curl http://localhost:11434/api/tags
   ```
2. If not running, start it:
   ```bash
   ollama serve
   ```
3. Verify the llama3 model is installed:
   ```bash
   ollama list
   ```

### Issue: "Connection refused" (backend)

**Solution:**
1. Ensure Java 17+ is installed: `java -version`
2. Check if port 8080 is available: `lsof -i :8080`
3. Run backend manually: `cd github-explainer-backend && mvn spring-boot:run`

### Issue: "npm: command not found"

**Solution:**
1. Install Node.js:
   ```bash
   curl -fsSL https://deb.nodesource.com/setup_18.x | sudo -E bash -
   sudo apt-get install -y nodejs
   ```
2. Verify: `node --version && npm --version`

### Issue: Analysis is very slow

**Solution:**
1. Check system resources: `free -h` and `top`
2. Ensure Ollama has enough memory (at least 4GB recommended)
3. First analysis is slower due to model loading; subsequent analyses are faster

### Issue: "CORS" errors in browser console

**Solution:**
1. Verify backend is running on correct port (8080)
2. Check `VITE_API_URL` is set correctly in `.env.local`
3. Ensure no firewall is blocking the connection

## 🧪 Testing

### Manual Testing Checklist

- [ ] Home page loads correctly
- [ ] Analyze page accepts repository URLs
- [ ] Analysis completes successfully
- [ ] Results display correctly
- [ ] Chat interface works
- [ ] Can send messages and receive responses
- [ ] About page displays information
- [ ] Navigation between pages works
- [ ] Mobile responsiveness works

### Sample Test Cases

```
1. Valid public repository → Should analyze successfully
2. Invalid URL → Should show error message
3. Private repository → Should show access error
4. Very large repository → Should handle gracefully
5. Chat with follow-up questions → Should maintain context
```

## 📚 Project Structure

```
github-explainer/
├── github-explainer-backend/          # Spring Boot backend
│   ├── src/main/java/com/explainer/
│   │   ├── controller/
│   │   │   ├── RepoController.java
│   │   │   └── HealthController.java
│   │   ├── service/
│   │   │   ├── GitHubService.java
│   │   │   ├── OllamaService.java
│   │   │   └── RepositoryAnalyzerService.java
│   │   ├── dto/                       # Data Transfer Objects
│   │   ├── util/                      # Utilities (PromptBuilder)
│   │   └── GitHubExplainerApplication.java
│   ├── src/main/resources/
│   │   └── application.properties     # Configuration
│   └── pom.xml                         # Maven dependencies
│
├── github-explainer-frontend/         # React + Vite frontend
│   ├── src/
│   │   ├── pages/
│   │   │   ├── Home.tsx
│   │   │   ├── AnalyzeRepository.tsx
│   │   │   ├── RepositoryResult.tsx
│   │   │   └── About.tsx
│   │   ├── components/
│   │   │   ├── Navbar.tsx
│   │   │   ├── RepositoryUrlForm.tsx
│   │   │   ├── LoadingSpinner.tsx
│   │   │   ├── ErrorMessage.tsx
│   │   │   ├── ChatWindow.tsx
│   │   │   ├── ChatInput.tsx
│   │   │   └── MessageBubble.tsx
│   │   ├── services/
│   │   │   └── api.ts
│   │   ├── types/
│   │   │   └── index.ts
│   │   ├── App.tsx
│   │   └── main.tsx
│   ├── index.html
│   ├── package.json
│   ├── vite.config.ts
│   └── tsconfig.json
│
├── setup-backend.sh
├── setup-frontend.sh
├── setup-ollama.sh
├── run-all.sh
└── README.md
```

## 🎓 Learning Resources

This project demonstrates:

- **Frontend**: React hooks, React Router, component composition, state management
- **Backend**: Spring Boot REST API, service layer pattern, dependency injection
- **Integration**: HTTP client communication, JSON serialization, API design
- **AI**: Prompt engineering, LLM integration, context-aware responses
- **DevOps**: Shell scripting, environment setup, multi-service coordination

## 🤝 Contributing

Contributions are welcome! Areas for improvement:

- [ ] Dark mode toggle
- [ ] Repository file tree viewer
- [ ] Export analysis as PDF
- [ ] Save analysis history
- [ ] Rate limiting and caching
- [ ] Support for private repositories (with token)
- [ ] Additional AI models
- [ ] Docker containerization
- [ ] Database integration for history
- [ ] Web deployment (Vercel, Heroku, etc.)

## 📝 License

This project is open source and available under the MIT License.

## 🚀 Future Improvements

### Short Term
- [ ] Add dark mode
- [ ] Implement caching for analysis results
- [ ] Add support for GitHub authentication tokens
- [ ] Create Docker containerization

### Medium Term
- [ ] Database integration for saving analysis history
- [ ] Export reports as PDF or Markdown
- [ ] Repository comparison feature
- [ ] Code snippet extraction and highlighting

### Long Term
- [ ] Multi-language support
- [ ] Team collaboration features
- [ ] Enterprise deployment options
- [ ] Mobile native apps
- [ ] Browser extensions
- [ ] IDE integrations (VS Code, IntelliJ)

## 📞 Support & Questions

For issues, questions, or suggestions:

1. Check the [Troubleshooting](#-troubleshooting) section
2. Check existing issues in the repository
3. Create a new issue with detailed information
4. Include:
   - Error messages or screenshots
   - Repository URL being analyzed
   - System information (OS, RAM, disk space)
   - Steps to reproduce

## 🎉 Acknowledgments

- Built with [Spring Boot](https://spring.io/projects/spring-boot)
- Frontend with [React](https://react.dev) and [Vite](https://vitejs.dev)
- AI powered by [Ollama](https://ollama.ai)
- Repository data from [GitHub API](https://docs.github.com/en/rest)

---

**Made with ❤️ for the open-source community**

Last Updated: 2024
Version: 1.0.0
