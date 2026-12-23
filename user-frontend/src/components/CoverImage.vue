<template>
  <div class="cover-image" :class="{ 'is-round': round }" :style="{ borderRadius: round ? '50%' : null }">
    <img v-if="validSrc && !failed" :src="src" :alt="alt" @error="failed = true" />
    <div v-else class="ph" :style="phStyle">
      <span class="ph-char">{{ char }}</span>
      <span class="ph-ring a"></span>
      <span class="ph-ring b"></span>
    </div>
    <div class="overlay"><slot /></div>
  </div>
</template>

<script setup>
import { computed, ref, watch } from 'vue'
import { firstChar } from '@/utils/format'

const props = defineProps({
  src: { type: String, default: '' },
  seed: { type: String, default: '' },
  label: { type: String, default: '' },
  alt: { type: String, default: '' },
  round: { type: Boolean, default: false }
})

const failed = ref(false)
watch(() => props.src, () => { failed.value = false })

const validSrc = computed(() => {
  const s = props.src
  return !!s && (s.startsWith('http://') || s.startsWith('https://') || s.startsWith('data:') || s.startsWith('/'))
})

const char = computed(() => firstChar(props.label || props.seed))

// 国风配色组（朱、青、墨、金、紫、天青、赭、绿）
const PALETTE = [
  ['#8c2f27', '#c0563f'],
  ['#2f6b58', '#59a08a'],
  ['#39405a', '#6b7290'],
  ['#8a6a2f', '#c9a24a'],
  ['#5a3a52', '#8a5f86'],
  ['#2b4a6b', '#5a86ad'],
  ['#6b3a2f', '#a3603f'],
  ['#3f5233', '#6f8a4f']
]

function hash(str) {
  let h = 0
  const s = String(str || '传统文化')
  for (let i = 0; i < s.length; i++) h = (h * 31 + s.charCodeAt(i)) >>> 0
  return h
}

const phStyle = computed(() => {
  const [c1, c2] = PALETTE[hash(props.seed || props.label) % PALETTE.length]
  return {
    backgroundImage: `radial-gradient(circle at 28% 22%, ${c2} 0%, ${c1} 58%, #2a2119 130%)`
  }
})
</script>

<style scoped>
.cover-image {
  position: relative;
  width: 100%;
  height: 100%;
  overflow: hidden;
  background: var(--paper-3);
}
.cover-image img {
  width: 100%;
  height: 100%;
  object-fit: cover;
}
.ph {
  position: absolute;
  inset: 0;
  display: flex;
  align-items: center;
  justify-content: center;
}
.ph-char {
  font-family: var(--font-serif);
  font-size: 42%;
  font-size: clamp(28px, 3.2vw, 56px);
  color: rgba(255, 250, 240, 0.92);
  font-weight: 700;
  text-shadow: 0 2px 12px rgba(0, 0, 0, 0.35);
  z-index: 2;
}
.ph-ring {
  position: absolute;
  border: 2px solid rgba(255, 250, 240, 0.16);
  border-radius: 50%;
}
.ph-ring.a { width: 66%; aspect-ratio: 1; }
.ph-ring.b { width: 42%; aspect-ratio: 1; border-style: dashed; border-color: rgba(255, 250, 240, 0.22); }
.overlay {
  position: absolute;
  inset: 0;
  z-index: 3;
}
</style>
