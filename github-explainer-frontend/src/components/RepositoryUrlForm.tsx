import { useState } from 'react';
import './RepositoryUrlForm.css';

interface RepositoryUrlFormProps {
  onSubmit: (url: string) => void;
  isLoading: boolean;
}

export const RepositoryUrlForm = ({ onSubmit, isLoading }: RepositoryUrlFormProps) => {
  const [url, setUrl] = useState('');
  const [error, setError] = useState('');

  const validateUrl = (inputUrl: string): boolean => {
    const githubUrlPattern = /^(https?:\/\/)?(github\.com\/)?[\w-]+\/[\w.-]+\/?(.git)?$/i;
    return githubUrlPattern.test(inputUrl.trim());
  };

  const handleSubmit = (e: React.FormEvent) => {
    e.preventDefault();
    setError('');

    if (!url.trim()) {
      setError('Please enter a repository URL');
      return;
    }

    if (!validateUrl(url)) {
      setError('Invalid GitHub repository URL. Examples: github.com/owner/repo or https://github.com/owner/repo');
      return;
    }

    onSubmit(url);
    setUrl('');
  };

  return (
    <div className="form-container">
      <form onSubmit={handleSubmit} className="repo-form">
        <div className="form-group">
          <label htmlFor="repo-url" className="form-label">
            GitHub Repository URL
          </label>
          <input
            id="repo-url"
            type="text"
            value={url}
            onChange={(e) => setUrl(e.target.value)}
            placeholder="https://github.com/owner/repo"
            className="form-input"
            disabled={isLoading}
          />
        </div>

        {error && <div className="form-error">{error}</div>}

        <button
          type="submit"
          className="submit-button"
          disabled={isLoading || !url.trim()}
        >
          {isLoading ? 'Analyzing...' : 'Analyze Repository'}
        </button>
      </form>

      <div className="form-examples">
        <h4>Examples:</h4>
        <ul>
          <li>github.com/facebook/react</li>
          <li>https://github.com/microsoft/vscode</li>
          <li>github.com/kubernetes/kubernetes</li>
        </ul>
      </div>
    </div>
  );
};
