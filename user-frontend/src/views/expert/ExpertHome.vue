<template>
  <div class="container">
    <div class="page-hero">
      <h1>专家交流</h1>
      <p class="sub">向非遗传承人与文化专家请教，让疑问有答案</p>
    </div>

    <!-- 入口卡片 -->
    <div class="grid grid-2 entry-row">
      <router-link to="/expert/ai" class="card card-hover entry">
        <div class="entry-ic">🤖</div>
        <div class="entry-body">
          <div class="entry-title">AI 问答</div>
          <p class="muted">关于传统文化、非遗与文物，随时向智能助手提问</p>
        </div>
        <el-icon class="entry-go"><ArrowRightBold /></el-icon>
      </router-link>
      <router-link to="/expert/apply" class="card card-hover entry">
        <div class="entry-ic">🏅</div>
        <div class="entry-body">
          <div class="entry-title">专家入驻</div>
          <p class="muted">成为文化传承的共建者，认证身份参与内容共建</p>
        </div>
        <el-icon class="entry-go"><ArrowRightBold /></el-icon>
      </router-link>
    </div>

    <!-- 社区统计 + 我要提问 -->
    <div class="panel stat-panel">
      <div class="stat-row">
        <div class="stat">
          <div class="n">{{ stats.question }}</div>
          <div class="l">问题数</div>
        </div>
        <div class="stat">
          <div class="n">{{ stats.answer }}</div>
          <div class="l">回答数</div>
        </div>
        <div class="stat">
          <div class="n">{{ stats.expert }}</div>
          <div class="l">专家数</div>
        </div>
        <div class="stat">
          <div class="n">{{ stats.category }}</div>
          <div class="l">领域数</div>
        </div>
      </div>
      <button class="btn btn-primary ask-btn" @click="openAsk">我要提问</button>
    </div>

    <!-- 搜索 + 状态筛选 -->
    <div class="toolbar">
      <el-input
        v-model="keyword"
        class="grow"
        placeholder="搜索问题标题或关键词"
        :prefix-icon="Search"
        clearable
        @keyup.enter="reload"
        @clear="reload"
      />
      <div class="chip-row">
        <span
          v-for="opt in statusOptions"
          :key="String(opt.value)"
          class="chip"
          :class="{ active: statusFilter === opt.value }"
          @click="setStatus(opt.value)"
        >
          {{ opt.label }}
        </span>
      </div>
    </div>

    <LoadingBlock v-if="loading" />
    <template v-else>
      <EmptyState
        v-if="!list.length"
        icon="❓"
        title="暂无提问"
        desc="还没有相关问题，点击「我要提问」成为第一个发问的人"
      />
      <div v-else class="q-list">
        <router-link
          v-for="q in list"
          :key="q.id"
          :to="`/expert/question/${q.id}`"
          class="q-item card card-hover"
        >
          <div class="q-title">
            <span class="q-mark">问</span>
            <span class="clamp-2">{{ q.title || '未命名问题' }}</span>
          </div>
          <p class="q-content clamp-2 muted">{{ q.content }}</p>
          <div class="q-meta">
            <span>{{ userName(q.userId) }}</span>
            <span class="muted">{{ fromNow(q.createdAt) }}</span>
            <span class="muted"><el-icon><View /></el-icon>{{ q.viewCount || 0 }}</span>
            <el-tag :type="q.status === 1 ? 'success' : 'warning'" effect="plain" size="small">
              {{ q.status === 1 ? '已解决' : '待回答' }}
            </el-tag>
            <span class="q-ans">查看回答 <el-icon><ArrowRight /></el-icon></span>
          </div>
        </router-link>
      </div>

      <div v-if="total > pageSize" class="pager">
        <el-pagination
          background
          layout="prev, pager, next"
          :total="total"
          :current-page="current"
          :page-size="pageSize"
          @current-change="onPageChange"
        />
      </div>
    </template>

    <!-- 提问弹窗 -->
    <el-dialog v-model="dialogVisible" title="我要提问" width="560px">
      <el-form ref="formRef" :model="form" :rules="rules" label-width="90px">
        <el-form-item label="文化领域" prop="categoryId">
          <el-select v-model="form.categoryId" placeholder="请选择文化领域" style="width: 100%">
            <el-option v-for="c in categories" :key="c.id" :label="c.name" :value="c.id" />
          </el-select>
        </el-form-item>
        <el-form-item label="标题" prop="title">
          <el-input v-model="form.title" maxlength="80" show-word-limit placeholder="用一句话概括你的问题" />
        </el-form-item>
        <el-form-item label="问题内容" prop="content">
          <el-input
            v-model="form.content"
            type="textarea"
            :rows="5"
            maxlength="1000"
            show-word-limit
            placeholder="请尽量详细地描述你的疑问"
          />
        </el-form-item>
      </el-form>
      <template #footer>
        <button class="btn btn-ghost" @click="dialogVisible = false">取消</button>
        <button class="btn btn-primary" :disabled="submitting" @click="submitAsk">发布提问</button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { Search, View, ArrowRight, ArrowRightBold } from '@element-plus/icons-vue'
import LoadingBlock from '@/components/LoadingBlock.vue'
import EmptyState from '@/components/EmptyState.vue'
import { API, pageSafe, allSafe, createOne } from '@/api'
import { useUserStore } from '@/store/user'
import { fromNow } from '@/utils/format'

