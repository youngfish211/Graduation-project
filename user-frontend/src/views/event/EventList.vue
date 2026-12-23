<template>
  <div class="container">
    <div class="page-hero">
      <h1>文化活动</h1>
      <p class="sub">讲座、展览、非遗体验，与同好现场相遇</p>
    </div>

    <!-- 工具栏 -->
    <div class="toolbar">
      <el-input
        v-model="keyword"
        class="grow"
        placeholder="搜索活动名称或简介"
        :prefix-icon="Search"
        clearable
        @keyup.enter="reload"
      />
      <button class="btn btn-primary" @click="reload">搜 索</button>
    </div>

    <!-- 状态 / 类别筛选 -->
    <div class="filters">
      <div class="chip-row">
        <span
          class="chip"
          :class="{ active: statusFilter === '' }"
          @click="setStatus('')"
        >全部</span>
        <span
          v-for="s in STATUS_OPTIONS"
          :key="s"
          class="chip"
          :class="{ active: statusFilter === s }"
          @click="setStatus(s)"
        >{{ dictText('eventStatus', s) }}</span>
      </div>
      <div v-if="categories.length" class="chip-row">
        <span
          class="chip"
          :class="{ active: categoryId === '' }"
          @click="setCategory('')"
        >全部类别</span>
        <span
          v-for="c in categories"
          :key="c.id"
          class="chip"
          :class="{ active: categoryId === c.id }"
          @click="setCategory(c.id)"
        >{{ c.name }}</span>
      </div>
    </div>

    <LoadingBlock v-if="loading" />

    <template v-else>
      <EmptyState
        v-if="!list.length"
        icon="🎫"
        title="暂无活动"
        desc="近期活动正在筹备中"
      />
      <template v-else>
        <div class="grid grid-3">
          <router-link
            v-for="e in list"
            :key="e.id"
            :to="`/event/${e.id}`"
            class="card card-hover ev"
          >
            <div class="ev-date">
              <div class="m">{{ monthOf(e.startAt) }}</div>
              <div class="d">{{ dayOf(e.startAt) }}</div>
            </div>
            <div class="ev-body">
              <div class="ev-top">
                <div class="ev-title clamp-2">{{ e.title }}</div>
                <el-tag :type="dictTagType('eventStatus', e.status)" size="small" effect="light">
                  {{ dictText('eventStatus', e.status) }}
                </el-tag>
              </div>
              <div v-if="e.intro" class="ev-intro clamp-2">{{ e.intro }}</div>
              <div class="ev-meta">
                <span class="meta-line">
                  <el-icon><Location /></el-icon>{{ e.address || '待定' }}
                </span>
                <span class="meta-line">
                  <el-icon><Clock /></el-icon>{{ formatDateTime(e.startAt) }}
                </span>
              </div>
              <div class="ev-foot">
                <span class="pill pill-jade">名额 {{ e.capacity ?? '不限' }}</span>
                <span class="muted reg">截止 {{ formatDate(e.registrationDeadline) }}</span>
              </div>
            </div>
          </router-link>
        </div>

        <div class="pager">
          <el-pagination
            background
            layout="prev, pager, next"
            :current-page="current"
            :page-size="size"
            :total="total"
            @current-change="onPage"
          />
        </div>
      </template>
    </template>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { Search, Location, Clock } from '@element-plus/icons-vue'
import EmptyState from '@/components/EmptyState.vue'
import LoadingBlock from '@/components/LoadingBlock.vue'
import { API, pageSafe, allSafe } from '@/api'
import { formatDateTime, formatDate } from '@/utils/format'
import { dictText, dictTagType } from '@/config/dicts'

const STATUS_OPTIONS = [2, 3, 4]

const loading = ref(false)
const keyword = ref('')
const statusFilter = ref('')
const categoryId = ref('')
const current = ref(1)
const size = 9
const total = ref(0)
const list = ref([])
const categories = ref([])

function monthOf(val) {
  const d = new Date(String(val || '').replace(' ', 'T'))
  if (isNaN(d.getTime())) return '—'
  return `${d.getMonth() + 1}月`
}
function dayOf(val) {
  const d = new Date(String(val || '').replace(' ', 'T'))
  if (isNaN(d.getTime())) return '—'
  return String(d.getDate()).padStart(2, '0')
}

async function loadCategories() {
  categories.value = await allSafe(API.cultureCategory)
}

async function loadList() {
  loading.value = true
  try {
    const { records, total: t } = await pageSafe(API.culturalEvent, {
      current: current.value,
      size,
      keyword: keyword.value || undefined,
      status: statusFilter.value === '' ? undefined : statusFilter.value,
      categoryId: categoryId.value === '' ? undefined : categoryId.value
    })
    list.value = records || []
    total.value = t || 0
  } finally {
    loading.value = false
  }
}

function reload() {
  current.value = 1
  loadList()
}

function onPage(p) {
  current.value = p
  loadList()
}

function setStatus(s) {
  statusFilter.value = s
  reload()
}

function setCategory(id) {
  categoryId.value = id
  reload()
}

onMounted(async () => {
  await loadCategories()
  loadList()
})
</script>

<style scoped>
.filters {
  display: grid;
  gap: 14px;
  margin-bottom: 26px;
}
.pager {
  display: flex;
  justify-content: center;
  margin-top: 30px;
}

/* 活动卡 */
.ev {
  display: flex;
  gap: 16px;
  padding: 18px;
  align-items: stretch;
}
.ev-date {
  flex: none;
  width: 76px;
  border-radius: var(--radius-sm);
  background: linear-gradient(160deg, var(--cinnabar), var(--cinnabar-2));
  color: #fff8ef;
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  padding: 12px 6px;
}
.ev-date .m { font-size: 13px; opacity: 0.9; letter-spacing: 0.08em; }
.ev-date .d {
  font-family: var(--font-serif);
  font-size: 30px;
  font-weight: 700;
  line-height: 1.1;
}
.ev-body { flex: 1; min-width: 0; display: flex; flex-direction: column; gap: 8px; }
.ev-top { display: flex; align-items: flex-start; justify-content: space-between; gap: 10px; }
.ev-title {
  font-family: var(--font-serif);
  font-size: 17px;
  font-weight: 700;
  color: var(--ink);
  line-height: 1.4;
}
.ev-intro { font-size: 13.5px; color: var(--ink-mute); line-height: 1.7; }
.ev-meta { display: grid; gap: 6px; }
.meta-line {
  display: flex;
  align-items: center;
  gap: 6px;
  font-size: 13px;
  color: var(--ink-soft);
}
.ev-foot {
  display: flex;
  align-items: center;
  justify-content: space-between;
  margin-top: auto;
  padding-top: 8px;
  border-top: 1px dashed var(--line);
}
.reg { font-size: 12.5px; }
</style>
