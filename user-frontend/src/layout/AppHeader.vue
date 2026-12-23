<template>
  <header class="app-header" :class="{ scrolled }">
    <div class="container bar">
      <router-link to="/" class="brand">
        <span class="seal">文</span>
        <span class="brand-text">
          <b>传统文化传承平台</b>
          <i>守 护 城 市 文 脉</i>
        </span>
      </router-link>

      <nav class="nav">
        <router-link
          v-for="item in navs"
          :key="item.to"
          :to="item.to"
          class="nav-link"
          :class="{ active: isActive(item) }"
        >{{ item.text }}</router-link>
      </nav>

      <div class="actions">
        <el-input
          v-model="keyword"
          class="search"
          placeholder="搜索文化 / 非遗 / 展品 / 文创"
          :prefix-icon="Search"
          clearable
          @keyup.enter="doSearch"
        />

        <el-tooltip content="购物车" placement="bottom">
          <router-link to="/cart" class="icon-btn">
            <el-badge :value="cartStore.count" :hidden="!cartStore.count" :max="99">
              <el-icon :size="20"><ShoppingCart /></el-icon>
            </el-badge>
          </router-link>
        </el-tooltip>

        <template v-if="userStore.isLogin">
          <el-dropdown trigger="click" @command="onCommand">
            <span class="user-chip">
              <CoverImage
                :src="userStore.userInfo?.avatar"
                :seed="userStore.displayName"
                :label="userStore.displayName"
                round
                class="user-avatar"
              />
              <span class="uname ellipsis">{{ userStore.displayName }}</span>
              <el-icon><ArrowDown /></el-icon>
            </span>
            <template #dropdown>
              <el-dropdown-menu>
                <el-dropdown-item command="center" :icon="User">个人中心</el-dropdown-item>
                <el-dropdown-item command="favorites" :icon="Star">我的收藏</el-dropdown-item>
                <el-dropdown-item command="orders" :icon="List">我的订单</el-dropdown-item>
                <el-dropdown-item command="messages" :icon="Bell">消息中心</el-dropdown-item>
                <el-dropdown-item command="interests" :icon="MagicStick">兴趣偏好</el-dropdown-item>
                <el-dropdown-item command="logout" divided :icon="SwitchButton">退出登录</el-dropdown-item>
              </el-dropdown-menu>
            </template>
          </el-dropdown>
        </template>
        <template v-else>
          <router-link to="/login" class="btn btn-ghost login-btn">登录</router-link>
          <router-link to="/register" class="btn btn-primary">注册</router-link>
        </template>
      </div>
    </div>
  </header>
</template>

