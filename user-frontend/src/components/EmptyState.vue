<template>
  <div class="empty">
    <div class="icon">{{ icon }}</div>
    <div class="txt">{{ title }}</div>
    <div v-if="desc" class="sub">{{ desc }}</div>
    <div v-if="$slots.default" class="empty-action"><slot /></div>
  </div>
</template>

<script setup>
defineProps({
  icon: { type: String, default: '🗂️' },
  title: { type: String, default: '暂无数据' },
  desc: { type: String, default: '' }
})
</script>

<style scoped>
.empty-action {
  margin-top: 18px;
}
</style>
