<template>
  <div class="container">
    <div class="page-hero">
      <h1>文化目录</h1>
      <p class="sub">系统梳理地方文脉与传统文化知识</p>
    </div>

    <div class="toolbar">
      <el-input
        v-model="keyword"
        size="large"
        class="grow"
        placeholder="搜索文化资源标题、摘要"
        :prefix-icon="Search"
        clearable
        @keyup.enter="onSearch"
      />
      <button class="btn btn-primary" @click="onSearch">搜 索</button>
    </div>

    <div class="chip-row cats">
      <span class="chip" :class="{ active: categoryId === '' }" @click="selectCategory('')">全部</span>
      <span
        v-for="c in categories"
        :key="c.id"
        class="chip"
        :class="{ active: String(categoryId) === String(c.id) }"
        @click="selectCategory(c.id)"
      >{{ c.name }}</span>
    </div>

    <LoadingBlock v-if="loading" />

    <template v-else>
      <EmptyState
        v-if="!records.length"
        icon="📜"
        title="暂无文化资源"
        desc="换个分类或关键词试试"
      />
      <div v-else class="grid grid-4">
        <ContentCard
          v-for="r in records"
          :key="r.id"
          :to="'/culture/' + r.id"
          :title="r.title"
          :seed="r.title"
          :summary="r.summary"
          :badge="{ text: '文化', type: 'info' }"
          :meta="[r.sourceName || '平台收录']"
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
const categories = ref([])
const records = ref([])
const total = ref(0)
const current = ref(1)
const size = 12
const loading = ref(true)

async function load() {
  loading.value = true
  try {
    const { records: list, total: t } = await pageSafe(API.cultureResource, {
      current: current.value,
      size,
      keyword: keyword.value || undefined,
      categoryId: categoryId.value || undefined,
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
