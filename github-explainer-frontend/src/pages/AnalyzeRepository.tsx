import { useState } from 'react';
import { useNavigate } from 'react-router-dom';
import { RepositoryUrlForm } from '../components/RepositoryUrlForm';
import { LoadingSpinner } from '../components/LoadingSpinner';
import { ErrorMessage } from '../components/ErrorMessage';
import { analyzeRepository } from '../services/api';
import './AnalyzeRepository.css';

export const AnalyzeRepository = () => {
  const navigate = useNavigate();
  const [isLoading, setIsLoading] = useState(false);
  const [error, setError] = useState('');

  const handleAnalyze = async (url: string) => {
    setError('');
    setIsLoading(true);

    try {
      const response = await analyzeRepository({ repositoryUrl: url });
      // Navigate to results page with the analyzed data
      navigate('/result', { state: { data: response } });
    } catch (err: any) {
      const errorMessage =
        err.response?.data || err.message || 'Failed to analyze repository. Please try again.';
      setError(errorMessage);
      setIsLoading(false);
    }
  };

  return (
    <div className="analyze-page">
      <div className="container">
        <h1>Analyze Repository</h1>
        <p className="subtitle">
          Enter a GitHub repository URL to get AI-powered analysis, tech stack detection, and setup
          instructions.
        </p>

        {error && <ErrorMessage message={error} onDismiss={() => setError('')} />}

        {isLoading ? (
          <LoadingSpinner message="Analyzing repository... This may take a moment." />
        ) : (
          <RepositoryUrlForm onSubmit={handleAnalyze} isLoading={isLoading} />
        )}
      </div>
    </div>
  );
};
