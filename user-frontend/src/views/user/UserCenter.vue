<template>
  <div class="container uc">
    <aside class="side">
      <div class="user-card card">
        <CoverImage
          :src="userStore.userInfo?.avatar"
          :seed="userStore.displayName"
          :label="userStore.displayName"
          round
          class="uc-avatar"
        />
        <div class="uc-name ellipsis">{{ userStore.displayName }}</div>
        <div class="uc-mail ellipsis">{{ userStore.userInfo?.email || '未绑定邮箱' }}</div>
        <div class="uc-roles">
          <span v-for="r in roleList" :key="r" class="pill pill-gold">{{ r }}</span>
          <span v-if="!roleList.length" class="pill">普通用户</span>
        </div>
      </div>

      <nav class="menu card">
        <router-link
          v-for="m in menus"
          :key="m.to"
          :to="m.to"
          class="menu-item"
          :class="{ active: route.path === m.to }"
        >
          <el-icon><component :is="m.icon" /></el-icon>
          <span>{{ m.text }}</span>
          <el-icon class="arrow"><ArrowRight /></el-icon>
        </router-link>
      </nav>

      <button class="logout card" @click="onLogout">
        <el-icon><SwitchButton /></el-icon> 退出登录
      </button>
    </aside>

    <section class="content">
      <router-view />
    </section>
  </div>
</template>

<script setup>
import { computed } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { ElMessage, ElMessageBox } from 'element-plus'
import { ArrowRight, SwitchButton } from '@element-plus/icons-vue'
import CoverImage from '@/components/CoverImage.vue'
import { useUserStore } from '@/store/user'
import { useCartStore } from '@/store/cart'

const route = useRoute()
const router = useRouter()
const userStore = useUserStore()
const cartStore = useCartStore()

const menus = [
  { text: '个人资料', to: '/user/profile', icon: 'User' },
  { text: '我的收藏', to: '/user/favorites', icon: 'Star' },
  { text: '我的订单', to: '/user/orders', icon: 'List' },
  { text: '收货地址', to: '/user/addresses', icon: 'Location' },
  { text: '消息中心', to: '/user/messages', icon: 'Bell' },
  { text: '兴趣偏好', to: '/user/interests', icon: 'MagicStick' }
]

const roleList = computed(() => userStore.roles || [])

function onLogout() {
  ElMessageBox.confirm('确定要退出登录吗？', '提示', { type: 'warning' })
    .then(async () => {
      await userStore.logout()
      cartStore.reset()
      ElMessage.success('已退出登录')
      router.push('/')
    })
    .catch(() => {})
}
</script>

<style scoped>
.uc {
  display: grid;
  grid-template-columns: 268px 1fr;
  gap: 30px;
  padding-top: 34px;
}
.side { display: grid; gap: 18px; align-content: start; }
.user-card {
  padding: 28px 22px;
  text-align: center;
}
.uc-avatar { width: 84px; height: 84px; margin: 0 auto 14px; }
.uc-name { font-family: var(--font-serif); font-size: 19px; font-weight: 700; }
.uc-mail { font-size: 12.5px; color: var(--ink-mute); margin-top: 4px; }
.uc-roles { margin-top: 14px; display: flex; flex-wrap: wrap; gap: 6px; justify-content: center; }
.menu { padding: 10px; }
.menu-item {
  display: flex;
  align-items: center;
  gap: 12px;
  padding: 12px 14px;
  border-radius: var(--radius-sm);
  color: var(--ink-soft);
  font-size: 14.5px;
  transition: all 0.2s;
}
.menu-item .arrow { margin-left: auto; opacity: 0; transition: opacity 0.2s; font-size: 13px; }
.menu-item:hover { background: var(--paper-3); color: var(--cinnabar); }
.menu-item.active {
  background: linear-gradient(135deg, var(--cinnabar), var(--cinnabar-2));
  color: #fff8ef;
}
.menu-item.active .arrow { opacity: 1; }
.logout {
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 8px;
  padding: 13px;
  border: 1px solid var(--line);
  color: var(--ink-mute);
  font-size: 14px;
  cursor: pointer;
  transition: all 0.2s;
}
.logout:hover { color: var(--cinnabar); border-color: var(--cinnabar-soft); }
.content { min-width: 0; }
@media (max-width: 880px) {
  .uc { grid-template-columns: 1fr; }
}
</style>
