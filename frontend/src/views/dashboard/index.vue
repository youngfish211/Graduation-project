<template>
  <div class="dashboard">
    <el-card shadow="never" class="welcome-card">
      <div class="welcome">
        <div>
          <h2 class="welcome-title">你好，{{ userStore.displayName }} 👋</h2>
          <p class="welcome-desc">
            欢迎使用传统文化传承平台管理后台，当前已接入
            <strong>{{ adminModules.length }}</strong> 个运营管理模块、
            <strong>{{ resourceCount }}</strong> 张数据表。
          </p>
        </div>
      </div>
    </el-card>

    <!-- 核心指标 -->
    <el-row :gutter="16" class="stat-row">
      <el-col :span="6" v-for="m in metrics" :key="m.key">
        <el-card
          shadow="never"
          class="stat-card"
          @click="goResource(m.key)"
        >
          <div class="stat-icon" :style="{ backgroundColor: m.color }">
            <el-icon :size="22"><component :is="m.icon" /></el-icon>
          </div>
          <div class="stat-body">
            <div class="stat-value">{{ m.loading ? '—' : m.value }}</div>
            <div class="stat-label">{{ m.label }}</div>
          </div>
        </el-card>
      </el-col>
    </el-row>

    <!-- 待办事项 -->
    <el-card shadow="never" class="todo-card">
      <template #header>
        <span class="card-title">待办事项</span>
      </template>
      <el-row :gutter="16">
        <el-col :span="6" v-for="t in todos" :key="t.key + t.label">
          <div class="todo-item" @click="goResource(t.key)">
            <span class="todo-dot" :style="{ backgroundColor: t.color }" />
            <div class="todo-main">
              <div class="todo-value">{{ t.loading ? '—' : t.value }}</div>
              <div class="todo-label">{{ t.label }}</div>
            </div>
            <el-icon class="todo-arrow"><ArrowRight /></el-icon>
          </div>
        </el-col>
      </el-row>
    </el-card>

    <!-- 模块总览 -->
    <el-card shadow="never" class="module-card">
      <template #header>
        <span class="card-title">运营管理模块总览</span>
      </template>
      <el-row :gutter="16">
        <el-col :span="6" v-for="m in adminModules" :key="m.key" class="module-col">
          <div class="module-item" @click="goModule(m)">
            <el-icon :size="26" class="module-icon"><component :is="m.icon" /></el-icon>
            <div class="module-name">{{ m.title }}</div>
            <div class="module-count">{{ m.resources.length }} 张表</div>
            <div class="module-desc">{{ m.desc }}</div>
          </div>
        </el-col>
      </el-row>
    </el-card>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { adminModules, findResource } from '@/config/adminModules'
import { useUserStore } from '@/store/user'
import { fetchPage } from '@/api/crud'

const router = useRouter()
const userStore = useUserStore()

const resourceCount = computed(() =>
  adminModules.reduce((sum, m) => sum + m.resources.length, 0)
)

// 核心指标（数据总量）
const metricDefs = [
  { key: 'sys_user', label: '平台用户', icon: 'UserFilled', color: '#409eff' },
  { key: 'culture_resource', label: '文化资源', icon: 'Collection', color: '#67c23a' },
  { key: 'product', label: '文创商品', icon: 'ShoppingCart', color: '#e6a23c' },
  { key: 'shopping_order', label: '平台订单', icon: 'List', color: '#f56c6c' }
]

// 待办事项（按状态统计）
const todoDefs = [
  { key: 'expert_application', label: '专家入驻待审核', params: { status: 1 }, color: '#e6a23c' },
  { key: 'culture_resource', label: '文化内容待审核', params: { status: 1 }, color: '#409eff' },
  { key: 'content_report', label: '举报待处理', params: { status: 0 }, color: '#f56c6c' },
  { key: 'recognition_task', label: '识别任务待处理', params: { status: 0 }, color: '#909399' }
]

