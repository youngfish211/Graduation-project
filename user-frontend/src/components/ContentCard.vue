<template>
  <component
    :is="to ? 'router-link' : 'div'"
    :to="to || undefined"
    class="c-item card-hover"
  >
    <div class="cover">
      <CoverImage :src="cover" :seed="seed || title" :label="title" :alt="title">
        <span v-if="badge" class="badge">
          <el-tag :type="badge.type || 'info'" effect="dark" size="small">{{ badge.text }}</el-tag>
        </span>
      </CoverImage>
    </div>
    <div class="body">
      <div class="c-title clamp-2">{{ title }}</div>
      <div v-if="summary" class="c-summary clamp-2">{{ summary }}</div>
      <div v-if="tags && tags.length" class="c-tags">
        <span
          v-for="(t, i) in tags"
          :key="i"
          class="pill"
          :class="t.cls ? 'pill-' + t.cls : ''"
        >{{ t.text }}</span>
      </div>
      <div class="c-meta">
        <span v-for="(m, i) in meta" :key="i" class="meta-item">
          <span v-if="i > 0" class="dot">·</span>{{ m }}
        </span>
      </div>
      <div class="c-foot">
        <slot name="foot" />
      </div>
    </div>
  </component>
</template>

<script setup>
import CoverImage from '@/components/CoverImage.vue'

defineProps({
  to: { type: [String, Object], default: '' },
  title: { type: String, default: '' },
  cover: { type: String, default: '' },
  seed: { type: String, default: '' },
  summary: { type: String, default: '' },
  badge: { type: Object, default: null },
  tags: { type: Array, default: () => [] },
  meta: { type: Array, default: () => [] }
})
</script>

<style scoped>
.c-summary {
  color: var(--ink-mute);
  font-size: 13.5px;
  line-height: 1.7;
  min-height: 2.4em;
}
.c-tags {
  display: flex;
  flex-wrap: wrap;
  gap: 6px;
}
.c-meta .meta-item:first-child .dot { display: none; }
.c-meta .dot { margin: 0 6px; opacity: 0.5; }
</style>
