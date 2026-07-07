# agentic-ai-engineering-copilot
Understand Any Repository in Minutes using Agentic AI, RAG &amp; Tool Calling.
# 🚀 AI Engineering Copilot

**AI Engineering Copilot** is an intelligent repository understanding platform that helps developers explore, understand, and navigate unfamiliar codebases using AI.

Instead of manually reading hundreds of source files, developers can upload a repository and interact with it through a conversational AI assistant capable of explaining classes, architectural responsibilities, dependencies, and implementation details.

The application combines **Retrieval-Augmented Generation (RAG)**, **LangChain4J Tool Calling**, **PostgreSQL + pgvector**, and a modern **React** interface to deliver an interactive engineering workspace.

---

## ✨ Key Features

### 📂 Repository Management

* Upload Java repositories as ZIP archives
* Automatic repository indexing
* Code chunk generation for semantic retrieval
* Repository metadata and indexing statistics

### 🤖 AI Engineering Workspace

* Conversational repository exploration
* Explain classes and implementation details
* Explain architectural responsibilities
* Dependency and collaboration analysis
* AI reasoning timeline showing tool usage
* Conversation memory across interactions

### 🔎 Repository Explorer

* Browse indexed classes
* AI-powered contextual actions
* Quick engineering prompts
* Interactive repository navigation

### 🧠 Retrieval-Augmented Generation (RAG)

* Semantic repository search
* PostgreSQL + pgvector vector storage
* LangChain4J embedding integration
* Repository-aware responses

### ⚙️ AI Tool Calling

The assistant can invoke specialized engineering tools including:

* Find Class
* Read Class
* Repository Information
* Semantic Search
* List Methods

Each response includes an **AI Reasoning Timeline**, making the decision-making process transparent.

## 🏗️ System Architecture

AI Engineering Copilot follows a layered architecture that combines a modern React frontend with a Spring Boot backend and an AI-powered repository understanding pipeline.

```text
                          +---------------------------+
                          |   React + Material UI     |
                          |  AI Engineering Workspace |
                          +------------+--------------+
                                       |
                                       |
                               REST APIs (Spring Boot)
                                       |
              +------------------------+------------------------+
              |                                                 |
              |                                                 |
      Repository Services                             AI Assistant Service
              |                                                 |
              |                                         LangChain4J
              |                                                 |
    +---------+---------+                        +---------------+----------------+
    |                   |                        |                                |
Repository Indexer   Repository APIs     Conversation Memory               Tool Calling
    |                                                |                                |
    |                                                |                                |
Code Chunking                                Chat Memory                  Repository Tool Kit
    |                                                                        |
    |                                                                        |
PostgreSQL + pgvector                     +-----------------------------------+------------------------------+
                                          |                 |                  |              |              |
                                   Find Class Tool   Read Class Tool   Semantic Search   List Methods   Repository Info
                                          |                 |                  |              |              |
                                          +-----------------+------------------+--------------+--------------+
                                                                    |
                                                              Repository Source
                                                                    |
                                                            Gemini 2.5 Flash Lite
```

### Request Flow

1. The user uploads a repository.
2. The backend extracts and indexes the repository.
3. Source code is split into semantic chunks.
4. Embeddings are generated and stored in PostgreSQL using pgvector.
5. During chat, LangChain4J decides which engineering tools to invoke.
6. Retrieved repository context is supplied to Gemini.
7. The AI generates repository-aware responses.
8. The frontend displays both the response and the AI reasoning timeline.

## 🛠️ Technology Stack

### Backend

* **Java 21**
* **Spring Boot 3**
* Spring Web
* Spring Data JPA
* Spring Validation
* Maven

### Artificial Intelligence

* **LangChain4J**
* Google **Gemini 2.5 Flash Lite**
* Ollama (Local LLM support)
* AI Tool Calling
* Conversation Memory

### Retrieval-Augmented Generation (RAG)

* PostgreSQL
* pgvector
* Semantic Search
* Google Embedding Model
* Repository Chunking Pipeline

### Frontend

* React 19
* TypeScript
* Material UI (MUI)
* React Router
* React Query (TanStack Query)
* Axios
* React Markdown
* Mermaid Diagram Support

