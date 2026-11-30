<script setup>
import { ref } from 'vue'

const props = defineProps({
  stats: { type: Object, default: () => ({ searches: 0, topics: 0, streak: 0 }) }
})
const emit = defineEmits(['ask'])

const topic = ref('')
const level = ref('Beginner')
const error = ref('')
const loading = ref(false)

const EXAMPLES = [
  'Classical conditioning',
  'The SQ3R study method',
  'Photosynthesis',
  'Gravity',
  'Supply and demand',
  'Binary search'
]

function submit() {
  const t = topic.value.trim()
  if (!t) {
    error.value = 'Please enter a topic or question'
    return
  }
  if (t.length > 300) {
    error.value = 'Topic is limited to 300 characters'
    return
  }
  error.value = ''
  loading.value = true
  emit('ask', t, level.value)
  setTimeout(() => (loading.value = false), 600)
}
</script>

<template>
  <section>
    <div class="stats-row">
      <div class="stat-chip">🔍 {{ props.stats.searches }} searches</div>
      <div class="stat-chip">🧠 {{ props.stats.topics }} topics explored</div>
      <div class="stat-chip" v-if="props.stats.streak">🔥 {{ props.stats.streak }}-day study streak</div>
    </div>

    <div class="card search-box">
      <h2>What do you want to understand today?</h2>
      <textarea
        v-model="topic"
        placeholder="Type a topic or question, e.g. “classical conditioning” or “the SQ3R study method”"
        @keydown.ctrl.enter="submit"
        @keydown.meta.enter="submit"
      ></textarea>
      <div class="controls">
        <select v-model="level" aria-label="Learning level">
          <option>Beginner</option>
          <option>Intermediate</option>
          <option>Advanced</option>
        </select>
        <button class="btn btn-primary" :disabled="loading || !topic.trim()" @click="submit">
          {{ loading ? 'Asking…' : 'Explain' }}
        </button>
      </div>
      <p v-if="error" class="error-banner" style="margin-top:12px;">{{ error }}</p>
      <div class="chips">
        <span class="muted" style="margin-right:2px;">Try:</span>
        <button v-for="ex in EXAMPLES" :key="ex" class="chip" @click="topic = ex">{{ ex }}</button>
      </div>
      <p class="disclaimer">
        The same question is sent to three AI models; the app combines their answers into one summary,
        shows where they agree and differ, and gives you flashcards, a self-check quiz, and practice questions.
      </p>
    </div>
  </section>
</template>
