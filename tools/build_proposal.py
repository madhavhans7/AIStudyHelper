#!/usr/bin/env python3
"""Build MH801-proposal.docx and MH801-proposal.pdf
CSIS 3275 Software Engineering - Phase 1: Project Proposal
Project: AI Study Helper: A Multi-Model Explanation Tool for Students
Author: Madhav Hans
"""
import os

OUT_DIR = os.path.join(os.path.dirname(os.path.abspath(__file__)), "..")
DOCX_PATH = os.path.join(OUT_DIR, "MH801-proposal.docx")
PDF_PATH = os.path.join(OUT_DIR, "MH801-proposal.pdf")

# ---------------------------------------------------------------------------
# CONTENT
# ---------------------------------------------------------------------------

TITLE = "AI Study Helper"
SUBTITLE = "A Multi-Model Explanation Tool for Students"
TAGLINE = "One question, three AI explanations, one clear summary."

BACKGROUND_PARAS = [
    ("1. Introduction", [
        "Many students find it difficult to understand certain course topics from a single explanation. "
        "Sometimes an explanation is too advanced, too short, or does not include enough examples. "
        "Artificial intelligence can help students learn by providing clear explanations, examples, and "
        "practice questions. However, using only one AI model may limit the quality and the variety of the "
        "information a student receives.",
        "This project proposes a simple AI-based study helper called \u201cAI Study Helper: A Multi-Model "
        "Explanation Tool for Students.\u201d The tool lets a student enter a difficult topic or question and "
        "receive explanations from multiple AI models. The system then combines the responses into one clear "
        "and easy-to-understand summary.",
    ]),
    ("2. Problem Statement", [
        "Students often struggle to understand new or difficult topics, especially when preparing for exams or "
        "reviewing class material. A single AI explanation may not always be clear enough, may miss important "
        "details, or may not match the student\u2019s learning level. Students need a simple tool that provides "
        "more than one explanation and helps them understand a topic in a beginner-friendly way.",
    ]),
    ("3. Project Objective", [
        "The main objective of this project is to design and develop a simple web-based AI study helper that "
        "uses multiple AI models to explain difficult academic topics. The system collects a topic from the "
        "student, sends the same question to several AI models, compares their responses, and provides one "
        "final simplified explanation with examples and practice questions.",
    ]),
    ("4. Target Users", [
        "The main users of this project are students who need help understanding course topics, preparing for "
        "tests, or reviewing material after class. The tool can be useful for high school, college, and "
        "university students in many subjects.",
    ]),
    ("5. Proposed Solution", [
        "The proposed solution is a web application where a student types a topic or question, such as "
        "\u201cclassical conditioning\u201d or \u201cthe SQ3R study method.\u201d The system sends the same "
        "request to three AI models. Each model provides a simple explanation, a real-life example, and the "
        "most important points.",
        "After receiving the responses, the system compares them and creates a final summary. The final output "
        "includes a simple explanation, examples, key terms, and practice questions. The tool also shows where "
        "the AI models agree and where they provide different examples or explanations.",
        "As required for this course, the application will be implemented as a web application using a "
        "RESTful web service. The backend will be built with the Java Spring Framework and the user interface "
        "with Vue.js. The backend exposes a REST API (for example, POST /api/explanations) that the Vue.js "
        "frontend calls; this keeps the AI model integrations and API keys on the server side and makes the "
        "service reusable by future clients.",
    ]),
    ("6. Main Features", [
        "Topic input: students can type a topic, question, or concept they want to understand.",
        "Multi-model explanations: the same question is sent to three AI models.",
        "Simple explanation: each AI model provides a beginner-friendly explanation.",
        "Examples: the system provides real-life examples to make the topic easier to understand.",
        "Key points: important terms and main ideas are listed clearly.",
        "Final summary: the system combines the responses into one clear answer.",
        "Practice questions: the tool generates a few short questions to help students test their understanding.",
        "Comparison section: the system shows agreements and differences between the AI responses.",
    ]),
    ("7. System Workflow", [
        "1. The student opens the web application.",
        "2. The student enters a topic or question in the input box.",
        "3. The system sends the same question to three AI models.",
        "4. Each AI model returns an explanation, an example, and key points.",
        "5. The system compares the responses and identifies similarities and differences.",
        "6. The system displays a final simplified explanation, examples, key terms, and practice questions.",
        "7. The student can use the output to study and review the topic.",
    ]),
    ("8. Tools and Technologies", [
        "Vue.js for the user interface.",
        "Java Spring Framework (Spring Boot) for the RESTful backend service.",
        "AI APIs (for example OpenAI, Google Gemini, or Anthropic) for generating the model responses.",
        "A model-council style multi-model feature that combines and compares the three responses.",
        "A simple database (such as H2 or MySQL) for storing search history, if required.",
    ]),
    ("9. Expected Outcome", [
        "The expected outcome is a working prototype that helps students understand difficult topics through "
        "multiple AI explanations. The tool provides a clear final summary, examples, key points, and practice "
        "questions. It supports learning by making explanations easier to understand, but it does not complete "
        "homework or assignments for students.",
    ]),
    ("10. Project Limitations", [
        "The AI models may sometimes provide incorrect or incomplete information.",
        "Students should verify important facts with their textbook, class notes, or instructor.",
        "The first version focuses on text-based topics and may not support images, videos, or PDF uploads.",
        "The accuracy of the final answer depends on the quality of the AI models and the clarity of the "
        "student\u2019s question.",
    ]),
    ("11. Conclusion", [
        "This project is simple, practical, and useful for students. It uses multiple AI models to provide "
        "different explanations for the same topic and combines them into one clear learning summary. The "
        "proposed AI Study Helper will help students understand difficult concepts, review course material, "
        "and prepare for exams in a more effective way.",
    ]),
]