<script setup>
import { ref, onMounted, onUnmounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { ElMessage, ElMessageBox } from 'element-plus'
import {
  Search, ShoppingCart, ArrowDown, User, Star, List, Bell, MagicStick, SwitchButton
} from '@element-plus/icons-vue'
import CoverImage from '@/components/CoverImage.vue'
import { useUserStore } from '@/store/user'
import { useCartStore } from '@/store/cart'

const route = useRoute()
const router = useRouter()
const userStore = useUserStore()
const cartStore = useCartStore()

const keyword = ref('')
const scrolled = ref(false)

const navs = [
  { text: '首页', to: '/', exact: true },
  { text: '文化目录', to: '/culture' },
  { text: '非遗展示', to: '/intangible' },
  { text: '文化地图', to: '/map' },
  { text: '数字展馆', to: '/museum' },
  { text: '文物识别', to: '/museum/recognize' },
  { text: '专家交流', to: '/expert' },
  { text: 'AI问答', to: '/expert/ai' },
  { text: '文化社区', to: '/community' },
  { text: '文化活动', to: '/event' },
  { text: '文创商城', to: '/mall' }
]

function isActive(item) {
  if (item.exact) return route.path === item.to
  return route.path === item.to || route.path.startsWith(item.to + '/')
}

function doSearch() {
  const q = keyword.value.trim()
  if (!q) return ElMessage.info('请输入搜索关键词')
  router.push({ path: '/search', query: { q } })
}

function onCommand(cmd) {
  if (cmd === 'logout') {
    ElMessageBox.confirm('确定要退出登录吗？', '提示', { type: 'warning' })
      .then(async () => {
        await userStore.logout()
        cartStore.reset()
        ElMessage.success('已退出登录')
        router.push('/')
      })
      .catch(() => {})
    return
  }
  const map = {
    center: '/user/profile',
    favorites: '/user/favorites',
    orders: '/user/orders',
    messages: '/user/messages',
    interests: '/user/interests'
  }
  if (map[cmd]) router.push(map[cmd])
}

function onScroll() {
  scrolled.value = window.scrollY > 8
}

onMounted(() => {
  window.addEventListener('scroll', onScroll, { passive: true })
  onScroll()
  if (userStore.isLogin) cartStore.load().catch(() => {})
})
onUnmounted(() => window.removeEventListener('scroll', onScroll))
</script>

<style scoped>
.app-header {
  position: sticky;
  top: 0;
  z-index: 100;
  height: var(--header-h);
  background: rgba(246, 240, 228, 0.86);
  backdrop-filter: blur(14px);
  border-bottom: 1px solid transparent;
  transition: border-color 0.25s, box-shadow 0.25s, background 0.25s;
}
.app-header.scrolled {
  border-bottom-color: var(--line);
  box-shadow: 0 6px 24px rgba(80, 55, 20, 0.08);
  background: rgba(246, 240, 228, 0.94);
}
.bar {
  height: var(--header-h);
  display: flex;
  align-items: center;
  gap: 20px;
}
.brand {
  display: flex;
  align-items: center;
  gap: 12px;
  flex-shrink: 0;
}
.seal {
  width: 42px;
  height: 42px;
  border-radius: 10px;
  display: grid;
  place-items: center;
  font-family: var(--font-serif);
  font-size: 24px;
  font-weight: 700;
  color: #fff8ef;
  background: linear-gradient(140deg, var(--cinnabar), #7d2019);
  box-shadow: 0 6px 16px rgba(158, 43, 33, 0.34);
}
.brand-text {
  display: flex;
  flex-direction: column;
  line-height: 1.2;
}
.brand-text b {
  font-family: var(--font-serif);
  font-size: 17px;
  letter-spacing: 0.06em;
  color: var(--ink);
}
.brand-text i {
  font-style: normal;
  font-size: 10px;
  letter-spacing: 0.34em;
  color: var(--gold);
}
.nav {
  display: flex;
  align-items: center;
  gap: 2px;
  flex: 1;
  min-width: 0;
  flex-wrap: nowrap;
  overflow: hidden;
}
.nav-link {
  position: relative;
  padding: 8px 11px;
  font-size: 14px;
  color: var(--ink-soft);
  border-radius: 8px;
  white-space: nowrap;
  transition: color 0.2s, background 0.2s;
}
.nav-link:hover {
  color: var(--cinnabar);
  background: rgba(158, 43, 33, 0.06);
}
.nav-link.active {
  color: var(--cinnabar);
  font-weight: 600;
}
.nav-link.active::after {
  content: '';
  position: absolute;
  left: 50%;
  bottom: 1px;
  transform: translateX(-50%);
  width: 18px;
  height: 2px;
  border-radius: 2px;
  background: var(--cinnabar);
}
.actions {
  display: flex;
  align-items: center;
  gap: 12px;
  flex-shrink: 0;
}
.search {
  width: 210px;
}
.icon-btn {
  display: inline-grid;
  place-items: center;
  width: 38px;
  height: 38px;
  border-radius: 10px;
  color: var(--ink-soft);
  transition: background 0.2s, color 0.2s;
}
.icon-btn:hover {
  background: rgba(158, 43, 33, 0.08);
  color: var(--cinnabar);
}
.login-btn {
  padding: 8px 18px;
}
.user-chip {
  display: inline-flex;
  align-items: center;
  gap: 8px;
  cursor: pointer;
  padding: 4px 10px 4px 4px;
  border-radius: 999px;
  transition: background 0.2s;
  outline: none;
}
.user-chip:hover {
  background: rgba(158, 43, 33, 0.07);
}
.user-avatar {
  width: 30px;
  height: 30px;
  flex-shrink: 0;
}
.uname {
  max-width: 90px;
  font-size: 14px;
  font-weight: 600;
  color: var(--ink);
}
@media (max-width: 1200px) {
  .search { width: 150px; }
  .nav-link { padding: 8px 8px; font-size: 13.5px; }
}
</style>
