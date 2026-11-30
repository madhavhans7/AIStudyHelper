<script setup>
import { ref, computed } from 'vue'
import Flashcards from './Flashcards.vue'
import QuizMode from './QuizMode.vue'
import { followUp } from '../api.js'

const props = defineProps({
  result: { type: Object, required: true },
  topic: { type: String, default: '' }
})
const emit = defineEmits(['new-search', 'retry', 'related'])

const mode = ref('summary')            // 'summary' | 'flashcards' | 'quiz'
const shownAnswers = ref({})
const speaking = ref(false)

// ---- follow-up chat ----
const chat = ref([])
const followUpInput = ref('')
const askingFollowUp = ref(false)
const followUpError = ref('')

const hasRelated = computed(() => (props.result.relatedTopics || []).length > 0)

function toggleAnswer(i) {
  shownAnswers.value[i] = !shownAnswers.value[i]
}

// ---- text to speech ----
function listen() {
  if (!('speechSynthesis' in window)) {
    alert('Your browser does not support text-to-speech.')
    return
  }
  if (speaking.value) {
    window.speechSynthesis.cancel()
    speaking.value = false
    return
  }
  const text = [
    props.result.summary,
    ...props.result.models.filter(m => !m.error).map(m => m.explanation)
  ].join(' ')
  const u = new SpeechSynthesisUtterance(text)
  u.rate = 1
  u.onend = () => (speaking.value = false)
  u.onerror = () => (speaking.value = false)
  speaking.value = true
  window.speechSynthesis.speak(u)
}

// ---- download study notes ----
function downloadNotes() {
  const r = props.result
  const lines = []
  lines.push(`# Study notes — ${props.topic}`)
  lines.push('')
  lines.push('## Summary')
  lines.push(r.summary)
  lines.push('')
  lines.push('## Model explanations')
  r.models.forEach((m, i) => {
    if (m.error) return
    lines.push(`### ${m.modelName}`)
    lines.push(m.explanation)
    lines.push('')
    lines.push(`Example: ${m.example}`)
    lines.push('')
  })
  lines.push('## Key points')
  r.models.forEach(m => {
    if (m.error) return
    m.keyPoints.forEach(k => lines.push(`- ${k}`))
  })
  lines.push('')
  lines.push('## Practice questions')
  r.practiceQuestions.forEach((q, i) => {
    lines.push(`**Q${i + 1}:** ${q.question}`)
    lines.push(`**A:** ${q.answer}`)
    lines.push('')
  })
  lines.push('---')
  lines.push('Generated with AI Study Helper. Verify important facts with your textbook or instructor.')
  const blob = new Blob([lines.join('\n')], { type: 'text/markdown' })
  const a = document.createElement('a')
  a.href = URL.createObjectURL(blob)
  a.download = `study-notes-${(props.topic || 'topic').replace(/[^\w-]+/g, '-').slice(0, 40)}.md`
  a.click()
  URL.revokeObjectURL(a.href)
}

// ---- follow-up ----
async function sendFollowUp() {
  const q = followUpInput.value.trim()
  if (!q || askingFollowUp.value) return
  chat.value.push({ role: 'user', text: q })
  followUpInput.value = ''
  askingFollowUp.value = true
  followUpError.value = ''
  try {
    const res = await followUp(props.topic, props.result.summary, q)
    chat.value.push({ role: 'assistant', text: res.answer, demo: res.demo })
  } catch (e) {
    followUpError.value = e.message || 'Could not get an answer.'
  } finally {
    askingFollowUp.value = false
  }
}
</script>