# (id, epic, story, priority, points)
BACKLOG_TABLE = [
    ("US-01", "1. Asking a question", "Enter a topic or question in a search box", "Must", 2),
    ("US-02", "1. Asking a question", "Choose a learning level (Beginner / Intermediate / Advanced)", "Could", 2),
    ("US-03", "2. Multi-model explanations", "Send the same question to three AI models", "Must", 3),
    ("US-04", "2. Multi-model explanations", "Structured response: explanation, example, key points", "Must", 3),
    ("US-05", "2. Multi-model explanations", "One final summary combining the three responses", "Must", 3),
    ("US-06", "2. Multi-model explanations", "Comparison of agreements and differences between models", "Should", 2),
    ("US-07", "2. Multi-model explanations", "Practice questions with sample answers", "Must", 2),
    ("US-08", "2. Multi-model explanations", "Key terms with short definitions", "Should", 1),
    ("US-09", "3. History and review", "Saved search history for later review", "Should", 2),
    ("US-10", "3. History and review", "\u201cNew search\u201d button to clear results and start again", "Should", 1),
    ("US-11", "4. Trust, errors and quality", "Clear disclaimer that AI answers can be wrong", "Must", 1),
    ("US-12", "4. Trust, errors and quality", "Graceful handling of slow or failed AI calls", "Must", 2),
    ("US-13", "4. Trust, errors and quality", "API keys stored on the server only", "Must", 2),
    ("US-14", "4. Trust, errors and quality", "RESTful API for the Vue.js frontend and future clients", "Must", 2),
    ("US-15", "4. Trust, errors and quality", "Responsive layout that works on phones and laptops", "Should", 1),
    ("US-16", "4. Trust, errors and quality", "Show which model produced each answer and when", "Could", 1),
    ("US-17", "5. Active study and revision tools", "Ask follow-up questions about the summary", "Should", 2),
    ("US-18", "5. Active study and revision tools", "Flip through practice questions as flashcards", "Should", 2),
    ("US-19", "5. Active study and revision tools", "Self-check quiz with a final score", "Should", 2),
    ("US-20", "5. Active study and revision tools", "Download summary and key points as study notes", "Could", 1),
    ("US-21", "5. Active study and revision tools", "Listen to the summary read aloud", "Could", 1),
    ("US-22", "5. Active study and revision tools", "Related-topic suggestions to keep exploring", "Could", 1),
]

