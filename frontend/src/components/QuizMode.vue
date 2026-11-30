<script setup>
import { ref, computed } from 'vue'

const props = defineProps({
  questions: { type: Array, required: true }
})
const emit = defineEmits(['close'])

const index = ref(0)
const revealed = ref(false)
const results = ref([])   // 'knew' | 'missed'

const total = computed(() => props.questions.length)
const current = computed(() => props.questions[index.value])
const finished = computed(() => results.value.length === total.value)
const score = computed(() => results.value.filter(r => r === 'knew').length)

function reveal() {
  revealed.value = true
}

function mark(knew) {
  results.value.push(knew ? 'knew' : 'missed')
  revealed.value = false
  index.value++
}

function restart() {
  index.value = 0
  revealed.value = false
  results.value = []
}
</script>

<template>
  <article class="card">
    <h2>🎯 Self-check quiz <span class="muted" style="margin-left:auto;">{{ index + 1 }} / {{ total }}</span></h2>

    <template v-if="!finished">
      <p class="qa q" style="font-size:16px;">{{ current.question }}</p>
      <template v-if="!revealed">
        <button class="btn btn-primary" @click="reveal">Reveal answer</button>
      </template>
      <template v-else>
        <p class="qa a">{{ current.answer }}</p>
        <p class="muted" style="margin:10px 0 6px;">How did you do? Be honest — retrieval practice only works that way.</p>
        <div style="display:flex; gap:10px;">
          <button class="btn btn-primary" @click="mark(true)">✅ I knew it</button>
          <button class="btn btn-ghost" @click="mark(false)">❌ I missed it</button>
        </div>
      </template>
    </template>

    <template v-else>
      <div class="quiz-score">
        <div class="score-circle" :class="{ weak: score < total / 2, mid: score >= total / 2 && score < total, full: score === total }">
          {{ score }} / {{ total }}
        </div>
        <p style="font-size:16px; margin:14px 0 4px;">
          {{ score === total ? 'Perfect! 🎉 You knew every answer.' : score >= total / 2 ? 'Good job! Review the missed ones below.' : 'Keep going — review and retry.' }}
        </p>
        <ul v-if="score < total" class="review-list">
          <li v-for="(q, i) in questions" :key="i" :class="{ missed: results[i] === 'missed' }">
            {{ results[i] === 'missed' ? '↻ ' : '✓ ' }}{{ q.question }}
          </li>
        </ul>
        <div style="display:flex; gap:10px; margin-top:14px;">
          <button class="btn btn-primary" @click="restart">Retry quiz</button>
          <button class="btn btn-ghost" @click="emit('close')">Back to results</button>
        </div>
      </div>
    </template>
  </article>
</template>