<template>
  <section>
    <!-- mode switcher -->
    <div class="mode-tabs">
      <button :class="{ active: mode === 'summary' }" @click="mode = 'summary'">📖 Results</button>
      <button :class="{ active: mode === 'flashcards' }" @click="mode = 'flashcards'">🃏 Flashcards</button>
      <button :class="{ active: mode === 'quiz' }" @click="mode = 'quiz'">🎯 Quiz</button>
    </div>

    <template v-if="mode === 'summary'">
      <!-- Final summary -->
      <article class="card summary-card">
        <div class="summary-head">
          <h2>📝 Final summary</h2>
          <div class="summary-actions">
            <button class="btn btn-ghost btn-small" @click="listen">{{ speaking ? '⏹ Stop listening' : '🔊 Listen' }}</button>
            <button class="btn btn-ghost btn-small" @click="downloadNotes">⬇️ Download notes</button>
          </div>
        </div>
        <p>{{ result.summary }}</p>
        <div v-if="hasRelated" class="chips">
          <span class="muted" style="margin-right:2px;">Keep exploring:</span>
          <button v-for="r in result.relatedTopics" :key="r" class="chip" @click="emit('related', r)">{{ r }}</button>
        </div>
      </article>

      <!-- Three model cards -->
      <div class="model-grid">
        <article v-for="(m, i) in result.models" :key="i" class="card model-card">
          <div class="model-head">
            <strong>{{ m.modelName }}</strong>
            <span :class="['badge', { live: !m.demo }]">{{ m.demo ? 'demo' : 'live' }}</span>
          </div>
          <template v-if="m.error">
            <p class="model-error">⚠️ {{ m.explanation }}</p>
            <div style="margin-top:12px;">
              <button class="btn btn-ghost btn-small" @click="emit('retry')">Retry</button>
            </div>
          </template>
          <template v-else>
            <h3>Simple explanation</h3>
            <p>{{ m.explanation }}</p>
            <h3>Real-life example</h3>
            <p>{{ m.example }}</p>
            <h3>Key points</h3>
            <ul>
              <li v-for="(k, j) in m.keyPoints" :key="j">{{ k }}</li>
            </ul>
          </template>
        </article>
      </div>

      <!-- Comparison -->
      <article class="card">
        <h2>⚖️ Where the models agree and differ</h2>
        <div v-if="!result.comparison.agreements.length && !result.comparison.differences.length" class="muted">
          Not enough responses to compare.
        </div>
        <template v-else>
          <div v-for="(a, i) in result.comparison.agreements" :key="'a' + i" class="compare-row agree">
            <div class="point">{{ a.point }}</div>
            <div class="models"><span v-for="m in a.models" :key="m" class="model-chip">✓ {{ m }}</span></div>
          </div>
          <div v-for="(d, i) in result.comparison.differences" :key="'d' + i" class="compare-row differ">
            <div class="point">{{ d.point }}</div>
            <div class="models"><span class="model-chip">only {{ d.model }}</span></div>
          </div>
        </template>
      </article>

      <!-- Practice questions -->
      <article class="card">
        <h2>🎯 Practice questions</h2>
        <div v-for="(q, i) in result.practiceQuestions" :key="i" class="qa">
          <p class="q">{{ i + 1 }}. {{ q.question }}</p>
          <button class="btn btn-ghost btn-small" @click="toggleAnswer(i)">
            {{ shownAnswers[i] ? 'Hide answer' : 'Show answer' }}
          </button>
          <p v-if="shownAnswers[i]" class="a">{{ q.answer }}</p>
          <p class="note muted" v-if="shownAnswers[i]">
            This answer was generated by AI — check it against your textbook or instructor.
          </p>
        </div>
      </article>

      <!-- Follow-up chat -->
      <article class="card">
        <h2>💬 Still confused? Ask a follow-up</h2>
        <div class="chat-box">
          <div v-for="(msg, i) in chat" :key="i" :class="['chat-msg', msg.role]">
            <span v-if="msg.role === 'assistant' && msg.demo" class="badge" style="margin-right:6px;">demo</span>
            {{ msg.text }}
          </div>
          <div v-if="askingFollowUp" class="chat-msg assistant">
            <span class="spinner" style="width:14px;height:14px;"></span> Thinking…
          </div>
          <p v-if="followUpError" class="error-banner">{{ followUpError }}</p>
        </div>
        <div class="chat-input">
          <input
            v-model="followUpInput"
            placeholder="e.g. Can you explain that with a different example?"
            @keydown.enter="sendFollowUp"
          />
          <button class="btn btn-primary btn-small" :disabled="askingFollowUp || !followUpInput.trim()" @click="sendFollowUp">
            Send
          </button>
        </div>
      </article>

      <div style="display:flex; gap:10px; flex-wrap:wrap;">
        <button class="btn btn-primary" @click="emit('new-search')">🔍 New search</button>
        <button class="btn btn-ghost" @click="emit('retry')">Ask the same question again</button>
      </div>
    </template>

    <Flashcards v-else-if="mode === 'flashcards'" :questions="result.practiceQuestions" @close="mode = 'summary'" />
    <QuizMode v-else-if="mode === 'quiz'" :questions="result.practiceQuestions" @close="mode = 'summary'" />
  </section>
</template>
