<script setup>
import { ref, onMounted } from 'vue'
import HomeView from './components/HomeView.vue'
import ResultsView from './components/ResultsView.vue'
import HistoryView from './components/HistoryView.vue'
import { ask, getHistoryItem, getHealth } from './api.js'

const view = ref('home')          // 'home' | 'results' | 'history'
const loading = ref(false)
const error = ref('')
const result = ref(null)
const askedTopic = ref('')
const askedLevel = ref('Beginner')
const models = ref([])
const dark = ref(false)
const stats = ref({ searches: 0, topics: [], lastDays: {} })

// ---- study stats (localStorage) ----
const STATS_KEY = 'aistudyhelper:stats'
const DARK_KEY = 'aistudyhelper:dark'

function loadStats() {
  try {
    const raw = localStorage.getItem(STATS_KEY)
    if (raw) stats.value = JSON.parse(raw)
  } catch { /* ignore */ }
}

function persistStats() {
  localStorage.setItem(STATS_KEY, JSON.stringify(stats.value))
}

function recordSearch(topic) {
  loadStats()
  const today = new Date().toISOString().slice(0, 10)
  stats.value.searches = (stats.value.searches || 0) + 1
  const topics = stats.value.topics || []
  if (!topics.includes(topic.toLowerCase())) topics.push(topic.toLowerCase())
  stats.value.topics = topics
  const days = stats.value.lastDays || {}
  days[today] = true
  stats.value.lastDays = days
  persistStats()
}

function streakDays() {
  let streak = 0
  const days = stats.value.lastDays || {}
  const d = new Date()
  // count back from today; allow a missed today (streak not broken until yesterday missing)
  if (!days[d.toISOString().slice(0, 10)]) d.setDate(d.getDate() - 1)
  while (days[d.toISOString().slice(0, 10)]) {
    streak++
    d.setDate(d.getDate() - 1)
  }
  return streak
}

// ---- dark mode ----
function applyDark() {
  document.documentElement.classList.toggle('dark', dark.value)
  localStorage.setItem(DARK_KEY, dark.value ? '1' : '0')
}

onMounted(async () => {
  loadStats()
  dark.value = localStorage.getItem(DARK_KEY) === '1'
  applyDark()
  try {
    const health = await getHealth()
    models.value = health.models || []
  } catch { /* backend not reachable yet; demo still works */ }
})

function toggleDark() {
  dark.value = !dark.value
  applyDark()
}

const liveCount = () => models.value.filter(m => !m.demo).length

async function runAsk(topic, level) {
  askedTopic.value = topic
  askedLevel.value = level
  loading.value = true
  error.value = ''
  try {
    result.value = await ask(topic, level)
    recordSearch(topic)
    view.value = 'results'
  } catch (e) {
    error.value = e.message || 'Something went wrong. Is the backend running?'
    view.value = 'home'
  } finally {
    loading.value = false
  }
}

async function openHistoryItem(id) {
  loading.value = true
  error.value = ''
  try {
    result.value = await getHistoryItem(id)
    view.value = 'results'
  } catch (e) {
    error.value = e.message || 'Could not load that history entry.'
  } finally {
    loading.value = false
  }
}

function newSearch() {
  result.value = null
  error.value = ''
  view.value = 'home'
}
</script>

<template>
  <header class="app-header">
    <div class="inner">
      <div class="header-row">
        <div>
          <h1>AI Study Helper</h1>
          <p class="tagline">One question, three AI explanations, one clear summary.</p>
        </div>
        <button class="dark-toggle" :title="dark ? 'Switch to light mode' : 'Switch to dark mode'" @click="toggleDark">
          {{ dark ? '☀️' : '🌙' }}
        </button>
      </div>
      <nav>
        <button :class="{ active: view === 'home' || view === 'results' }" @click="view = 'home'">New search</button>
        <button :class="{ active: view === 'history' }" @click="view = 'history'">History</button>
        <span v-if="models.length" class="tagline model-count">
          {{ liveCount() }}/{{ models.length }} live models
          <template v-if="liveCount() === 0">(demo mode)</template>
        </span>
      </nav>
    </div>
  </header>

  <main class="page">
    <div v-if="loading" class="loading">
      <span class="spinner"></span>
      <span>Asking three AI models… this can take a few seconds.</span>
    </div>

    <HomeView
      v-if="view === 'home' && !loading"
      :stats="{ searches: stats.searches || 0, topics: (stats.topics || []).length, streak: streakDays() }"
      @ask="runAsk"
    />

    <ResultsView
      v-else-if="view === 'results' && !loading && result"
      :result="result"
      :topic="askedTopic"
      @new-search="newSearch"
      @retry="runAsk(askedTopic, askedLevel)"
      @related="runAsk($event, askedLevel)"
    />

    <HistoryView v-else-if="view === 'history' && !loading" @open="openHistoryItem" />
  </main>

  <footer class="app-footer">
    AI answers can be incorrect or incomplete. Verify important facts with your textbook, class notes, or instructor.
  </footer>
</template>
