export interface RepoAnalyzeRequest {
  repositoryUrl: string;
  owner?: string;
  repo?: string;
}

export interface RepoAnalyzeResponse {
  repositoryName: string;
  repositoryUrl: string;
  description: string;
  explanation: string;
  techStack: string[];
  architecture: Record<string, string>;
  setupInstructions: string;
  analysisTime: number;
}

export interface ChatRequest {
  owner: string;
  repo: string;
  message: string;
  repositoryContext?: string;
}

export interface ChatResponse {
  message: string;
  owner: string;
  repo: string;
  responseTime: number;
}

export interface Message {
  id: string;
  sender: 'user' | 'bot';
  content: string;
  timestamp: number;
}
