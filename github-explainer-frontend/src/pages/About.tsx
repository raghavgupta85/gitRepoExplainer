import './About.css';

export const About = () => {
  return (
    <div className="about-page">
      <div className="container">
        <h1>About GitHub Explainer</h1>

        <section className="about-section">
          <h2>What is GitHub Explainer?</h2>
          <p>
            GitHub Explainer is an AI-powered tool that helps developers understand GitHub
            repositories quickly. Whether you&apos;re exploring a new project, learning from
            open-source code, or evaluating a library, our tool provides comprehensive analysis
            and detailed insights.
          </p>
        </section>

        <section className="about-section">
          <h2>Key Features</h2>
          <ul>
            <li>
              <strong>Repository Analysis:</strong> Get AI-powered summaries of what the project
              does
            </li>
            <li>
              <strong>Tech Stack Detection:</strong> Automatically identify all technologies used
            </li>
            <li>
              <strong>Architecture Overview:</strong> Understand how the project is structured
            </li>
            <li>
              <strong>Setup Instructions:</strong> Get step-by-step guides to run the project
            </li>
            <li>
              <strong>AI Chatbot:</strong> Ask questions and get intelligent answers about the
              repository
            </li>
          </ul>
        </section>

        <section className="about-section">
          <h2>How It Works</h2>
          <p>
            GitHub Explainer uses advanced AI (specifically Ollama&apos;s llama3 model) to analyze
            repository contents, including README files, configuration files, and source code. The
            AI then generates comprehensive explanations, identifies technologies, and provides
            setup instructions tailored to the specific project.
          </p>
        </section>

        <section className="about-section">
          <h2>Technology Stack</h2>
          <div className="tech-stack">
            <div className="tech-group">
              <h3>Frontend</h3>
              <ul>
                <li>React 18</li>
                <li>TypeScript</li>
                <li>Vite</li>
                <li>React Router</li>
                <li>Axios</li>
              </ul>
            </div>
            <div className="tech-group">
              <h3>Backend</h3>
              <ul>
                <li>Java 17</li>
                <li>Spring Boot 3</li>
                <li>Maven</li>
                <li>REST API</li>
              </ul>
            </div>
            <div className="tech-group">
              <h3>AI & Data</h3>
              <ul>
                <li>Ollama</li>
                <li>llama3 Model</li>
                <li>GitHub API</li>
              </ul>
            </div>
          </div>
        </section>

        <section className="about-section">
          <h2>Getting Started</h2>
          <ol>
            <li>Navigate to the Analyze page</li>
            <li>Enter a GitHub repository URL</li>
            <li>Wait for the AI to analyze the repository</li>
            <li>Review the detailed analysis and tech stack</li>
            <li>Chat with the AI bot for additional insights</li>
          </ol>
        </section>

        <section className="about-section faq">
          <h2>Frequently Asked Questions</h2>
          <div className="faq-item">
            <h4>What repositories can I analyze?</h4>
            <p>
              Any public GitHub repository! Just provide the URL in the format:
              https://github.com/owner/repo
            </p>
          </div>
          <div className="faq-item">
            <h4>Is there a limit on analyses?</h4>
            <p>No limit! Analyze as many repositories as you want.</p>
          </div>
          <div className="faq-item">
            <h4>What file types are analyzed?</h4>
            <p>
              The tool analyzes README files, configuration files (pom.xml, package.json, etc.),
              and source code files to provide comprehensive insights.
            </p>
          </div>
          <div className="faq-item">
            <h4>How accurate is the analysis?</h4>
            <p>
              The analysis is powered by advanced AI models. While highly accurate, it&apos;s
              always good to review official documentation for critical decisions.
            </p>
          </div>
        </section>

        <section className="about-section contact">
          <h2>Support</h2>
          <p>
            For issues, suggestions, or feedback about GitHub Explainer, please create an issue on
            our GitHub repository or contact the development team.
          </p>
        </section>
      </div>
    </div>
  );
};
