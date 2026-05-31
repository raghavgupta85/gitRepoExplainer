import axios from 'axios';
import { RepoAnalyzeRequest, RepoAnalyzeResponse, ChatRequest, ChatResponse } from '../types/index';

const API_URL = (import.meta.env.VITE_API_URL as string) || 'http://localhost:8080';

const api = axios.create({
  baseURL: `${API_URL}/api`,
  headers: {
    'Content-Type': 'application/json',
  },
});

export const analyzeRepository = async (
  request: RepoAnalyzeRequest
): Promise<RepoAnalyzeResponse> => {
  const response = await api.post<RepoAnalyzeResponse>('/repo/analyze', request);
  return response.data;
};

export const chatAboutRepository = async (
  request: ChatRequest
): Promise<ChatResponse> => {
  const response = await api.post<ChatResponse>('/repo/chat', request);
  return response.data;
};

export const checkHealth = async (): Promise<any> => {
  const response = await api.get('/health');
  return response.data;
};

export const checkOllamaHealth = async (): Promise<any> => {
  const response = await api.get('/health/ollama');
  return response.data;
};

export default api;
