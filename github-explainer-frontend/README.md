# GitHub Explainer - Frontend

React + Vite frontend for the GitHub Repository Explainer application.

## 🎨 Architecture

### Component Hierarchy

```
App
├── Navbar
├── Routes
│   ├── Home
│   ├── AnalyzeRepository
│   │   └── RepositoryUrlForm
│   │   └── ErrorMessage
│   │   └── LoadingSpinner
│   ├── RepositoryResult
│   │   ├── RepositorySummaryCard
│   │   ├── TechStackSection
│   │   ├── SetupInstructionsSection
│   │   ├── ChatContainer
│   │   │   ├── ChatWindow
│   │   │   │   └── MessageBubble
│   │   │   └── ChatInput
│   │   └── ErrorMessage
│   └── About
```

### State Management

- React hooks for component-level state
- Props for data passing
- React Router for navigation state
- Location state for passing analysis results

## 🚀 Quick Start

### Prerequisites

- Node.js 18+
- npm 9+ or yarn

### Install Dependencies

```bash
npm install
```

### Development Server

```bash
npm run dev
```

Frontend will be available at `http://localhost:5173`

### Build for Production

```bash
npm run build
npm run preview
```

## 📁 Project Structure

```
src/
├── pages/
│   ├── Home.tsx           # Landing page
│   ├── AnalyzeRepository.tsx  # Repository input form
│   ├── RepositoryResult.tsx   # Results and chat
│   └── About.tsx          # Information page
├── components/
│   ├── Navbar.tsx         # Navigation bar
│   ├── RepositoryUrlForm.tsx  # URL input form
│   ├── LoadingSpinner.tsx     # Loading indicator
│   ├── ErrorMessage.tsx       # Error display
│   ├── RepositorySummaryCard.tsx  # Analysis summary
│   ├── TechStackSection.tsx   # Technology display
│   ├── SetupInstructionsSection.tsx  # Setup guide
│   ├── ChatWindow.tsx     # Message display
│   ├── ChatInput.tsx      # Message input
│   └── MessageBubble.tsx  # Individual message
├── services/
│   └── api.ts             # API client (Axios)
├── types/
│   └── index.ts           # TypeScript types
├── App.tsx                # Main app component
├── main.tsx               # React entry point
└── index.css              # Global styles
```

## 🎯 Pages & Components

### Home Page (`/`)
- Hero section with CTA button
- Features showcase
- How it works explanation
- Sample repositories to try

### Analyze Repository (`/analyze`)
- Repository URL input form
- URL validation
- Loading state during analysis
- Error handling
- Form examples

### Repository Result (`/result`)
- Repository summary card
- Technology stack display
- Setup instructions with copy button
- AI chat interface
- Message history

### About Page (`/about`)
- Project information
- Features list
- Technology stack
- FAQ section
- Getting started guide

### Reusable Components
- **Navbar**: Navigation and branding
- **RepositoryUrlForm**: URL input and validation
- **LoadingSpinner**: Loading indicator
- **ErrorMessage**: Error display with dismiss
- **ChatWindow**: Message display with auto-scroll
- **ChatInput**: Message input with Shift+Enter support
- **MessageBubble**: Individual message styling

## 🔌 API Integration

### Services (api.ts)

```typescript
// Analyze repository
analyzeRepository(request: RepoAnalyzeRequest): Promise<RepoAnalyzeResponse>

// Chat about repository
chatAboutRepository(request: ChatRequest): Promise<ChatResponse>

// Check health
checkHealth(): Promise<any>
checkOllamaHealth(): Promise<any>
```

### Configuration

Edit `.env.local`:
```properties
VITE_API_URL=http://localhost:8080
```

Default: `http://localhost:8080`

## 🎨 Styling

- CSS3 for all styling
- Mobile-responsive design
- No CSS framework (pure CSS)
- Flexbox and Grid layouts
- Smooth transitions and animations

### Color Scheme
- Primary: #3498db (Blue)
- Secondary: #667eea (Purple)
- Text: #333 (Dark Gray)
- Background: #f5f5f5 (Light Gray)
- Error: #c33 (Red)

### Responsive Breakpoints
- Mobile: < 768px
- Tablet: 768px - 1024px
- Desktop: > 1024px

## 🧪 Testing

### Manual Testing

```bash
# Start dev server
npm run dev

# Test flows
1. Visit http://localhost:5173
2. Navigate through pages
3. Analyze a repository
4. Chat with the bot
5. Check responsive design
```

### UI Test Cases

- [ ] Home page loads
- [ ] Form validation works
- [ ] Loading spinner displays
- [ ] Error messages appear
- [ ] Analysis results display
- [ ] Chat messages appear
- [ ] Mobile layout works
- [ ] Navigation works
- [ ] Buttons are clickable
- [ ] Scrolling works smoothly

## 🔧 Development

### Adding a New Component

1. Create component file in `src/components/`
2. Create corresponding CSS file
3. Export component from file
4. Import in parent component
5. Use with props

