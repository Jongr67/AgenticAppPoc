# Agentic AI Frontend

A modern, responsive React frontend for the Agentic AI Application.

## Features

- 🤖 **AI Query Interface** - Interactive form to ask questions to your AI agent
- 📊 **Real-time Results** - Live display of AI responses with confidence scores
- 📈 **System Monitoring** - Health checks and system statistics
- 📚 **Query History** - Track and review past queries
- 🎨 **Modern UI** - Clean, responsive design with smooth animations
- ⚡ **Fast & Responsive** - Optimized for all device sizes

## Quick Start

### Prerequisites

- Node.js 16+ and npm
- Backend running on `http://localhost:8080`

### Installation

```bash
# Navigate to frontend directory
cd frontend

# Install dependencies
npm install

# Start development server
npm start
```

The frontend will be available at `http://localhost:3000`

### Building for Production

```bash
# Build the application
npm run build

# The build folder will contain the production-ready files
```

## Features Overview

### 1. AI Query Interface
- **Query Types**: General, Technical, Business, Database, API, Document Search
- **Real-time Processing**: Live status updates during query processing
- **Rich Responses**: Formatted AI responses with confidence indicators

### 2. System Monitoring
- **Health Status**: Real-time connection status to backend
- **System Stats**: Database status, AI service status, system information
- **Error Handling**: Clear error messages and troubleshooting info

### 3. Query History
- **Recent Queries**: View and review past queries
- **Status Tracking**: See the status of each query
- **Quick Access**: Easy navigation through query history

## API Integration

The frontend communicates with the Spring Boot backend through these endpoints:

- `GET /api/v1/ai-agent/health` - System health check
- `GET /api/v1/ai-agent/stats` - System statistics
- `POST /api/v1/ai-agent/query` - Submit AI queries
- `GET /api/v1/simple/test-gpt4` - Test OpenAI integration

## Technology Stack

- **React 18** - Modern React with hooks
- **Axios** - HTTP client for API calls
- **Lucide React** - Beautiful icons
- **CSS3** - Modern styling with gradients and animations
- **Responsive Design** - Mobile-first approach

## Development

### Project Structure

```
frontend/
├── public/
│   ├── index.html
│   └── manifest.json
├── src/
│   ├── App.js          # Main application component
│   ├── App.css         # Application styles
│   ├── index.js        # Entry point
│   └── index.css       # Global styles
├── package.json
└── README.md
```

### Available Scripts

- `npm start` - Start development server
- `npm build` - Build for production
- `npm test` - Run tests
- `npm eject` - Eject from Create React App

## Customization

### Styling
The application uses a modern design system with:
- CSS custom properties for theming
- Responsive grid layouts
- Smooth animations and transitions
- Gradient backgrounds and glass-morphism effects

### Adding New Features
1. Create new components in the `src/` directory
2. Add new API endpoints in the main App.js
3. Update the navigation in the header section
4. Style with the existing CSS classes

## Troubleshooting

### Common Issues

1. **Backend Connection Failed**
   - Ensure the Spring Boot backend is running on port 8080
   - Check the proxy configuration in package.json

2. **OpenAI API Errors**
   - Verify your OpenAI API key has sufficient credits
   - Check the backend logs for detailed error messages

3. **Build Issues**
   - Clear node_modules and reinstall: `rm -rf node_modules && npm install`
   - Check Node.js version compatibility

## Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Test thoroughly
5. Submit a pull request

## License

This project is part of the Agentic AI Application suite.