### Database

* PostgreSQL
* pgvector Extension

### DevOps & Tooling

* Docker
* Git
* GitHub
* IntelliJ IDEA
* Visual Studio Code

---

## 📌 Core Engineering Concepts

The project demonstrates several modern AI engineering patterns:

* Retrieval-Augmented Generation (RAG)
* AI Tool Calling with LangChain4J
* Repository-aware Context Retrieval
* Conversation Memory
* Semantic Code Search
* Vector Embeddings
* Prompt Engineering
* Repository Indexing Pipeline
* AI Reasoning Timeline
* Interactive Engineering Workspace

---

## 🧩 Project Structure

```text
ai-engineering-copilot
│
├── backend
│   ├── repository
│   ├── indexing
│   ├── embedding
│   ├── ai
│   │   ├── assistant
│   │   ├── tools
│   │   ├── config
│   │   └── memory
│   ├── conversation
│   └── workspace
│
├── frontend
│   ├── dashboard
│   ├── repository
│   ├── workspace
│   │   ├── components
│   │   ├── hooks
│   │   ├── api
│   │   └── types
│   └── shared
│
└── database
    └── PostgreSQL + pgvector
```
## 🚀 Application Walkthrough

### 🏠 1. Dashboard

The Dashboard provides an overview of all uploaded repositories and their current indexing status.

**Capabilities**

* View uploaded repositories
* Repository status tracking
* Quick navigation to the AI Workspace
* Repository management

> 📷 **Screenshot:** Dashboard Overview

---

### 📤 2. Upload Repository

Developers can upload an existing Java project as a ZIP archive.

After upload, the repository is registered and prepared for indexing.

**Capabilities**

* ZIP repository upload
* Automatic validation
* Repository metadata extraction
* File counting

> 📷 **Screenshot:** Repository Upload

---

### ⚙️ 3. Repository Indexing

The indexing pipeline prepares the repository for AI-assisted exploration.

During indexing, the application:

* Extracts Java source files
* Parses repository structure
* Splits code into semantic chunks
* Generates embeddings
* Stores vectors in PostgreSQL using pgvector

This process enables Retrieval-Augmented Generation (RAG).

> 📷 **Screenshot:** Repository Indexing Status

---

### 💬 4. AI Engineering Workspace

The AI Workspace is the central experience of the application.

Developers can ask natural language questions about the repository while maintaining conversation context.

Example questions:

* Explain TaskController
* How does authentication work?
* Which classes collaborate with TaskService?
* Explain the architecture of this repository.
* Generate unit tests for TaskService.

The assistant answers using repository-aware context instead of generic LLM knowledge.

> 📷 **Screenshot:** AI Workspace

---

### 🌳 5. Repository Explorer

The Repository Explorer allows developers to browse indexed classes and launch AI-powered engineering actions.

Available actions include:

* 🧠 Explain Class
* 🏗 Explain Architecture Role
* 🔗 Explain Dependencies
* 🧪 Generate Unit Tests

This provides an IDE-like experience while leveraging AI to accelerate repository understanding.

> 📷 **Screenshot:** Repository Explorer

---

### 🤖 6. AI Reasoning Timeline

Every AI response includes a transparent reasoning timeline showing how the assistant solved the request.

Example:

```
🔍 Read Class
Reading TaskController.java

📋 List Methods
Listing repository methods

🤖 Gemini
Synthesizing final answer
```

This improves explainability by making AI tool usage visible to the developer.

> 📷 **Screenshot:** AI Reasoning Timeline

---

### 📊 7. Repository Information Panel

The Repository Information panel provides useful metadata about the indexed repository.

Displayed information includes:

* Repository name
* Current indexing status
* Total files
* Indexed code segments
* Index completion timestamp

This gives developers immediate visibility into repository health and indexing progress.

> 📷 **Screenshot:** Repository Information Panel

---

### 🧠 8. Retrieval-Augmented Generation (RAG)

Instead of answering purely from the language model's internal knowledge, AI Engineering Copilot retrieves relevant repository context before generating responses.

Workflow:

```
User Question
      ↓
Repository Tool Selection
      ↓
Semantic Search
      ↓
Relevant Source Code
      ↓
Gemini
      ↓
Repository-aware Response
```

