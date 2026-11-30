<script setup>
import { ref, computed } from 'vue'

const props = defineProps({
  questions: { type: Array, required: true }
})
const emit = defineEmits(['close'])

const index = ref(0)
const flipped = ref(false)

const total = computed(() => props.questions.length)
const card = computed(() => props.questions[index.value])

function next() {
  flipped.value = false
  index.value = (index.value + 1) % total.value
}

function prev() {
  flipped.value = false
  index.value = (index.value - 1 + total.value) % total.value
}
</script>

<template>
  <article class="card">
    <h2>🃏 Flashcards <span class="muted" style="margin-left:auto;">{{ index + 1 }} / {{ total }}</span></h2>

    <div class="flashcard" :class="{ flipped }" @click="flipped = !flipped">
      <div class="flash-inner">
        <div class="flash-face flash-front">
          <span class="flash-label">Question</span>
          <p>{{ card.question }}</p>
          <span class="flash-hint">Tap to reveal the answer</span>
        </div>
        <div class="flash-face flash-back">
          <span class="flash-label">Answer</span>
          <p>{{ card.answer }}</p>
        </div>
      </div>
    </div>

    <div class="flash-controls">
      <button class="btn btn-ghost btn-small" @click="prev">← Previous</button>
      <button class="btn btn-ghost btn-small" @click="flipped = !flipped">Flip</button>
      <button class="btn btn-ghost btn-small" @click="next">Next →</button>
      <button class="btn btn-ghost btn-small" @click="emit('close')">Done</button>
    </div>
  </article>
</template>
