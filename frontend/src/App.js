import React, { useState, useEffect } from 'react';
import axios from 'axios';
import { 
  Brain, 
  Send, 
  History, 
  Settings, 
  CheckCircle, 
  AlertCircle, 
  Loader,
  MessageSquare,
  Database,
  Globe,
  FileText,
  Zap
} from 'lucide-react';
import './App.css';

const API_BASE_URL = 'http://localhost:8080/api/v1';

function App() {
  const [activeTab, setActiveTab] = useState('query');
  const [query, setQuery] = useState('');
  const [queryType, setQueryType] = useState('GENERAL');
  const [isLoading, setIsLoading] = useState(false);
  const [result, setResult] = useState(null);
  const [error, setError] = useState(null);
  const [history, setHistory] = useState([]);
  const [systemStats, setSystemStats] = useState(null);
  const [isConnected, setIsConnected] = useState(false);

  // Check system health on component mount
  useEffect(() => {
    checkSystemHealth();
    loadSystemStats();
  }, []);

  const checkSystemHealth = async () => {
    try {
      const response = await axios.get(`${API_BASE_URL}/ai-agent/health`);
      setIsConnected(true);
    } catch (error) {
      setIsConnected(false);
      console.error('System health check failed:', error);
    }
  };

  const loadSystemStats = async () => {
    try {
      const response = await axios.get(`${API_BASE_URL}/ai-agent/stats`);
      setSystemStats(response.data);
    } catch (error) {
      console.error('Failed to load system stats:', error);
    }
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    if (!query.trim()) return;

    setIsLoading(true);
    setError(null);
    setResult(null);

    try {
      const response = await axios.post(`${API_BASE_URL}/ai-agent/query`, {
        queryText: query,
        queryType: queryType,
        enableEvaluation: true
      });

      setResult(response.data);
      
      // Add to history
      setHistory(prev => [response.data, ...prev.slice(0, 9)]);
      
    } catch (error) {
      setError(error.response?.data?.errorMessage || error.message || 'An error occurred');
      console.error('Query failed:', error);
    } finally {
      setIsLoading(false);
    }
  };

  const testOpenAI = async () => {
    setIsLoading(true);
    setError(null);
    
    try {
      const response = await axios.get(`${API_BASE_URL}/simple/test-gpt4`);
      setResult({ 
        response: response.data,
        queryId: 'test-' + Date.now(),
        status: 'COMPLETED'
      });
    } catch (error) {
      setError(error.response?.data || error.message || 'OpenAI test failed');
    } finally {
      setIsLoading(false);
    }
  };

  const getQueryTypeIcon = (type) => {
    switch (type) {
      case 'DATABASE_QUERY': return <Database size={16} />;
      case 'API_QUERY': return <Globe size={16} />;
      case 'DOCUMENT_SEARCH': return <FileText size={16} />;
      case 'TECHNICAL': return <Zap size={16} />;
      case 'BUSINESS': return <MessageSquare size={16} />;
      default: return <MessageSquare size={16} />;
    }
  };

  const getStatusIcon = (status) => {
    switch (status) {
      case 'COMPLETED': return <CheckCircle size={16} className="text-green-500" />;
      case 'FAILED': return <AlertCircle size={16} className="text-red-500" />;
      case 'PROCESSING': return <Loader size={16} className="text-blue-500 animate-spin" />;
      default: return <AlertCircle size={16} className="text-gray-500" />;
    }
  };

  return (
    <div className="min-h-screen bg-gradient-to-br from-blue-50 to-indigo-100">
      {/* Header */}
      <header className="bg-white shadow-sm border-b">
        <div className="container mx-auto px-4 py-4">
          <div className="flex items-center justify-between">
            <div className="flex items-center gap-3">
              <div className="p-2 bg-gradient-to-r from-blue-500 to-purple-600 rounded-lg">
                <Brain className="text-white" size={24} />
              </div>
              <div>
                <h1 className="text-2xl font-bold text-gray-900">Agentic AI</h1>
                <p className="text-sm text-gray-600">Intelligent Query Processing</p>
              </div>
            </div>
            <div className="flex items-center gap-4">
              <div className={`flex items-center gap-2 px-3 py-1 rounded-full text-sm ${
                isConnected ? 'bg-green-100 text-green-800' : 'bg-red-100 text-red-800'
              }`}>
                <div className={`w-2 h-2 rounded-full ${
                  isConnected ? 'bg-green-500' : 'bg-red-500'
                }`}></div>
                {isConnected ? 'Connected' : 'Disconnected'}
              </div>
            </div>
          </div>
        </div>
      </header>

      {/* Navigation */}
      <nav className="bg-white border-b">
        <div className="container mx-auto px-4">
          <div className="flex space-x-8">
            {[
              { id: 'query', label: 'AI Query', icon: MessageSquare },
              { id: 'history', label: 'History', icon: History },
              { id: 'stats', label: 'System Stats', icon: Settings }
            ].map(tab => (
              <button
                key={tab.id}
                onClick={() => setActiveTab(tab.id)}
                className={`flex items-center gap-2 py-4 px-2 border-b-2 font-medium text-sm transition-colors ${
                  activeTab === tab.id
                    ? 'border-blue-500 text-blue-600'
                    : 'border-transparent text-gray-500 hover:text-gray-700'
                }`}
              >
                <tab.icon size={16} />
                {tab.label}
              </button>
            ))}
          </div>
        </div>
      </nav>

      {/* Main Content */}
      <main className="container mx-auto px-4 py-8">
        {activeTab === 'query' && (
          <div className="grid grid-cols-1 lg:grid-cols-2 gap-8">
            {/* Query Form */}
            <div className="card">
              <h2 className="text-xl font-semibold mb-6 flex items-center gap-2">
                <MessageSquare size={20} />
                Ask Your AI Agent
              </h2>
              
              <form onSubmit={handleSubmit} className="space-y-4">
                <div>
                  <label className="form-label">Query Type</label>
                  <select
                    value={queryType}
                    onChange={(e) => setQueryType(e.target.value)}
                    className="form-select"
                  >
                    <option value="GENERAL">General Query</option>
                    <option value="TECHNICAL">Technical Question</option>
                    <option value="BUSINESS">Business Intelligence</option>
                    <option value="DATABASE_QUERY">Database Query</option>
                    <option value="API_QUERY">API Information</option>
                    <option value="DOCUMENT_SEARCH">Document Search</option>
                  </select>
                </div>

                <div>
                  <label className="form-label">Your Question</label>
                  <textarea
                    value={query}
                    onChange={(e) => setQuery(e.target.value)}
                    placeholder="Ask anything... What is artificial intelligence? How does machine learning work?"
                    className="form-textarea"
                    rows={4}
                    required
                  />
                </div>

                <div className="flex gap-3">
                  <button
                    type="submit"
                    disabled={isLoading || !query.trim()}
                    className="btn flex-1"
                  >
                    {isLoading ? (
                      <>
                        <Loader size={16} className="animate-spin" />
                        Processing...
                      </>
                    ) : (
                      <>
                        <Send size={16} />
                        Send Query
                      </>
                    )}
                  </button>
                  
                  <button
                    type="button"
                    onClick={testOpenAI}
                    disabled={isLoading}
                    className="btn btn-secondary"
                  >
                    <Zap size={16} />
                    Test AI
                  </button>
                </div>
              </form>

              {error && (
                <div className="alert alert-error mt-4">
                  <AlertCircle size={16} className="inline mr-2" />
                  {error}
                </div>
              )}
            </div>

            {/* Results */}
            <div className="card">
              <h2 className="text-xl font-semibold mb-6 flex items-center gap-2">
                <Brain size={20} />
                AI Response
              </h2>
              
              {result ? (
                <div className="space-y-4">
                  <div className="flex items-center justify-between p-3 bg-gray-50 rounded-lg">
                    <div className="flex items-center gap-2">
                      {getQueryTypeIcon(result.queryType || queryType)}
                      <span className="font-medium">{result.queryType || queryType}</span>
                    </div>
                    <div className="flex items-center gap-2">
                      {getStatusIcon(result.status)}
                      <span className="text-sm text-gray-600">{result.status}</span>
                    </div>
                  </div>

                  {result.response && (
                    <div className="prose max-w-none">
                      <div className="bg-blue-50 p-4 rounded-lg border-l-4 border-blue-400">
                        <h4 className="font-semibold text-blue-900 mb-2">AI Response:</h4>
                        <div className="text-gray-800 whitespace-pre-wrap">
                          {result.response}
                        </div>
                      </div>
                    </div>
                  )}

                  {result.recommendations && result.recommendations.length > 0 && (
                    <div className="bg-green-50 p-4 rounded-lg border-l-4 border-green-400">
                      <h4 className="font-semibold text-green-900 mb-2">Recommendations:</h4>
                      <ul className="list-disc list-inside text-green-800 space-y-1">
                        {result.recommendations.map((rec, index) => (
                          <li key={index}>{rec}</li>
                        ))}
                      </ul>
                    </div>
                  )}

                  {result.followUpQuestions && result.followUpQuestions.length > 0 && (
                    <div className="bg-purple-50 p-4 rounded-lg border-l-4 border-purple-400">
                      <h4 className="font-semibold text-purple-900 mb-2">Follow-up Questions:</h4>
                      <ul className="list-disc list-inside text-purple-800 space-y-1">
                        {result.followUpQuestions.map((question, index) => (
                          <li key={index}>{question}</li>
                        ))}
                      </ul>
                    </div>
                  )}

                  {result.overallConfidence && (
                    <div className="bg-yellow-50 p-4 rounded-lg border-l-4 border-yellow-400">
                      <h4 className="font-semibold text-yellow-900 mb-2">Confidence Score:</h4>
                      <div className="flex items-center gap-2">
                        <div className="flex-1 bg-yellow-200 rounded-full h-2">
                          <div 
                            className="bg-yellow-500 h-2 rounded-full transition-all duration-500"
                            style={{ width: `${result.overallConfidence * 100}%` }}
                          ></div>
                        </div>
                        <span className="text-sm font-medium text-yellow-800">
                          {Math.round(result.overallConfidence * 100)}%
                        </span>
                      </div>
                    </div>
                  )}
                </div>
              ) : (
                <div className="text-center py-12 text-gray-500">
                  <Brain size={48} className="mx-auto mb-4 text-gray-300" />
                  <p>No response yet. Ask a question to get started!</p>
                </div>
              )}
            </div>
          </div>
        )}

        {activeTab === 'history' && (
          <div className="card">
            <h2 className="text-xl font-semibold mb-6 flex items-center gap-2">
              <History size={20} />
              Query History
            </h2>
            
            {history.length > 0 ? (
              <div className="space-y-4">
                {history.map((item, index) => (
                  <div key={item.queryId || index} className="border rounded-lg p-4 hover:bg-gray-50 transition-colors">
                    <div className="flex items-center justify-between mb-2">
                      <div className="flex items-center gap-2">
                        {getQueryTypeIcon(item.queryType)}
                        <span className="font-medium">{item.queryType}</span>
                      </div>
                      <div className="flex items-center gap-2">
                        {getStatusIcon(item.status)}
                        <span className="text-sm text-gray-600">{item.status}</span>
                      </div>
                    </div>
                    <p className="text-gray-700 mb-2">{item.queryText}</p>
                    {item.response && (
                      <p className="text-sm text-gray-600 line-clamp-2">
                        {item.response.substring(0, 150)}...
                      </p>
                    )}
                  </div>
                ))}
              </div>
            ) : (
              <div className="text-center py-12 text-gray-500">
                <History size={48} className="mx-auto mb-4 text-gray-300" />
                <p>No query history yet. Start asking questions!</p>
              </div>
            )}
          </div>
        )}

        {activeTab === 'stats' && (
          <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6">
            <div className="card">
              <h3 className="text-lg font-semibold mb-4 flex items-center gap-2">
                <Database size={20} />
                Database Status
              </h3>
              <div className="space-y-2">
                <div className="flex justify-between">
                  <span>H2 Database:</span>
                  <span className="text-green-600 font-medium">Connected</span>
                </div>
                <div className="flex justify-between">
                  <span>Tables Created:</span>
                  <span className="text-green-600 font-medium">✓</span>
                </div>
              </div>
            </div>

            <div className="card">
              <h3 className="text-lg font-semibold mb-4 flex items-center gap-2">
                <Brain size={20} />
                AI Service
              </h3>
              <div className="space-y-2">
                <div className="flex justify-between">
                  <span>OpenAI API:</span>
                  <span className={isConnected ? "text-green-600" : "text-red-600"}>
                    {isConnected ? "Connected" : "Disconnected"}
                  </span>
                </div>
                <div className="flex justify-between">
                  <span>Model:</span>
                  <span className="text-blue-600 font-medium">GPT-3.5-turbo</span>
                </div>
              </div>
            </div>

            <div className="card">
              <h3 className="text-lg font-semibold mb-4 flex items-center gap-2">
                <Settings size={20} />
                System Info
              </h3>
              <div className="space-y-2">
                <div className="flex justify-between">
                  <span>Spring Boot:</span>
                  <span className="text-green-600 font-medium">Running</span>
                </div>
                <div className="flex justify-between">
                  <span>Port:</span>
                  <span className="text-blue-600 font-medium">8080</span>
                </div>
              </div>
            </div>
          </div>
        )}
      </main>
    </div>
  );
}

export default App;