This significantly improves response accuracy and grounds answers in the uploaded repository.

# ▶️ Running the Project

## Prerequisites

Install the following software before running the application:

* Java 21
* Maven 3.9+
* Node.js 22+
* PostgreSQL 16+
* pgvector Extension
* Git

---

## Clone the Repository

```bash
git clone https://github.com/<your-username>/ai-engineering-copilot.git

cd ai-engineering-copilot
```

---

## Configure PostgreSQL

Create a PostgreSQL database.

```sql
CREATE DATABASE copilot;
```

Enable pgvector.

```sql
CREATE EXTENSION vector;
```

---

## Configure the Backend

Update `application.properties`.

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/copilot
spring.datasource.username=postgres
spring.datasource.password=postgres

gemini.api.key=YOUR_API_KEY
```

---

## Run Backend

```bash
cd backend

mvn spring-boot:run
```

Backend runs on:

```
http://localhost:8080
```

---

## Run Frontend

```bash
cd frontend

npm install

npm run dev
```

Frontend runs on:

```
http://localhost:5173
```

---

## Typical Workflow

1. Upload a Java repository.
2. Start indexing.
3. Wait until indexing completes.
4. Open the AI Workspace.
5. Ask repository-related questions.
6. Explore classes using AI-powered actions.

The application will automatically retrieve relevant repository context before generating responses using Retrieval-Augmented Generation (RAG).

# 🚀 Future Roadmap

AI Engineering Copilot is designed as a foundation for an enterprise-grade AI development assistant. Future enhancements include:

## 🤖 Multi-Agent Architecture

Introduce specialized AI agents for:

* Code Understanding Agent
* Architecture Review Agent
* Test Generation Agent
* Refactoring Agent
* Documentation Agent

---

## 🏗 Architecture Intelligence

* Automatic architecture diagrams
* Sequence diagram generation
* Class dependency visualization
* Package relationship analysis

---

## 🔍 Advanced Repository Intelligence

* Cross-repository search
* Duplicate code detection
* Design pattern identification
* Technical debt analysis
* Code quality recommendations

---

## ☁ Cloud Native Deployment

* Docker Compose
* Kubernetes deployment
* Helm Charts
* GitHub Actions CI/CD
* Cloud deployment (GCP / Azure / AWS)

---

## 🔗 Developer Integrations

* GitHub
* GitLab
* Jira
* Confluence
* Slack
* Microsoft Teams

---

## 🧠 Model Context Protocol (MCP)

Support external engineering tools using MCP including:

* GitHub MCP Server
* Jira MCP Server
* Kubernetes MCP Server
* PostgreSQL MCP Server

---

## 📊 AI Observability

* Prompt tracing
* Token usage analytics
* Tool execution visualization
* Response quality evaluation
* Langfuse integration

---

## 💡 Enterprise Features

* Authentication & Authorization
* Team workspaces
* Repository permissions
* Audit logs
* Multi-project support

# 📖 Lessons Learned

Building AI Engineering Copilot provided valuable insights into developing production-ready AI applications.

### Key Learnings

* Retrieval-Augmented Generation (RAG) significantly improves response quality by grounding answers in repository context.
* AI Tool Calling enables deterministic engineering workflows while allowing the LLM to orchestrate specialized capabilities.
* Conversation memory creates a much more natural developer experience compared to isolated prompts.
* Vector databases such as pgvector make semantic code search practical for real-world repositories.
* Explainable AI, through an AI Reasoning Timeline, increases developer trust by exposing which tools were used to answer a question.

---

# 🎯 Conclusion

AI Engineering Copilot demonstrates how modern AI engineering techniques can simplify repository exploration and accelerate developer onboarding.

By combining Java, Spring Boot, React, LangChain4J, PostgreSQL, pgvector, and Google's Gemini models, the application delivers a practical AI-powered engineering workspace capable of understanding source code, retrieving relevant context, and assisting developers with repository exploration.

The project lays the foundation for future enterprise capabilities such as multi-agent systems, architecture analysis, cloud-native deployment, and Model Context Protocol (MCP) integrations.

