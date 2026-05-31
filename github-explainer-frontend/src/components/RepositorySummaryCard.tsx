import { RepoAnalyzeResponse } from '../types/index';
import './RepositorySummaryCard.css';

interface RepositorySummaryCardProps {
  data: RepoAnalyzeResponse;
}

export const RepositorySummaryCard = ({ data }: RepositorySummaryCardProps) => {
  return (
    <div className="summary-card">
      <div className="card-header">
        <h2 className="repo-name">{data.repositoryName}</h2>
        <a href={data.repositoryUrl} target="_blank" rel="noopener noreferrer" className="repo-link">
          View on GitHub
        </a>
      </div>

      <p className="repo-description">{data.description}</p>

      <div className="card-section">
        <h3>Overview</h3>
        <p className="explanation-text">{data.explanation}</p>
      </div>

      <div className="card-section">
        <h3>⏱️ Analysis Time</h3>
        <p className="meta-info">{(data.analysisTime / 1000).toFixed(2)} seconds</p>
      </div>
    </div>
  );
};
