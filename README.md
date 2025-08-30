# 🤖 AI-Powered Airline Customer Service Chatbot

A sophisticated full-stack conversational AI application that provides automated customer support for Fast and Furious Airlines. Built with modern technologies including Spring Boot, React, and OpenAI's GPT models.

## 🌟 Features

- **Intelligent Conversational AI**: Powered by OpenAI's GPT models via LangChain4j framework
- **Real-time Chat Interface**: Streaming responses with reactive programming architecture
- **Automated Booking Management**: AI can query, modify, and cancel flight bookings autonomously
- **Business Rule Enforcement**: Built-in validation for booking policies (24-hour change, 48-hour cancellation rules)
- **Live Database Visualization**: Real-time booking database updates alongside chat interface
- **Responsive Design**: Modern UI with split-pane layout for optimal user experience

## 🛠️ Tech Stack

### Backend
- **Java 17** with **Spring Boot**
- **Vaadin Hilla** for type-safe frontend-backend communication
- **LangChain4j** for AI service integration
- **Project Reactor** for reactive streaming
- **Maven** for dependency management

### Frontend
- **React 18** with **TypeScript**
- **Vaadin React Components**
- **CSS Grid & Flexbox** for responsive layouts

### AI Integration
- **OpenAI GPT Models** (configurable: gpt-4o, gpt-4o-mini, gpt-3.5-turbo)
- **Function Calling** for booking operations
- **Conversation Memory Management** with unique chat sessions

## 🚀 Getting Started

### Prerequisites
- Java 17+
- Node.js 16+
- Maven 3.6+
- OpenAI API Key

### Installation

1. **Clone the repository**
   ```bash
   git clone https://github.com/romenvii/java-ai-chatbot.git
   cd java-ai-chatbot
   ```

2. **Set up environment variables**
   ```bash
   # Windows (PowerShell)
   $env:OPENAI_API_KEY = "your-openai-api-key-here"
   
   # Linux/Mac
   export OPENAI_API_KEY="your-openai-api-key-here"
   ```

3. **Run the application**
   ```bash
   ./mvnw spring-boot:run
   ```

4. **Access the application**
   - Open your browser to `http://localhost:8080`
   - Start chatting with the AI customer service agent!

## 📋 Configuration

Customize the AI model and behavior in `src/main/resources/application.properties`:

```properties
# Choose your preferred model
langchain4j.open-ai.streaming-chat-model.model-name=gpt-4o-mini

# Adjust creativity (0.0 = deterministic, 1.0 = creative)
langchain4j.open-ai.streaming-chat-model.temperature=0
```

## 💬 Usage Examples

The AI assistant can help customers with:

- **Booking Inquiries**: "Can you check my booking details for reservation 101?"
- **Flight Changes**: "I need to change my flight date from December 15th to December 20th"
- **Cancellations**: "Please cancel my booking number 103"
- **General Support**: "What's your baggage policy?"

## 🏗️ Architecture

```
┌─────────────────┐    ┌──────────────────┐    ┌─────────────────┐
│   React UI      │◄──►│   Spring Boot    │◄──►│   OpenAI API    │
│   (Frontend)    │    │   (Backend)      │    │   (LangChain4j) │
└─────────────────┘    └──────────────────┘    └─────────────────┘
         │                       │
         │                       ▼
         │              ┌──────────────────┐
         └─────────────►│  Booking System  │
                        │  (In-Memory DB)  │
                        └──────────────────┘
```

## 🎯 Key Components

- **`AssistantService.java`**: Handles chat requests and reactive streaming
- **`Assistant.java`**: AI service interface with system prompts and function definitions
- **`FlightService.java`**: Business logic for booking operations and validation
- **`BookingTools.java`**: Function calling implementations for AI-booking integration
- **`@index.tsx`**: Main React component with chat interface and booking grid

## 📊 Demo Data

The application includes sample bookings with:
- 5 pre-configured customers (Romen, Jane, Mary, Jacob, Emily)
- Various flight routes between major airports (LAX, JFK, LHR, etc.)
- Different booking classes and statuses for testing

## 🔒 Security Features

- Anonymous access allowed for demo purposes
- Input validation for booking operations
- Business rule enforcement prevents invalid modifications
- Error handling for API failures and edge cases

## 🏭 Production Build

To build the application for production:

```bash
./mvnw -Pproduction package
```

To create a Docker image:

```bash
docker build -t airline-chatbot:latest .
```

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'Add amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

## 📝 License

This project is licensed under the MIT License - see the [LICENSE.md](LICENSE.md) file for details.

---

⭐ Star this repository if you found it helpful!

If you allow anonymous access to `src/main/frontend/views/task-list.tsx` (Hilla) or `TaskListView` (Flow), you’ll also 
need to update the method-level security annotations in `TaskService`. Without these changes, the views may load, but 
data fetching or saving will fail due to backend access restrictions.

## Removing Security

This project includes a basic, preconfigured security setup. If you prefer to implement your own security configuration 
from scratch, follow these steps to remove the existing one:

- Delete the `security` Java package.
- Delete the `src/main/frontend/security` directory.
- Delete the `src/main/frontend/index.tsx` file.

After these changes, you may encounter some minor compilation errors in both Java and TypeScript. These typically occur
in places where the current security setup is referenced - for example, integration tests that run as specific users,
or UI components (like the main layout) that display the current user's name and avatar.

To resolve these issues, either remove the affected code or refactor it to align with your custom security setup.
