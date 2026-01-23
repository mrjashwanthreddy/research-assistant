# Research Assistant with Gemini AI

![Java](https://img.shields.io/badge/Java-21-orange?style=flat-square&logo=openjdk)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.4.1-green?style=flat-square&logo=spring)
![WebFlux](https://img.shields.io/badge/WebFlux-Reactive-blue?style=flat-square&logo=spring)
![Gemini](https://img.shields.io/badge/Gemini-2.5%20Flash-purple?style=flat-square&logo=google)

A powerful Spring Boot application that integrates **Google Gemini AI** to provide intelligent research assistance capabilities. This application serves as a backend API for content summarization and topic suggestion, with a companion Chrome extension for seamless browser integration.

## 👤 Author

**Jashwanth Reddy**

- **GitHub**: [@mrjashwanthreddy](https://github.com/mrjashwanthreddy)
- **LinkedIn**: [@jashwanth-java-developer](https://www.linkedin.com/in/jashwanth-java-developer/)
- **Instagram**: [@mrjashwanthreddy](https://www.instagram.com/mr.jashwanthreddy/)

## 🚀 Features

- **AI-Powered Content Summarization**: Automatically generate concise summaries of any text content using Gemini 2.5 Flash model.
- **Intelligent Topic Suggestions**: Get related topics and further reading recommendations based on your content.
- **RESTful API**: Clean and simple REST endpoints for easy integration.
- **Reactive WebClient**: Non-blocking HTTP client implementation using Spring WebFlux for optimal performance.
- **Chrome Extension Integration**: Includes a browser extension for seamless content processing directly from web pages.
- **Cross-Origin Support**: CORS enabled for flexible frontend integration.
- **Lombok Integration**: Reduced boilerplate code with automatic getter/setter generation.

## 🛠️ Tech Stack

- **Java 21** with Preview Features enabled
- **Spring Boot 3.4.1**
- **Spring WebFlux** for reactive programming
- **Spring Web** for REST API
- **Google Gemini AI** (2.5 Flash model)
- **Lombok** for code simplification
- **Maven** for dependency management

## 📋 Prerequisites

- **Java 21** or higher
- **Maven 3.6+**
- **Google Gemini API Key** - [Get your API key](https://makersuite.google.com/app/apikey)

## ⚙️ Installation & Setup

1. **Clone the repository**

   ```bash
   git clone https://github.com/mrjashwanthreddy/research-assistant.git
   cd research-assistant
   ```

2. **Configure API Key**

   Set your Gemini API key as an environment variable:

   _Windows (PowerShell):_

   ```powershell
   $env:GEMINI_KEY="your-api-key-here"
   ```

   _Linux/Mac:_

   ```bash
   export GEMINI_KEY="your-api-key-here"
   ```

   Alternatively, you can modify `src/main/resources/application.properties`:

   ```properties
   gemini.api.key=your-api-key-here
   ```

3. **Build the project**
   ```bash
   ./mvnw clean install
   ```

## 🏃♂️ Running the Application

Start the application using Maven:

```bash
./mvnw spring-boot:run
```

The application will start on `http://localhost:8080`

## 📡 API Endpoints

### Process Content

**Endpoint:** `POST /api/research/process`

**Request Body:**

```json
{
  "content": "Your text content here",
  "operation": "summarize"
}
```

**Operations:**

- `summarize` - Generate a concise summary of the content
- `suggest` - Get related topics and further reading suggestions

**Example using cURL:**

```bash
curl -X POST http://localhost:8080/api/research/process \
  -H "Content-Type: application/json" \
  -d '{
    "content": "Artificial intelligence is transforming the way we work...",
    "operation": "summarize"
  }'
```

**Response:**

```
A clear and concise summary of the provided content...
```

## 🧩 Chrome Extension

The project includes a Chrome extension located in the `research-assistant-extension` directory that allows you to:

- Select text on any webpage
- Right-click to summarize or get suggestions
- View results in a convenient side panel

### Installing the Extension

1. Open Chrome and navigate to `chrome://extensions/`
2. Enable "Developer mode" in the top right
3. Click "Load unpacked"
4. Select the `research-assistant-extension` folder
5. The extension is now ready to use!

## 🏗️ Project Structure

```
research-assistant/
├── src/
│   ├── main/
│   │   ├── java/com/research/assistant/
│   │   │   ├── controller/
│   │   │   │   └── ResearchController.java      # REST API endpoints
│   │   │   ├── service/
│   │   │   │   └── ResearchService.java         # Business logic & Gemini integration
│   │   │   ├── dto/
│   │   │   │   ├── ResearchRequest.java         # Request DTO
│   │   │   │   └── GeminiResponse.java          # Response DTO
│   │   │   └── ResearchAssistantApplication.java
│   │   └── resources/
│   │       └── application.properties            # Configuration
│   └── test/
├── research-assistant-extension/                 # Chrome extension files
│   ├── manifest.json
│   ├── sidepanel.html
│   ├── sidepanel.js
│   ├── sidepanel.css
│   └── background.js
├── pom.xml
└── README.md
```

## 🔧 Configuration

Key configuration properties in `application.properties`:

```properties
spring.application.name=research-assistant
gemini.api.url=https://generativelanguage.googleapis.com/v1beta/models/gemini-2.5-flash:generateContent?key=
gemini.api.key=${GEMINI_KEY}
```

## 🧪 Testing

Run the test suite:

```bash
./mvnw test
```

## 🚀 Building for Production

Create a production-ready JAR:

```bash
./mvnw clean package
```

Run the JAR:

```bash
java --enable-preview -jar target/research-assistant-0.0.1-SNAPSHOT.jar
```

## 🤝 Contributing

Contributions are welcome! Please feel free to submit a Pull Request.

## 📝 License

This project is open source and available under the [MIT License](LICENSE).

## 🙏 Acknowledgments

- Google Gemini AI for providing the powerful language model
- Spring Boot team for the excellent framework
- All contributors and users of this project

## 📧 Contact

For questions or support, please reach out through:

- GitHub Issues: [Create an issue](https://github.com/mrjashwanthreddy/research-assistant/issues)
- LinkedIn: [@jashwanth-java-developer](https://www.linkedin.com/in/jashwanth-java-developer/)

---

⭐ If you find this project helpful, please consider giving it a star!