# (id, story_line, acceptance_criteria)
USER_STORIES = [
    ("US-01", "Must \u00b7 2 points \u2014 As a student, I want to enter a topic or question in a search box so that I can ask for an explanation in my own words.", [
        "Given the home page is open, when I type a topic between 1 and 300 characters, then the \u201cExplain\u201d button becomes active.",
        "Given the input box is empty or contains only spaces, when I press \u201cExplain\u201d, then the app shows the message \u201cPlease enter a topic or question\u201d and does not call any AI model.",
        "Given I have entered a valid topic, when I press \u201cExplain\u201d, then a loading indicator appears within one second and the button is disabled until the results arrive.",
    ]),
    ("US-02", "Could \u00b7 2 points \u2014 As a student, I want to choose a learning level (Beginner, Intermediate, Advanced) so that the explanations match how much I already know.", [
        "Given the search box, when I open the \u201cLearning level\u201d dropdown, then I see three options and \u201cBeginner\u201d is selected by default.",
        "Given I choose \u201cAdvanced\u201d, when the results load, then the explanations use advanced vocabulary and skip basic definitions.",
        "Given I choose \u201cBeginner\u201d, when the results load, then the explanations define all technical terms.",
    ]),
    ("US-03", "Must \u00b7 3 points \u2014 As a student, I want the same question sent to three different AI models so that I can compare more than one explanation.", [
        "Given I submit a topic, when the results page loads, then I see three clearly labelled response cards, one per model, with the model name shown on each card.",
        "Given one model takes longer than 30 seconds or fails, when the timeout or error occurs, then that card shows an error message with a Retry button and the other two cards still display normally.",
        "Given the results page, when I press Retry on a failed card, then only that model is called again and its card updates without reloading the other cards.",
    ]),
    ("US-04", "Must \u00b7 3 points \u2014 As a student, I want each model response to contain a simple explanation, a real-life example, and key points so that every answer is structured the same way.", [
        "Given a successful model response, when I open its card, then I see three labelled sections: \u201cSimple explanation\u201d, \u201cReal-life example\u201d, and \u201cKey points\u201d.",
        "Given a successful model response, when any of the three sections is empty, then the card shows \u201cThis model did not return this section\u201d instead of a blank area.",
        "Given the same question is asked twice, when both responses load, then the sections appear in the same order every time.",
    ]),
    ("US-05", "Must \u00b7 3 points \u2014 As a student, I want one final summary that combines the three model answers so that I get a single clear explanation instead of reading three long texts.", [
        "Given three successful responses, when the results page loads, then a \u201cFinal summary\u201d card appears above the individual model cards.",
        "Given the final summary, when I read it, then it is written in plain language and is no longer than 250 words.",
        "Given at least one model failed, when the results page loads, then the summary is built from the successful responses only and states how many models were used.",
    ]),
    ("US-06", "Should \u00b7 2 points \u2014 As a student, I want to see where the models agree and where they differ so that I can judge which parts of the answer are most reliable.", [
        "Given three successful responses, when the results page loads, then a \u201cComparison\u201d section lists the points the models agree on and the points where they differ.",
        "Given two or more models give different examples for the same concept, when the comparison section renders, then each different example is listed under \u201cDifferences\u201d with the model name beside it.",
        "Given only one successful response, when the results page loads, then the Comparison section shows \u201cNot enough responses to compare\u201d instead of an empty list.",
    ]),
    ("US-07", "Must \u00b7 2 points \u2014 As a student, I want practice questions about my topic so that I can test whether I really understood the explanation.", [
        "Given a successful explanation, when the results page loads, then a \u201cPractice questions\u201d section shows exactly three short questions about the topic.",
        "Given a practice question, when I press \u201cShow answer\u201d, then a model-generated sample answer appears below the question.",
        "Given the practice questions, when I view them, then a note states that the answers are generated by AI and should be checked with a textbook or instructor.",
    ]),
    ("US-08", "Should \u00b7 1 point \u2014 As a student, I want a short list of key terms with definitions so that I can learn the vocabulary of the topic quickly.", [
        "Given a successful explanation, when the results page loads, then a \u201cKey terms\u201d section lists between three and six terms.",
        "Given the key terms list, when I read it, then every term is followed by a one-sentence definition.",
    ]),
    ("US-09", "Should \u00b7 2 points \u2014 As a student, I want my past questions to be saved in a history list so that I can review them before an exam.", [
        "Given I have completed at least one search, when I open the History page, then I see my past topics with the date and time I searched them.",
        "Given the History page, when I click a past topic, then its saved results open again.",
        "Given a saved history entry, when I press Delete, then the entry is removed after I confirm the deletion.",
    ]),
    ("US-10", "Should \u00b7 1 point \u2014 As a student, I want a \u201cNew search\u201d button on the results page so that I can start a fresh question without going back to the home page.", [
        "Given the results page, when I press \u201cNew search\u201d, then the current results are cleared and the search box is shown with the cursor focused in it.",
        "Given I press \u201cNew search\u201d, when the page resets, then no AI call is made until I submit a new topic.",
    ]),
    ("US-11", "Must \u00b7 1 point \u2014 As a student, I want a clear disclaimer that AI answers can be wrong so that I remember to verify important facts with my instructor or textbook.", [
        "Given the home page, when I look below the search box, then I see: \u201cAI answers can be incorrect or incomplete. Verify important facts with your textbook, class notes, or instructor.\u201d",
        "Given any results page, when I scroll to the bottom, then the same disclaimer is visible.",
    ]),
    ("US-12", "Must \u00b7 2 points \u2014 As a student, I want the app to handle slow or failed AI calls without crashing so that I am never left with a frozen page.", [
        "Given a model call, when it takes longer than 30 seconds, then the call times out and the card shows \u201cThis model took too long\u201d with a Retry button.",
        "Given an AI service error (for example HTTP 429 or 500), when it occurs, then the app shows a friendly error message on that card and the rest of the page still works.",
    ]),
    ("US-13", "Must \u00b7 2 points \u2014 As a developer, I want all AI API keys stored on the server only so that they can never be copied from the browser.", [
        "Given the deployed application, when I view the page source and network requests, then no API key is visible anywhere.",
        "Given the backend code, when I inspect the configuration, then keys are read from environment variables, not from committed code.",
    ]),
    ("US-14", "Must \u00b7 2 points \u2014 As a developer, I want the backend to expose a RESTful API so that the Vue.js frontend and future mobile clients can use the same service.", [
        "Given the backend is running, when I send POST /api/explanations with {\u201ctopic\u201d: \u201c...\u201d, \u201clevel\u201d: \u201c...\u201d}, then I receive JSON containing summary, models, comparison, and practiceQuestions fields.",
        "Given an invalid request with a missing or empty topic, when it is sent, then the API returns HTTP 400 with a clear error message.",
        "Given the API documentation, when I open the README, then every endpoint and its request and response format is described.",
    ]),
    ("US-15", "Should \u00b7 1 point \u2014 As a student, I want the app to work on my phone as well as my laptop so that I can study anywhere.", [
        "Given a screen width of at least 360 px, when I open the app, then all cards, buttons, and text fit the screen without horizontal scrolling.",
        "Given a touch device, when I tap buttons and links, then every tap target is at least 44 \u00d7 44 px.",
    ]),
    ("US-16", "Could \u00b7 1 point \u2014 As a student, I want each answer to show which model produced it and when so that I know how fresh and how trustworthy the explanation is.", [
        "Given a model response card, when I look at its header, then I see the model name and the date and time the response was generated.",
        "Given the results page, when I view the footer, then I see a note that the models\u2019 knowledge has a cutoff date and they do not browse the live web.",
    ]),
    ("US-17", "Should \u00b7 2 points \u2014 As a student, I want to ask a follow-up question about the summary so that I can clear up the parts I still do not understand.", [
        "Given the results page, when I type a follow-up question in the chat box and press Send, then my question appears in the conversation thread.",
        "Given a follow-up question, when the answer arrives, then it appears in the thread under my question, and demo-mode answers are clearly marked as demo.",
        "Given an empty follow-up question, when I press Send, then the app shows \u201cPlease enter a follow-up question\u201d and sends nothing.",
    ]),
    ("US-18", "Should \u00b7 2 points \u2014 As a student, I want to flip through the practice questions as flashcards so that I can test my memory before an exam.", [
        "Given the results page, when I open the Flashcards tab, then the first practice question is shown as a card with a progress counter (1 of 3).",
        "Given a flashcard, when I tap it, then it flips to reveal the answer.",
        "Given the flashcards, when I press Next or Previous, then the card changes and the counter updates; the deck wraps around after the last card.",
    ]),
    ("US-19", "Should \u00b7 2 points \u2014 As a student, I want a self-check quiz with a final score so that I know which topics I still need to review.", [
        "Given the results page, when I open the Quiz tab, then the questions appear one at a time.",
        "Given a quiz question, when I reveal the answer, then I can mark it \u201cI knew it\u201d or \u201cI missed it\u201d before the next question appears.",
        "Given I finished all questions, when the quiz ends, then I see my score out of the total and a list of the questions I missed.",
    ]),
    ("US-20", "Could \u00b7 1 point \u2014 As a student, I want to download the summary and key points as a study notes file so that I can study offline.", [
        "Given the results page, when I press \u201cDownload notes\u201d, then a Markdown file downloads containing the summary, the key points, and the practice questions with answers.",
        "Given the downloaded file, when I open it, then the disclaimer \u201cVerify important facts with your textbook or instructor\u201d is included at the end.",
    ]),
    ("US-21", "Could \u00b7 1 point \u2014 As a student, I want to listen to the summary being read aloud so that I can study hands-free.", [
        "Given the results page, when I press Listen, then the browser reads the summary aloud using its built-in speech engine.",
        "Given the summary is being read, when I press Stop listening, then the reading stops immediately.",
        "Given a browser without speech support, when I press Listen, then the app shows a message saying the browser does not support text-to-speech.",
    ]),
    ("US-22", "Could \u00b7 1 point \u2014 As a student, I want related-topic suggestions with my results so that I can keep exploring connected ideas.", [
        "Given a successful explanation, when the results page loads, then a \u201cKeep exploring\u201d row shows three to five short related topic names.",
        "Given a related topic chip, when I click it, then a new search runs for that topic and the results page updates.",
    ]),
]