const metrics = ref(metricDefs.map((d) => ({ ...d, value: 0, loading: true })))
const todos = ref(todoDefs.map((d) => ({ ...d, value: 0, loading: true })))

const countOf = async (key, params = {}) => {
  const res = findResource(key)
  if (!res) return 0
  const data = await fetchPage(res.api, { current: 1, size: 1, ...params })
  return Number(data?.total || 0)
}

const goResource = (key) => router.push(`/resource/${key}`)

const goModule = (m) => {
  if (m.resources.length) {
    router.push(`/resource/${m.resources[0].key}`)
  }
}

onMounted(async () => {
  await Promise.all([
    ...metrics.value.map(async (m) => {
      try {
        m.value = await countOf(m.key)
      } catch (e) {
        m.value = 0
      } finally {
        m.loading = false
      }
    }),
    ...todos.value.map(async (t) => {
      try {
        t.value = await countOf(t.key, t.params)
      } catch (e) {
        t.value = 0
      } finally {
        t.loading = false
      }
    })
  ])
})
</script>

<style scoped>
.welcome-card {
  margin-bottom: 16px;
  background: linear-gradient(135deg, #ecf5ff 0%, #ffffff 100%);
}

.welcome-title {
  margin: 0 0 8px;
  font-size: 20px;
  color: #1f2d3d;
}

.welcome-desc {
  margin: 0;
  color: #606266;
}

.stat-row {
  margin-bottom: 16px;
}

.stat-card {
  cursor: pointer;
  transition: all 0.2s;
}

.stat-card:hover {
  box-shadow: 0 4px 14px rgba(64, 158, 255, 0.15);
  transform: translateY(-2px);
}

.stat-card :deep(.el-card__body) {
  display: flex;
  align-items: center;
  gap: 14px;
}

.stat-icon {
  width: 48px;
  height: 48px;
  border-radius: 10px;
  display: flex;
  align-items: center;
  justify-content: center;
  color: #fff;
  flex-shrink: 0;
}

.stat-value {
  font-size: 22px;
  font-weight: 600;
  color: #1f2d3d;
}

.stat-label {
  font-size: 13px;
  color: #909399;
}

.todo-card {
  margin-bottom: 16px;
}

.todo-item {
  display: flex;
  align-items: center;
  gap: 12px;
  padding: 14px 16px;
  border: 1px solid #ebeef5;
  border-radius: 10px;
  cursor: pointer;
  transition: all 0.2s;
}

.todo-item:hover {
  border-color: #409eff;
  box-shadow: 0 4px 14px rgba(64, 158, 255, 0.12);
}

.todo-dot {
  width: 10px;
  height: 10px;
  border-radius: 50%;
  flex-shrink: 0;
}

.todo-main {
  flex: 1;
}

.todo-value {
  font-size: 20px;
  font-weight: 600;
  color: #1f2d3d;
  line-height: 1.2;
}

.todo-label {
  font-size: 12px;
  color: #909399;
}

.todo-arrow {
  color: #c0c4cc;
}

.card-title {
  font-weight: 600;
}

.module-col {
  margin-bottom: 16px;
}

.module-item {
  border: 1px solid #ebeef5;
  border-radius: 10px;
  padding: 18px;
  text-align: center;
  cursor: pointer;
  transition: all 0.2s;
  height: 100%;
}

.module-item:hover {
  border-color: #409eff;
  box-shadow: 0 4px 14px rgba(64, 158, 255, 0.15);
  transform: translateY(-2px);
}

.module-icon {
  color: #409eff;
}

.module-name {
  margin-top: 8px;
  font-weight: 500;
}

.module-count {
  margin-top: 4px;
  font-size: 12px;
  color: #909399;
}

.module-desc {
  margin-top: 6px;
  font-size: 12px;
  color: #b1b3b8;
  line-height: 1.5;
}
</style>
