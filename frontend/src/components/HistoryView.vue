<script setup>
import { ref, onMounted } from 'vue'
import { getHistory, deleteHistoryItem } from '../api.js'

const emit = defineEmits(['open'])

const items = ref([])
const error = ref('')
const loading = ref(true)

async function load() {
  loading.value = true
  error.value = ''
  try {
    items.value = await getHistory()
  } catch (e) {
    error.value = 'Could not load history. Is the backend running?'
  } finally {
    loading.value = false
  }
}

async function remove(id) {
  try {
    await deleteHistoryItem(id)
    items.value = items.value.filter(i => i.id !== id)
  } catch (e) {
    error.value = 'Could not delete that entry.'
  }
}

function fmtDate(ts) {
  const d = new Date(ts)
  if (Number.isNaN(d.getTime())) return ts
  return d.toLocaleString(undefined, {
    year: 'numeric', month: 'short', day: 'numeric',
    hour: '2-digit', minute: '2-digit'
  })
}

onMounted(load)
</script>

<template>
  <section>
    <div class="card">
      <h2>🗂️ Search history</h2>
      <p v-if="error" class="error-banner">{{ error }}</p>
      <div v-if="loading" class="loading"><span class="spinner"></span><span>Loading…</span></div>
      <p v-else-if="!items.length" class="empty">
        No searches yet. Your past questions will appear here so you can review them before an exam.
      </p>
      <div v-for="item in items" :key="item.id" class="history-item">
        <div>
          <div class="topic" @click="emit('open', item.id)">{{ item.topic }}</div>
          <div class="meta">{{ item.level }} · {{ fmtDate(item.timestamp) }}</div>
        </div>
        <button class="btn btn-danger btn-small" @click="remove(item.id)">Delete</button>
      </div>
    </div>
  </section>
</template>
