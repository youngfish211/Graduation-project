<template>
  <div class="section-title">
    <div class="t">
      {{ title }}
      <span v-if="desc" class="desc">{{ desc }}</span>
    </div>
    <router-link v-if="more" class="more" :to="more">
      {{ moreText }}
      <el-icon><ArrowRight /></el-icon>
    </router-link>
    <slot name="extra" />
  </div>
</template>

<script setup>
defineProps({
  title: { type: String, required: true },
  desc: { type: String, default: '' },
  more: { type: [String, Object], default: '' },
  moreText: { type: String, default: '查看全部' }
})
</script>
