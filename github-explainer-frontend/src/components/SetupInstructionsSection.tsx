import { RepoAnalyzeResponse } from '../types/index';
import './SetupInstructionsSection.css';

interface SetupInstructionsSectionProps {
  data: RepoAnalyzeResponse;
}

export const SetupInstructionsSection = ({ data }: SetupInstructionsSectionProps) => {
  const handleCopy = () => {
    navigator.clipboard.writeText(data.setupInstructions);
    alert('Setup instructions copied to clipboard!');
  };

  return (
    <div className="setup-card">
      <div className="setup-header">
        <h2>📋 Setup Instructions</h2>
        <button className="copy-button" onClick={handleCopy} title="Copy to clipboard">
          📋 Copy
        </button>
      </div>

      <div className="setup-content">
        <pre className="setup-instructions">{data.setupInstructions}</pre>
      </div>
    </div>
  );
};