# (date, hours, description)
PROJECT_LOG = [
    ("Sep 25, 2026", "1.5", "Brainstormed three project ideas (AI study helper, campus food waste tracker, shared bill splitter) and compared them against the assignment rubric; chose the AI study helper because it addresses a clear student need and fits a one-term scope."),
    ("Sep 28, 2026", "1.0", "Watched the four required videos on user stories and acceptance criteria and practised writing one user story for the chosen idea."),
    ("Oct 1, 2026", "1.0", "Researched existing tools (ChatGPT, Perplexity, Khanmigo, Quizlet) to find what a multi-model study helper would add; noted the gaps for the Background section."),
    ("Oct 3, 2026", "1.5", "Wrote the first draft of the background and description sections (introduction, problem statement, objective, target users)."),
    ("Oct 5, 2026", "2.0", "Designed the system workflow, the feature list, and the REST API endpoints; checked the design against the Java Spring + Vue.js course requirement."),
    ("Oct 8, 2026", "2.5", "Wrote the 16 user stories with acceptance criteria, grouped them into four epics, and prioritized them (Must / Should / Could) with story points."),
    ("Oct 10, 2026", "1.5", "Reviewed the whole document against the grading rubric, improved wording, and checked formatting and grammar."),
    ("Oct 11, 2026", "1.0", "Final read-through, named the file MH801-proposal.docx as required, and prepared the document for submission."),
]