Example:
```typescript
// components/MyComponent.tsx
interface MyComponentProps {
  title: string;
  onAction: () => void;
}

export const MyComponent = ({ title, onAction }: MyComponentProps) => {
  return <div>{title}</div>;
};
```

### Adding a New Page

1. Create page file in `src/pages/`
2. Create corresponding CSS file
3. Add route in `App.tsx`
4. Add navigation link in `Navbar.tsx`

Example:
```typescript
// In App.tsx
<Route path="/newpage" element={<NewPage />} />
```

### Type Safety

All data structures are typed in `src/types/index.ts`:
- `RepoAnalyzeRequest`
- `RepoAnalyzeResponse`
- `ChatRequest`
- `ChatResponse`
- `Message`

## 🚀 Production Build

### Build Optimization

```bash
npm run build
```

Generates optimized bundle in `dist/` directory:
- Tree-shaking enabled
- Code minification
- CSS minification
- Source maps included

### Performance

- Lazy loading with React Router
- Component-level code splitting
- Optimized CSS
- Minimal dependencies
- Fast Vite HMR during development

### Preview Production Build

```bash
npm run preview
```

## 📱 Responsive Design

### Mobile Features
- Touch-friendly buttons and inputs
- Optimized spacing for small screens
- Full-width layouts
- Simplified navigation
- Large text for readability

### Testing Responsive Design

```bash
# In browser DevTools
1. Toggle device toolbar
2. Test different screen sizes
3. Check portrait and landscape
4. Verify touch interactions
```

## 🔐 Security

- HTTPS recommended for production
- No sensitive data in localStorage
- CORS handled by backend
- Input validation on forms
- XSS prevention via React

## 🎯 User Flows

### Analyze Repository Flow
1. User lands on home page
2. Clicks "Start Analyzing"
3. Enters repository URL
4. Clicks "Analyze Repository"
5. Sees loading spinner
6. Navigates to results page
7. Views analysis data
8. Can chat with AI
9. Can go back to analyze another

### Chat Flow
1. User on results page
2. Sees chat interface
3. Enters question in input
4. Clicks send or presses Enter
5. Message appears as user message
6. Loading indicator shows
7. AI response appears as bot message
8. Can continue conversation

## 🐛 Debugging

### Browser DevTools

```javascript
// Check API calls
// Open Network tab and analyze requests

// Check component state
// Install React Developer Tools extension

// Check errors
// Open Console tab for JavaScript errors
```

### Environment Variables

```bash
# Create .env.local
VITE_API_URL=http://localhost:8080

# Can be used in code
const apiUrl = import.meta.env.VITE_API_URL
```

## 📚 Technologies

- **React 18**: Latest stable version
- **TypeScript**: Full type safety
- **Vite**: Fast build tool and dev server
- **React Router 6**: Modern routing
- **Axios**: HTTP client
- **CSS3**: Modern styling

## 🚀 Deployment

### Static Hosting (Vercel, Netlify)

```bash
# Build production bundle
npm run build

# Deploy dist/ folder
```

### With Backend (Self-hosted)

1. Build frontend:
   ```bash
   npm run build
   ```

2. Serve from backend (Spring Boot):
   - Copy `dist/` to `src/main/resources/static/`
   - Spring Boot serves frontend files

3. Access at backend URL

### Docker

```dockerfile
FROM node:18-alpine AS build
WORKDIR /app
COPY . .
RUN npm install && npm run build

FROM nginx:alpine
COPY --from=build /app/dist /usr/share/nginx/html
EXPOSE 80
CMD ["nginx", "-g", "daemon off;"]
```

## 📝 Coding Standards

- TypeScript for type safety
- Functional components with hooks
- Props interface for component contracts
- Descriptive variable names
- Comments for complex logic
- CSS modules or scoped styling

## 🎯 Performance Tips

1. Use React DevTools Profiler
2. Minimize re-renders with useMemo
3. Lazy load route components
4. Optimize images
5. Enable gzip compression
6. Use production build for testing

## 🤝 Contributing

Areas for enhancement:
- [ ] Dark mode toggle
- [ ] Syntax highlighting for code
- [ ] Repository file tree viewer
- [ ] Export as PDF
- [ ] Search in chat history
- [ ] Repository comparison
- [ ] Advanced filtering
- [ ] Keyboard shortcuts

## 📞 Troubleshooting

### API Connection Error

1. Check backend is running on `http://localhost:8080`
2. Verify `VITE_API_URL` in `.env.local`
3. Check browser Network tab for actual requests

### Build Error

```bash
# Clear dependencies and reinstall
rm -rf node_modules
npm install

# Clear Vite cache
rm -rf .vite
npm run dev
```

### TypeScript Errors

```bash
# Check type definitions
npm install -D @types/react @types/react-dom

# Type check
npx tsc --noEmit
```

## 📝 License

MIT License - See LICENSE file for details
