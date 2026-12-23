<template>
  <div class="user-layout">
    <AppHeader />
    <main class="main">
      <router-view v-slot="{ Component }">
        <transition name="page-fade" mode="out-in">
          <component :is="Component" />
        </transition>
      </router-view>
    </main>
    <AppFooter />
    <el-backtop :right="40" :bottom="60" />
  </div>
</template>

<script setup>
import { watch } from 'vue'
import { useRoute } from 'vue-router'
import AppHeader from '@/layout/AppHeader.vue'
import AppFooter from '@/layout/AppFooter.vue'

const route = useRoute()
// 路由切换回到顶部
watch(
  () => route.fullPath,
  () => window.scrollTo({ top: 0, behavior: 'auto' })
)
</script>

<style scoped>
.user-layout {
  min-height: 100vh;
  display: flex;
  flex-direction: column;
}
.main {
  flex: 1;
  min-height: calc(100vh - var(--header-h));
}
</style>
