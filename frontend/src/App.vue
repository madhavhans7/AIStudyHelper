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

onMounted(async () => {
  try {
    const health = await getHealth()
    models.value = health.models || []
  } catch { /* backend not reachable yet; demo still works */ }
})

const liveCount = () => models.value.filter(m => !m.demo).length

async function runAsk(topic, level) {
  askedTopic.value = topic
  askedLevel.value = level
  loading.value = true
  error.value = ''
  try {
    result.value = await ask(topic, level)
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
      <h1>AI Study Helper</h1>
      <p class="tagline">One question, three AI explanations, one clear summary.</p>
      <nav>
        <button :class="{ active: view === 'home' || view === 'results' }" @click="view = 'home'">New search</button>
        <button :class="{ active: view === 'history' }" @click="view = 'history'">History</button>
        <span v-if="models.length" class="tagline" style="margin-left:auto; align-self:center;">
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

    <HomeView v-if="view === 'home' && !loading" @ask="runAsk" />

    <ResultsView
      v-else-if="view === 'results' && !loading && result"
      :result="result"
      @new-search="newSearch"
      @retry="runAsk(askedTopic, askedLevel)"
    />

    <HistoryView v-else-if="view === 'history' && !loading" @open="openHistoryItem" />
  </main>

  <footer class="app-footer">
    AI answers can be incorrect or incomplete. Verify important facts with your textbook, class notes, or instructor.
  </footer>
</template>