# ---------------------------------------------------------------------------
# DOCX
# ---------------------------------------------------------------------------

def build_docx(path):
    from docx import Document
    from docx.shared import Pt, RGBColor, Inches
    from docx.enum.text import WD_ALIGN_PARAGRAPH
    from docx.enum.table import WD_TABLE_ALIGNMENT
    from docx.oxml.ns import qn
    from docx.oxml import OxmlElement

    ORANGE = RGBColor(0xA8, 0x4B, 0x2B)
    DARK = RGBColor(0x32, 0x28, 0x21)

    doc = Document()

    # Base style
    style = doc.styles["Normal"]
    style.font.name = "Calibri"
    style.font.size = Pt(11)
    style.paragraph_format.space_after = Pt(6)
    style.paragraph_format.line_spacing = 1.15

    for h, sz, col in [("Heading 1", 16, ORANGE), ("Heading 2", 13, DARK)]:
        hs = doc.styles[h]
        hs.font.name = "Calibri"
        hs.font.size = Pt(sz)
        hs.font.bold = True
        hs.font.color.rgb = col
        hs.paragraph_format.space_before = Pt(14)
        hs.paragraph_format.space_after = Pt(6)

    def shade(cell, hexcolor):
        tcPr = cell._tc.get_or_add_tcPr()
        shd = OxmlElement("w:shd")
        shd.set(qn("w:val"), "clear")
        shd.set(qn("w:fill"), hexcolor)
        tcPr.append(shd)

    def para(text="", size=11, bold=False, italic=False, color=None, align=None,
             space_before=None, space_after=None):
        p = doc.add_paragraph()
        if align is not None:
            p.alignment = align
        if space_before is not None:
            p.paragraph_format.space_before = Pt(space_before)
        if space_after is not None:
            p.paragraph_format.space_after = Pt(space_after)
        r = p.add_run(text)
        r.font.size = Pt(size)
        r.bold = bold
        r.italic = italic
        if color is not None:
            r.font.color.rgb = color
        return p

    def bullet(text, bold_prefix=None, level=0):
        p = doc.add_paragraph(style="List Bullet" if level == 0 else "List Bullet 2")
        if bold_prefix:
            r = p.add_run(bold_prefix)
            r.bold = True
        p.add_run(text)
        p.paragraph_format.space_after = Pt(2)
        return p

    # ---------- Cover page ----------
    for _ in range(4):
        para()
    para("CSIS 3275 \u2014 Software Engineering", 13, bold=True, align=WD_ALIGN_PARAGRAPH.CENTER)
    para("Phase 1: Project Proposal", 12, align=WD_ALIGN_PARAGRAPH.CENTER)
    para()
    para(TITLE, 34, bold=True, color=ORANGE, align=WD_ALIGN_PARAGRAPH.CENTER, space_after=4)
    para(SUBTITLE, 18, bold=True, color=DARK, align=WD_ALIGN_PARAGRAPH.CENTER)
    para(TAGLINE, 12, italic=True, align=WD_ALIGN_PARAGRAPH.CENTER, space_after=30)
    para()
    para("Prepared by: Madhav Hans", 14, bold=True, align=WD_ALIGN_PARAGRAPH.CENTER)
    para("Instructor: Zhe Yang", 12, align=WD_ALIGN_PARAGRAPH.CENTER)
    para("Section: 003", 12, align=WD_ALIGN_PARAGRAPH.CENTER)
    para("Date: October 11, 2026", 12, align=WD_ALIGN_PARAGRAPH.CENTER)
    doc.add_page_break()

    # ---------- 1. Background ----------
    doc.add_heading("1. Project Background and Description", level=1)
    BULLET_SECTIONS = {"6. Main Features", "8. Tools and Technologies", "10. Project Limitations"}
    for heading, paras in BACKGROUND_PARAS:
        doc.add_heading(heading, level=2)
        for t in paras:
            if heading in BULLET_SECTIONS:
                bullet(t)
            else:
                para(t)

    # ---------- 2. User stories ----------
    doc.add_page_break()
    doc.add_heading("2. Product Backlog: User Stories and Acceptance Criteria", level=1)
    para("This section defines the functionality of the system from the user\u2019s perspective. "
         "Each user story follows the format \u201cAs a <user>, I want <goal> so that <benefit>\u201d and includes "
         "acceptance criteria written in the Given / When / Then format. Stories are grouped into four epics and "
         "prioritized using Must / Should / Could; story points give a rough estimate of effort.", size=11)

    doc.add_heading("2.1 Backlog Overview", level=2)
    table = doc.add_table(rows=1, cols=5)
    table.style = "Table Grid"
    table.alignment = WD_TABLE_ALIGNMENT.CENTER
    hdr = table.rows[0].cells
    for i, htxt in enumerate(["ID", "Epic", "User story (summary)", "Priority", "Points"]):
        hdr[i].text = htxt
        for p in hdr[i].paragraphs:
            for r in p.runs:
                r.bold = True
                r.font.size = Pt(10)
        shade(hdr[i], "F3E2D6")
    for row in BACKLOG_TABLE:
        cells = table.add_row().cells
        for i, val in enumerate(row):
            cells[i].text = str(val)
            for p in cells[i].paragraphs:
                for r in p.runs:
                    r.font.size = Pt(10)
    para("", space_after=2)

    doc.add_heading("2.2 User Stories with Acceptance Criteria", level=2)
    current_epic = None
    for sid, story, acs in USER_STORIES:
        epic_label = next((r[1] for r in BACKLOG_TABLE if r[0] == sid), "")
        if epic_label != current_epic:
            current_epic = epic_label
            doc.add_heading("Epic " + epic_label[0] + " \u2014 " + epic_label.split(". ")[1], level=2)
        p = doc.add_paragraph()
        r = p.add_run(sid + ": ")
        r.bold = True
        r.font.color.rgb = ORANGE
        p.add_run(story)
        p.paragraph_format.space_after = Pt(2)
        pa = doc.add_paragraph()
        ra = pa.add_run("Acceptance criteria:")
        ra.italic = True
        ra.font.size = Pt(10)
        pa.paragraph_format.space_after = Pt(2)
        for ac in acs:
            bullet(ac)

    # ---------- 3. Project log ----------
    doc.add_page_break()
    doc.add_heading("3. Project Log", level=1)
    para("Work completed for Phase 1 (proposal), logged in small dated chunks.")
    table = doc.add_table(rows=1, cols=3)
    table.style = "Table Grid"
    hdr = table.rows[0].cells
    for i, htxt in enumerate(["Date", "Number of Hours", "Description of work done"]):
        hdr[i].text = htxt
        for p in hdr[i].paragraphs:
            for r in p.runs:
                r.bold = True
                r.font.size = Pt(10)
        shade(hdr[i], "F3E2D6")
    total = 0.0
    for date, hours, desc in PROJECT_LOG:
        cells = table.add_row().cells
        cells[0].text = date
        cells[1].text = hours
        cells[2].text = desc
        for c in cells:
            for p in c.paragraphs:
                for r in p.runs:
                    r.font.size = Pt(10)
        total += float(hours)
    row = table.add_row().cells
    row[0].text = "Total"
    row[1].text = f"{total:.1f}"
    row[2].text = ""
    for c in row:
        for p in c.paragraphs:
            for r in p.runs:
                r.bold = True
                r.font.size = Pt(10)

    doc.save(path)
    print("DOCX saved:", path)


