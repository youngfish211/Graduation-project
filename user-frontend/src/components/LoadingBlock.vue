<template>
  <div class="loading-block">
    <el-icon class="is-loading" :size="26"><Loading /></el-icon>
    <div style="margin-top: 8px">{{ text }}</div>
  </div>
</template>

<script setup>
defineProps({
  text: { type: String, default: '正在加载…' }
})
</script>