const router = useRouter()
const userStore = useUserStore()

const keyword = ref('')
const statusFilter = ref(undefined)
const statusOptions = [
  { label: '全部', value: undefined },
  { label: '待回答', value: 0 },
  { label: '已解决', value: 1 }
]

const list = ref([])
const total = ref(0)
const current = ref(1)
const pageSize = 10
const loading = ref(true)

const stats = reactive({ question: '—', answer: '—', expert: '—', category: '—' })

const categories = ref([])

const dialogVisible = ref(false)
const submitting = ref(false)
const formRef = ref()
const form = reactive({ categoryId: null, title: '', content: '' })
const rules = {
  categoryId: [{ required: true, message: '请选择文化领域', trigger: 'change' }],
  title: [{ required: true, message: '请输入问题标题', trigger: 'blur' }],
  content: [{ required: true, message: '请输入问题内容', trigger: 'blur' }]
}

const NICKNAMES = ['文心雕龙', '拾遗君', '非遗小筑', '观物志', '匠作手记', '青瓷旧梦', '南山隐士', '纸上春秋']
function userName(userId) {
  if (userId === null || userId === undefined) return '文化爱好者'
  return NICKNAMES[Number(userId) % NICKNAMES.length] || '文化爱好者'
}

async function loadStats() {
  const [q, a, e, cats] = await Promise.all([
    pageSafe(API.question, { current: 1, size: 1 }),
    pageSafe(API.answer, { current: 1, size: 1 }),
    pageSafe(API.expertProfile, { current: 1, size: 1 }),
    allSafe(API.cultureCategory)
  ])
  stats.question = q.total
  stats.answer = a.total
  stats.expert = e.total
  stats.category = cats.length
}

async function loadCategories() {
  const cats = await allSafe(API.cultureCategory)
  categories.value = cats.filter((c) => c && c.name)
}

async function loadList() {
  loading.value = true
  try {
    const { records, total: t } = await pageSafe(API.question, {
      current: current.value,
      size: pageSize,
      keyword: keyword.value || undefined,
      status: statusFilter.value
    })
    list.value = records
    total.value = t
  } finally {
    loading.value = false
  }
}

function reload() {
  current.value = 1
  loadList()
}

function setStatus(value) {
  statusFilter.value = value
  reload()
}

function onPageChange(page) {
  current.value = page
  loadList()
  window.scrollTo({ top: 0, behavior: 'smooth' })
}

function openAsk() {
  if (!userStore.isLogin) {
    ElMessage.warning('请先登录后再提问')
    router.push('/login')
    return
  }
  dialogVisible.value = true
}

async function submitAsk() {
  if (!userStore.isLogin) {
    ElMessage.warning('请先登录后再提问')
    router.push('/login')
    return
  }
  try {
    await formRef.value.validate()
  } catch (e) {
    return
  }
  submitting.value = true
  try {
    await createOne(API.question, {
      userId: userStore.userId,
      title: form.title,
      content: form.content,
      categoryId: form.categoryId,
      status: 0,
      viewCount: 0
    })
    ElMessage.success('提问已发布')
    dialogVisible.value = false
    form.categoryId = null
    form.title = ''
    form.content = ''
    reload()
  } catch (e) {
    // 失败提示交由 http 拦截器处理
  } finally {
    submitting.value = false
  }
}

onMounted(() => {
  loadStats()
  loadCategories()
  loadList()
})
</script>

<style scoped>
.entry-row { margin-bottom: 26px; }
.entry {
  display: flex;
  align-items: center;
  gap: 16px;
  padding: 22px 24px;
}
.entry-ic { font-size: 34px; }
.entry-body { flex: 1; min-width: 0; }
.entry-title { font-family: var(--font-serif); font-size: 18px; font-weight: 700; }
.entry-body p { margin-top: 6px; font-size: 13px; line-height: 1.6; }
.entry-go { color: var(--ink-mute); }

.stat-panel {
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 24px;
  flex-wrap: wrap;
}
.stat-panel .stat-row { flex: 1; }
.ask-btn { padding: 0 30px; height: 44px; font-size: 15px; }

.q-list { display: grid; gap: 14px; }
.q-item { display: block; padding: 18px 22px; }
.q-title {
  font-family: var(--font-serif);
  font-size: 17px;
  font-weight: 700;
  line-height: 1.55;
  display: flex;
  gap: 10px;
}
.q-mark {
  flex-shrink: 0;
  width: 24px;
  height: 24px;
  border-radius: 6px;
  display: grid;
  place-items: center;
  font-size: 13px;
  color: #fff;
  background: var(--cinnabar);
  margin-top: 2px;
}
.q-content { margin-top: 10px; font-size: 14px; line-height: 1.7; }
.q-meta {
  margin-top: 12px;
  display: flex;
  align-items: center;
  gap: 18px;
  flex-wrap: wrap;
  font-size: 12.5px;
  color: var(--ink-soft);
}
.q-meta span { display: inline-flex; align-items: center; gap: 4px; }
.q-ans {
  margin-left: auto;
  color: var(--cinnabar);
  display: inline-flex;
  align-items: center;
  gap: 4px;
}
.pager { margin-top: 26px; display: flex; justify-content: center; }
@media (max-width: 720px) {
  .q-ans { margin-left: 0; }
}
</style>
