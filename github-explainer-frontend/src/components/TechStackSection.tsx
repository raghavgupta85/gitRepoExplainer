import { RepoAnalyzeResponse } from '../types/index';
import './TechStackSection.css';

interface TechStackSectionProps {
  data: RepoAnalyzeResponse;
}

export const TechStackSection = ({ data }: TechStackSectionProps) => {
  return (
    <div className="tech-stack-card">
      <h2>🛠️ Technology Stack</h2>

      <div className="tech-stack-list">
        {data.techStack && data.techStack.length > 0 ? (
          <>
            {data.techStack.map((tech, index) => (
              <span key={index} className="tech-badge">
                {tech}
              </span>
            ))}
          </>
        ) : (
          <p className="no-tech">No technologies detected</p>
        )}
      </div>

      {data.architecture && Object.keys(data.architecture).length > 0 && (
        <div className="architecture-section">
          <h3>Architecture Details</h3>
          <div className="architecture-details">
            {Object.entries(data.architecture).map(([key, value]) => (
              <div key={key} className="architecture-item">
                <strong>{key}:</strong>
                <p>{value}</p>
              </div>
            ))}
          </div>
        </div>
      )}
    </div>
  );
};
