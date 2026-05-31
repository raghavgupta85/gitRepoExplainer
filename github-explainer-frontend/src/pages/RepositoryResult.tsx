import { useState } from 'react';
import { useLocation, useNavigate } from 'react-router-dom';
import { RepositorySummaryCard } from '../components/RepositorySummaryCard';
import { TechStackSection } from '../components/TechStackSection';
import { SetupInstructionsSection } from '../components/SetupInstructionsSection';
import { ChatWindow } from '../components/ChatWindow';
import { ChatInput } from '../components/ChatInput';
import { ErrorMessage } from '../components/ErrorMessage';
import { Message, RepoAnalyzeResponse } from '../types/index';
import { chatAboutRepository } from '../services/api';
import './RepositoryResult.css';

export const RepositoryResult = () => {
  const location = useLocation();
  const navigate = useNavigate();
  const data = location.state?.data as RepoAnalyzeResponse;

  const [messages, setMessages] = useState<Message[]>([]);
  const [isLoading, setIsLoading] = useState(false);
  const [chatError, setChatError] = useState('');

  if (!data) {
    return (
      <div className="result-page">
        <div className="container">
          <ErrorMessage message="No repository data found. Please analyze a repository first." />
          <button className="back-button" onClick={() => navigate('/analyze')}>
            ← Go Back to Analyzer
          </button>
        </div>
      </div>
    );
  }

  const handleSendMessage = async (message: string) => {
    const userMessage: Message = {
      id: `msg-${Date.now()}`,
      sender: 'user',
      content: message,
      timestamp: Date.now(),
    };

    setMessages((prev) => [...prev, userMessage]);
    setChatError('');
    setIsLoading(true);

    try {
      const response = await chatAboutRepository({
        owner: data.repositoryUrl.split('/')[3],
        repo: data.repositoryUrl.split('/')[4],
        message,
        repositoryContext: JSON.stringify(data),
      });

      const botMessage: Message = {
        id: `msg-${Date.now()}-bot`,
        sender: 'bot',
        content: response.message,
        timestamp: Date.now(),
      };

      setMessages((prev) => [...prev, botMessage]);
    } catch (err: any) {
      const errorMsg = err.response?.data || err.message || 'Failed to get response from bot';
      setChatError(errorMsg);
    } finally {
      setIsLoading(false);
    }
  };

  return (
    <div className="result-page">
      <div className="container">
        <button className="back-button" onClick={() => navigate('/analyze')}>
          ← Analyze Another Repository
        </button>

        <RepositorySummaryCard data={data} />
        <TechStackSection data={data} />
        <SetupInstructionsSection data={data} />

        <div className="chat-section">
          <h2>💬 Ask Questions About This Repository</h2>

          {chatError && (
            <ErrorMessage message={chatError} onDismiss={() => setChatError('')} />
          )}

          <div className="chat-container">
            <ChatWindow messages={messages} isLoading={isLoading} />
            <ChatInput onSend={handleSendMessage} isLoading={isLoading} />
          </div>
        </div>
      </div>
    </div>
  );
};
