import { Link } from 'react-router-dom';
import './Home.css';

export const Home = () => {
  const features = [
    {
      icon: '📂',
      title: 'Repository Analysis',
      description: 'Get AI-powered insights about any GitHub repository',
    },
    {
      icon: '🤖',
      title: 'AI Chatbot',
      description: 'Ask questions and get intelligent answers about repositories',
    },
    {
      icon: '🛠️',
      title: 'Tech Stack Detection',
      description: 'Automatically identify technologies used in projects',
    },
    {
      icon: '📋',
      title: 'Setup Guide',
      description: 'Get detailed instructions on how to set up projects',
    },
  ];

  return (
    <div className="home-page">
      <section className="hero">
        <div className="hero-content">
          <h1>GitHub Repository Explainer</h1>
          <p>Understand any GitHub repository with AI-powered analysis and chatbot assistance</p>
          <Link to="/analyze" className="cta-button">
            Start Analyzing
          </Link>
        </div>
      </section>

      <section className="features">
        <h2>Features</h2>
        <div className="features-grid">
          {features.map((feature, index) => (
            <div key={index} className="feature-card">
              <span className="feature-icon">{feature.icon}</span>
              <h3>{feature.title}</h3>
              <p>{feature.description}</p>
            </div>
          ))}
        </div>
      </section>

      <section className="how-it-works">
        <h2>How It Works</h2>
        <div className="steps">
          <div className="step">
            <div className="step-number">1</div>
            <h3>Enter Repository URL</h3>
            <p>Paste a GitHub repository URL in the analyzer</p>
          </div>
          <div className="step">
            <div className="step-number">2</div>
            <h3>AI Analysis</h3>
            <p>Our AI analyzes the repository structure and content</p>
          </div>
          <div className="step">
            <div className="step-number">3</div>
            <h3>Get Results</h3>
            <p>View detailed analysis, tech stack, and setup instructions</p>
          </div>
          <div className="step">
            <div className="step-number">4</div>
            <h3>Chat with Bot</h3>
            <p>Ask follow-up questions to the AI chatbot</p>
          </div>
        </div>
      </section>

      <section className="examples">
        <h2>Try These Popular Repositories</h2>
        <div className="example-repos">
          <a href="#" className="example-link">
            facebook/react
          </a>
          <a href="#" className="example-link">
            microsoft/vscode
          </a>
          <a href="#" className="example-link">
            kubernetes/kubernetes
          </a>
          <a href="#" className="example-link">
            golang/go
          </a>
        </div>
      </section>
    </div>
  );
};
