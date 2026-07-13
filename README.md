# AI Chat Assistant API

A Spring Boot REST API that powers an AI chat assistant using Google's Gemini API. Send a message, get a structured JSON response — with validation, centralized error handling, and a configurable prompt layer.

## Project Overview

This project implements **Phase 2** of a multi-version chat platform. Phase 1 delivered a clean REST API for single-message chat, and Phase 2 adds conversation-based history so prompts and responses are stored and can be listed through dedicated endpoints.

## Tech Stack

| Layer | Technology |
|-------|------------|
| Language | Java 21 |
| Framework | Spring Boot 3.4 |
| HTTP Client | Spring RestClient |
| Validation | Jakarta Bean Validation |
| Build | Maven |
| AI Provider | Google Gemini API |

**Dependencies:** Spring Web, Validation, Lombok, DevTools, Configuration Processor

## Architecture

```
Client (Postman / Frontend)
        │
        ▼
  ChatController          POST /api/chat
        │
        ▼
   ChatService            Business logic
        │
   PromptBuilder           Wraps user input in tutor prompt
        │
        ▼
  GeminiService             HTTP call to Gemini API
        │
        ▼
   Gemini API
        │
        ▼
  ChatResponse              { response, timestamp }
```

## API Endpoints

### POST `/api/chat`

**Request**
```json
{
  "message": "Explain HashMap"
}
```

**Success Response (200)**
```json
{
  "response": "HashMap is a key-value data structure...",
  "timestamp": "2026-07-13T15:30:00Z"
}
```

**Validation Error (400)**
```json
{
  "status": 400,
  "error": "Validation Failed",
  "message": "Message must not be blank",
  "timestamp": "2026-07-13T15:30:00Z"
}
```

**Gemini Error (401 / 503)**
```json
{
  "status": 401,
  "error": "Unauthorized",
  "message": "Invalid Gemini API key",
  "timestamp": "2026-07-13T15:30:00Z"
}
```

### POST `/api/conversations`

**Request**
```json
{
  "title": "Java Basics"
}
```

**Success Response (201)**
```json
{
  "id": 1,
  "title": "Java Basics",
  "createdAt": "2026-07-13T15:00:00Z",
  "updatedAt": "2026-07-13T15:00:00Z"
}
```

### GET `/api/conversations`

**Success Response (200)**
```json
[
  {
    "id": 1,
    "title": "Java Basics",
    "createdAt": "2026-07-13T15:00:00Z",
    "updatedAt": "2026-07-13T15:00:00Z"
  }
]
```

## How to Run

### Prerequisites

- Java 21+ (Java 17+ supported)
- Maven 3.9+
- A [Gemini API key](https://aistudio.google.com/apikey)

### Setup

1. Clone the repository and open the project in IntelliJ.

2. Copy the example config and add your API key:
   ```bash
   cp src/main/resources/application.properties.example src/main/resources/application.properties
   ```

3. Set your API key (choose one):
   ```bash
   # Option A: environment variable (recommended)
   set GEMINI_API_KEY=your-actual-api-key

   # Option B: edit application.properties
   gemini.api-key=your-actual-api-key
   ```

4. Run the application:
   ```bash
   mvn spring-boot:run
   ```

5. Test with Postman or curl:
   ```bash
   curl -X POST http://localhost:8080/api/chat ^
     -H "Content-Type: application/json" ^
     -d "{\"message\":\"Explain HashMap\"}"
   ```

## Postman Test Cases

| Test | Input | Expected |
|------|-------|----------|
| Valid message | `"Explain HashMap"` | 200 + AI response |
| Empty string | `""` | 400 Validation Failed |
| Whitespace only | `"   "` | 400 Validation Failed |
| Large prompt | 5000+ char message | 200 or 429 |
| Special characters | `"What is @#$%^&*?"` | 200 |
| Invalid API key | wrong key in config | 401 |
| Gemini timeout | set `gemini.timeout-seconds=1` | 503 |

## Folder Structure

```
src/main/java/com/aichat/
├── AiChatApplication.java
├── controller/
│   ├── ChatController.java
│   └── ConversationController.java
├── service/
│   ├── ChatService.java
│   ├── ConversationService.java
│   └── GeminiService.java
├── dto/
│   ├── ChatRequest.java
│   ├── ChatResponse.java
│   ├── ConversationRequest.java
│   ├── GeminiRequest.java
│   └── GeminiResponse.java
├── model/
│   ├── ChatMessage.java
│   └── Conversation.java
├── repository/
│   ├── ChatMessageRepository.java
│   └── ConversationRepository.java
├── config/
│   └── GeminiConfig.java
├── exception/
│   ├── GlobalExceptionHandler.java
│   ├── GeminiException.java
│   └── ErrorResponse.java
└── util/
    └── PromptBuilder.java
```

## Future Improvements

### Version 2 — Chat History
- Spring Data JPA + MySQL
- `ChatHistory` entity (id, prompt, response, timestamp)

### Version 3 — Multiple Conversations
- `Conversation` + `ChatMessage` entities
- `@OneToMany` / `@ManyToOne` relationship

### Version 4 — Authentication
- Spring Security + JWT
- User-scoped chat history

### Version 5 — Full Product
- Search / delete / rename chats
- Markdown responses
- React frontend with dark theme and typing indicator
- Prompt templates

## License

MIT
