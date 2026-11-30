# AI Study Helper

**A Multi-Model Explanation Tool for Students** — *One question, three AI explanations, one clear summary.*

CSIS 3275 — Software Engineering · Section 003 · Instructor: Zhe Yang
Prepared by: Madhav Hans

## Project description

AI Study Helper is a web application for students who struggle to understand difficult
course topics from a single explanation. A student types a topic or question (for example,
"classical conditioning" or "the SQ3R study method"), and the system sends the **same
question to three AI models**. Each model returns a structured response — a simple
explanation, a real-life example, and key points — and the system combines the responses
into **one final simplified summary**, adds practice questions, and shows where the models
agree and where they differ.

The tool is a study companion, not a homework machine: it helps students understand and
review material, and it always reminds them to verify important facts with their textbook
or instructor.

## Features

- **Multi-model explanations** — one question, three model cards (explanation, example, key points)
- **Final summary** — one plain-language combined summary
- **Comparison** — where the models agree and where they differ
- **Practice questions** — with show/hide answers
- **🃏 Flashcards** — flip through the questions as a deck
- **🎯 Self-check quiz** — reveal, self-assess, get a score and a review list
- **💬 Follow-up questions** — chat with the app about the summary
- **🔊 Listen** — browser text-to-speech reads the summary aloud
- **⬇️ Download notes** — export the result as a Markdown study file
- **🧭 Related topics** — one-click suggestions to keep exploring
- **🗂️ History** — past searches, view and delete
- **🌙 Dark mode** and **study stats** (searches, topics, streak) saved in your browser

## Architecture

```
Browser (Vue.js SPA)
        │  REST (JSON)
        ▼
Spring Boot backend  ── POST /api/explanations ──►  Model 1: OpenAI GPT-4o mini
   (RESTful API)     ── same question ──────────►  Model 2: Google Gemini Flash
        │                                        Model 3: Anthropic Claude Haiku
        │  summary + comparison + questions
        ▼
JSON response → Vue.js results page
```

- **Frontend:** Vue 3 + Vite
- **Backend:** Java 21 + Spring Boot (RESTful web service)
- **AI models:** OpenAI / Google Gemini / Anthropic — **server-side only** (keys are read
  from environment variables and never reach the browser)
- **Demo mode:** with no API keys configured, three built-in demo models answer from
  canned educational content, so the whole app works out of the box

## Repository structure

```
AIStudyHelper/
├── backend/                     # Java Spring Boot REST API
│   └── src/main/java/com/aistudyhelper/
│       ├── ai/                  # model clients (OpenAI, Gemini, Anthropic, demo)
│       ├── history/             # in-memory search history
│       ├── model/               # DTOs
│       └── web/                 # REST controller
├── frontend/                    # Vue 3 + Vite single-page app
│   └── src/                     # views, components, styles
├── DocumentsAndReports/
│   ├── MH801-proposal.docx      # Phase 1 proposal (Word, for submission)
│   └── MH801-proposal.pdf       # Phase 1 proposal (PDF copy)
└── tools/
    └── build_proposal.py        # Generator script for the proposal documents
```

## Installation instructions

### Requirements

- **Java 17 or newer** (developed on Java 21/26)
- **Maven 3.9+**
- **Node.js 18+ and npm** — only needed to rebuild the frontend; the backend already
  serves a pre-built copy

### Quick start (demo mode, no API keys needed)

```bash
cd backend
mvn spring-boot:run
```

Then open **http://localhost:8080** in your browser. The backend serves the built Vue.js
frontend from its static folder, and the three demo models answer immediately.

Try the example chips on the home page: *Classical conditioning, SQ3R study method,
Photosynthesis, Gravity, Supply and demand, Binary search* — or type any topic.

### Connect real AI models (optional)

Export one or more API keys before starting the backend. Any provider without a key
falls back to its demo model automatically.

```bash
export OPENAI_API_KEY="sk-..."        # https://platform.openai.com
export GEMINI_API_KEY="AI..."         # https://aistudio.google.com
export ANTHROPIC_API_KEY="sk-ant-..." # https://console.anthropic.com
cd backend
mvn spring-boot:run
```

The header of the app shows how many models are live (e.g., "2/3 live models").

### Frontend development (hot reload)

```bash
cd frontend
npm install
npm run dev        # http://localhost:5173, proxies /api to :8080
```

Rebuild and ship the frontend into the backend's static folder:

```bash
cd frontend
npm run build
cp -r dist/* ../backend/src/main/resources/static/
```

## REST API

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/explanations` | Body `{"topic": "...", "level": "Beginner"}` → summary, 3 model responses, comparison, practice questions, related topics |
| POST | `/api/followup` | Body `{"topic", "summary", "question"}` → follow-up answer about the summary |
| GET | `/api/history` | List of past searches |
| GET | `/api/history/{id}` | One saved result |
| DELETE | `/api/history/{id}` | Delete a saved result |
| GET | `/api/health` | Service status and which models are live |

Validation: empty topics are rejected with HTTP 400; topics are limited to 300
characters; model calls time out after 30 seconds and show a Retry button (see the user
stories in the proposal).

## Documents

- `DocumentsAndReports/MH801-proposal.docx` — Phase 1 project proposal: background,
  22 user stories with Given/When/Then acceptance criteria, and the project log.
- `DocumentsAndReports/MH801-proposal.pdf` — PDF copy of the same document.

## Roadmap

- Persist search history in H2/MySQL instead of memory
- User accounts so history is private per student
- Support for pasted text and image uploads of study material