# ---------------------------------------------------------------------------
# PDF
# ---------------------------------------------------------------------------

def build_pdf(path):
    from reportlab.lib.pagesizes import letter
    from reportlab.lib.styles import getSampleStyleSheet, ParagraphStyle
    from reportlab.lib.units import inch
    from reportlab.lib import colors
    from reportlab.lib.enums import TA_CENTER
    from reportlab.platypus import (SimpleDocTemplate, Paragraph, Spacer, PageBreak,
                                    Table, TableStyle)

    ORANGE = colors.HexColor("#A84B2B")
    DARK = colors.HexColor("#322821")
    PEACH = colors.HexColor("#F3E2D6")
    MUTED = colors.HexColor("#716358")

    styles = getSampleStyleSheet()
    body = ParagraphStyle("BodyX", parent=styles["Normal"], fontName="Helvetica",
                          fontSize=10.5, leading=14.5, spaceAfter=6, textColor=DARK)
    h1 = ParagraphStyle("H1X", parent=styles["Heading1"], fontName="Helvetica-Bold",
                        fontSize=16, leading=20, spaceBefore=14, spaceAfter=8, textColor=ORANGE)
    h2 = ParagraphStyle("H2X", parent=styles["Heading2"], fontName="Helvetica-Bold",
                        fontSize=12.5, leading=16, spaceBefore=10, spaceAfter=5, textColor=DARK)
    bullet = ParagraphStyle("BulX", parent=body, leftIndent=16, bulletIndent=6, spaceAfter=2)

    story = []

    # Cover
    story.append(Spacer(1, 2.2 * inch))
    story.append(Paragraph("CSIS 3275 \u2014 Software Engineering", ParagraphStyle(
        "cv1", parent=body, alignment=TA_CENTER, fontSize=12, spaceAfter=2)))
    story.append(Paragraph("Phase 1: Project Proposal", ParagraphStyle(
        "cv2", parent=body, alignment=TA_CENTER, fontSize=11, spaceAfter=14)))
    story.append(Paragraph(TITLE, ParagraphStyle(
        "cv3", parent=body, alignment=TA_CENTER, fontName="Helvetica-Bold",
        fontSize=30, leading=36, textColor=ORANGE, spaceAfter=6)))
    story.append(Paragraph(SUBTITLE, ParagraphStyle(
        "cv4", parent=body, alignment=TA_CENTER, fontName="Helvetica-Bold",
        fontSize=16, textColor=DARK, spaceAfter=8)))
    story.append(Paragraph(TAGLINE, ParagraphStyle(
        "cv5", parent=body, alignment=TA_CENTER, fontName="Helvetica-Oblique",
        fontSize=12, textColor=MUTED, spaceAfter=34)))
    story.append(Spacer(1, 0.4 * inch))
    story.append(Paragraph("Prepared by: Madhav Hans", ParagraphStyle(
        "cv6", parent=body, alignment=TA_CENTER, fontName="Helvetica-Bold", fontSize=13)))
    story.append(Paragraph("Instructor: Zhe Yang", ParagraphStyle(
        "cv7", parent=body, alignment=TA_CENTER)))
    story.append(Paragraph("Section: 003", ParagraphStyle("cv8", parent=body, alignment=TA_CENTER)))
    story.append(Paragraph("Date: October 11, 2026", ParagraphStyle(
        "cv9", parent=body, alignment=TA_CENTER)))
    story.append(PageBreak())

    # 1. Background
    story.append(Paragraph("1. Project Background and Description", h1))
    BULLET_SECTIONS = {"6. Main Features", "8. Tools and Technologies", "10. Project Limitations"}
    for heading, paras in BACKGROUND_PARAS:
        story.append(Paragraph(heading, h2))
        for t in paras:
            if heading in BULLET_SECTIONS:
                story.append(Paragraph("&bull; " + t, bullet))
            else:
                story.append(Paragraph(t, body))

    # 2. User stories
    story.append(PageBreak())
    story.append(Paragraph("2. Product Backlog: User Stories and Acceptance Criteria", h1))
    story.append(Paragraph(
        "This section defines the functionality of the system from the user\u2019s perspective. Each user "
        "story follows the format \u201cAs a &lt;user&gt;, I want &lt;goal&gt; so that &lt;benefit&gt;\u201d "
        "and includes acceptance criteria written in the Given / When / Then format. Stories are grouped "
        "into four epics and prioritized using Must / Should / Could; story points give a rough estimate "
        "of effort.", body))

    story.append(Paragraph("2.1 Backlog Overview", h2))
    data = [["ID", "Epic", "User story (summary)", "Priority", "Points"]]
    for row in BACKLOG_TABLE:
        data.append([row[0], row[1], row[2], row[3], str(row[4])])
    t = Table(data, colWidths=[0.6 * inch, 1.55 * inch, 3.1 * inch, 0.7 * inch, 0.55 * inch])
    t.setStyle(TableStyle([
        ("FONTNAME", (0, 0), (-1, 0), "Helvetica-Bold"),
        ("FONTSIZE", (0, 0), (-1, -1), 8.5),
        ("BACKGROUND", (0, 0), (-1, 0), PEACH),
        ("TEXTCOLOR", (0, 0), (-1, -1), DARK),
        ("GRID", (0, 0), (-1, -1), 0.5, colors.HexColor("#E3D5C7")),
        ("VALIGN", (0, 0), (-1, -1), "TOP"),
        ("TOPPADDING", (0, 0), (-1, -1), 4),
        ("BOTTOMPADDING", (0, 0), (-1, -1), 4),
    ]))
    story.append(t)
    story.append(Spacer(1, 8))

    story.append(Paragraph("2.2 User Stories with Acceptance Criteria", h2))
    current_epic = None
    for sid, story_line, acs in USER_STORIES:
        epic_label = next((r[1] for r in BACKLOG_TABLE if r[0] == sid), "")
        if epic_label != current_epic:
            current_epic = epic_label
            story.append(Paragraph("Epic " + epic_label[0] + " \u2014 " + epic_label.split(". ")[1], h2))
        story.append(Paragraph(f"<b><font color='#A84B2B'>{sid}:</font></b> {story_line}", body))
        story.append(Paragraph("<i>Acceptance criteria:</i>", ParagraphStyle(
            "acs", parent=body, fontSize=9.5, leading=13, spaceAfter=2)))
        for ac in acs:
            story.append(Paragraph("&bull; " + ac, bullet))

    # 3. Project log
    story.append(PageBreak())
    story.append(Paragraph("3. Project Log", h1))
    story.append(Paragraph("Work completed for Phase 1 (proposal), logged in small dated chunks.", body))
    data = [["Date", "Number of Hours", "Description of work done"]]
    total = 0.0
    for date, hours, desc in PROJECT_LOG:
        data.append([date, hours, desc])
        total += float(hours)
    data.append(["Total", f"{total:.1f}", ""])
    t = Table(data, colWidths=[1.0 * inch, 0.85 * inch, 4.65 * inch])
    t.setStyle(TableStyle([
        ("FONTNAME", (0, 0), (-1, 0), "Helvetica-Bold"),
        ("FONTSIZE", (0, 0), (-1, -1), 9),
        ("BACKGROUND", (0, 0), (-1, 0), PEACH),
        ("TEXTCOLOR", (0, 0), (-1, -1), DARK),
        ("GRID", (0, 0), (-1, -1), 0.5, colors.HexColor("#E3D5C7")),
        ("VALIGN", (0, 0), (-1, -1), "TOP"),
        ("TOPPADDING", (0, 0), (-1, -1), 4),
        ("BOTTOMPADDING", (0, 0), (-1, -1), 4),
        ("FONTNAME", (0, -1), (-1, -1), "Helvetica-Bold"),
    ]))
    story.append(t)

    doc = SimpleDocTemplate(path, pagesize=letter,
                            leftMargin=0.9 * inch, rightMargin=0.9 * inch,
                            topMargin=0.9 * inch, bottomMargin=0.9 * inch,
                            title=TITLE + " \u2014 Proposal",
                            author="Madhav Hans")
    doc.build(story)
    print("PDF saved:", path)


if __name__ == "__main__":
    build_docx(DOCX_PATH)
    build_pdf(PDF_PATH)
    print("Done.")
