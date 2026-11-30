# AI Study Helper

**A Multi-Model Explanation Tool for Students** — *One question, three AI explanations, one clear summary.*

CSIS 3275 — Software Engineering · Section 003 · Instructor: Zhe Yang
Phase 1: Project Proposal · Prepared by: Madhav Hans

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

## Planned technology stack

| Layer | Technology |
|---|---|
| Frontend | Vue.js |
| Backend | Java Spring Framework (Spring Boot) — RESTful web service |
| AI models | AI APIs (e.g., OpenAI, Google Gemini, Anthropic) — server-side only |
| Data | H2 or MySQL (search history), if required |

## Repository structure

```
AIStudyHelper/
├── DocumentsAndReports/
│   ├── MH801-proposal.docx   # Phase 1 proposal (Word, for submission)
│   └── MH801-proposal.pdf    # Phase 1 proposal (PDF copy)
├── tools/
│   └── build_proposal.py     # Generator script for the proposal documents
└── README.md
```

## Proposal contents

The proposal document contains:

1. **Project Background and Description** — the problem, objective, target users,
   proposed solution, features, system workflow, tools, expected outcome, and limitations.
2. **Product Backlog: User Stories and Acceptance Criteria** — 16 user stories grouped
   into 4 epics, prioritized (Must / Should / Could) with story points, each with
   Given/When/Then acceptance criteria.
3. **Project Log** — dated work log for Phase 1.

## How to view the documents

- Open `DocumentsAndReports/MH801-proposal.pdf` in any PDF viewer.
- Open `DocumentsAndReports/MH801-proposal.docx` in Microsoft Word or Google Docs.

## Roadmap

The next phases of the course project will implement the application itself:
a Vue.js frontend calling the Spring Boot REST API, which orchestrates the three AI
models, builds the summary and comparison, and serves the practice questions.
