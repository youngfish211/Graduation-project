<template>
  <div class="container">
    <div class="page-hero">
      <h1>非遗展示</h1>
      <p class="sub">按类别浏览非遗项目，见证匠心传承</p>
    </div>

    <div class="toolbar">
      <el-input
        v-model="keyword"
        size="large"
        class="grow"
        placeholder="搜索非遗项目名称、历史沿革"
        :prefix-icon="Search"
        clearable
        @keyup.enter="onSearch"
      />
      <button class="btn btn-primary" @click="onSearch">搜 索</button>
    </div>

    <div class="chip-row cats">
      <span class="chip" :class="{ active: categoryId === '' }" @click="selectCategory('')">全部类别</span>
      <span
        v-for="c in categories"
        :key="c.id"
        class="chip"
        :class="{ active: String(categoryId) === String(c.id) }"
        @click="selectCategory(c.id)"
      >{{ c.name }}</span>
    </div>

    <div class="chip-row cats">
      <span class="chip" :class="{ active: level === '' }" @click="selectLevel('')">全部级别</span>
      <span
        v-for="lv in levels"
        :key="lv"
        class="chip"
        :class="{ active: level === lv }"
        @click="selectLevel(lv)"
      >{{ lv }}</span>
    </div>

    <LoadingBlock v-if="loading" />

    <template v-else>
      <EmptyState
        v-if="!records.length"
        icon="📜"
        title="暂无非遗项目"
        desc="换个类别、级别或关键词试试"
      />
      <div v-else class="grid grid-4">
        <ContentCard
          v-for="p in records"
          :key="p.id"
          :to="'/intangible/' + p.id"
          :title="p.name"
          :seed="p.name"
          :summary="p.history"
          :badge="{ text: '非遗', type: 'warning' }"
          :meta="[p.level || '非遗项目']"
        />
      </div>

      <div v-if="total > size" class="pager">
        <el-pagination
          background
          layout="prev, pager, next, total"
          :total="total"
          :page-size="size"
          :current-page="current"
          @current-change="onPageChange"
        />
      </div>
    </template>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRoute } from 'vue-router'
import { Search } from '@element-plus/icons-vue'
import ContentCard from '@/components/ContentCard.vue'
import EmptyState from '@/components/EmptyState.vue'
import LoadingBlock from '@/components/LoadingBlock.vue'
import { API, allSafe, pageSafe } from '@/api'

const route = useRoute()

const keyword = ref(String(route.query.keyword || ''))
const categoryId = ref(route.query.categoryId ? route.query.categoryId : '')
const level = ref('')
const categories = ref([])
const levels = ['国家级', '省级', '市级', '县级']
const records = ref([])
const total = ref(0)
const current = ref(1)
const size = 12
const loading = ref(true)

async function load() {
  loading.value = true
  try {
    const { records: list, total: t } = await pageSafe(API.intangibleProject, {
      current: current.value,
      size,
      keyword: keyword.value || undefined,
      categoryId: categoryId.value || undefined,
      level: level.value || undefined,
      status: 1
    })
    records.value = list
    total.value = t
  } finally {
    loading.value = false
  }
}

function onSearch() {
  current.value = 1
  load()
}

function selectCategory(id) {
  categoryId.value = id
  current.value = 1
  load()
}

function selectLevel(lv) {
  level.value = lv
  current.value = 1
  load()
}

function onPageChange(page) {
  current.value = page
  load()
}

onMounted(async () => {
  categories.value = await allSafe(API.cultureCategory)
  load()
})
</script>

<style scoped>
.cats { margin-bottom: 26px; }
.pager {
  display: flex;
  justify-content: center;
  margin-top: 30px;
}
</style>
