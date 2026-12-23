<template>
  <div class="container">
    <div class="page-hero">
      <h1>全站搜索</h1>
      <p class="sub">在文化目录、非遗、文物与文创之间，找到你要的那一份文化</p>
    </div>

    <div class="toolbar">
      <el-input
        v-model="kw"
        size="large"
        class="grow"
        placeholder="输入关键词，如「剪纸」「青花瓷」「烟台」"
        :prefix-icon="Search"
        clearable
        @keyup.enter="runSearch"
      />
      <button class="btn btn-primary" @click="runSearch">搜 索</button>
    </div>

    <el-tabs v-model="active" @tab-change="runSearch">
      <el-tab-pane v-for="t in tabs" :key="t.key" :label="t.label" :name="t.key" />
    </el-tabs>

    <LoadingBlock v-if="loading" />
    <template v-else>
      <EmptyState
        v-if="!results.length"
        icon="🔍"
        :title="kw ? '未找到相关内容' : '请输入关键词开始搜索'"
        :desc="kw ? '换个关键词试试，或浏览其他栏目' : '支持标题、简介、名称与标签匹配'"
      />
      <div v-else class="grid grid-4">
        <ContentCard
          v-for="item in results"
          :key="item.__key"
          :to="item.__to"
          :title="item.__title"
          :seed="item.__title"
          :summary="item.__summary"
          :meta="item.__meta"
        >
          <template #badge>
            <span class="pill" :class="item.__cls">{{ item.__badge }}</span>
          </template>
          <template v-if="item.__price" #foot>
            <span class="price"><span class="unit">¥</span>{{ item.__price }}</span>
          </template>
        </ContentCard>
      </div>
    </template>
  </div>
</template>

<script setup>
import { ref, watch, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { Search } from '@element-plus/icons-vue'
import ContentCard from '@/components/ContentCard.vue'
import EmptyState from '@/components/EmptyState.vue'
import LoadingBlock from '@/components/LoadingBlock.vue'
import { API, pageSafe, allSafe } from '@/api'
import { formatPrice } from '@/utils/format'

const route = useRoute()
const router = useRouter()

const kw = ref(String(route.query.q || ''))
const active = ref('culture')
const loading = ref(false)
const results = ref([])

const tabs = [
  { key: 'culture', label: '文化目录', api: API.cultureResource, name: 'title', sum: 'summary', to: (r) => `/culture/${r.id}`, badge: '文化', cls: 'pill-red' },
  { key: 'intangible', label: '非遗项目', api: API.intangibleProject, name: 'name', sum: 'history', to: (r) => `/intangible/${r.id}`, badge: '非遗', cls: 'pill-gold' },
  { key: 'artifact', label: '文物展品', api: API.artifact, name: 'name', sum: 'description', to: (r) => `/museum/artifact/${r.id}`, badge: '文物', cls: 'pill-jade' },
  { key: 'product', label: '文创商品', api: API.product, name: 'name', sum: 'subtitle', to: (r) => `/mall/product/${r.id}`, badge: '文创', cls: '' }
]

let skuMap = {}

async function loadSkus() {
  const skus = await allSafe(API.productSku)
  const map = {}
  skus.forEach((s) => {
    const price = Number(s.salePrice)
    if (!map[s.productId] || (price && price < map[s.productId])) map[s.productId] = price
  })
  skuMap = map
}

async function runSearch() {
  if (route.query.q !== kw.value) {
    router.replace({ path: '/search', query: kw.value ? { q: kw.value } : {} })
  }
  const tab = tabs.find((t) => t.key === active.value)
  if (!tab) return
  loading.value = true
  results.value = []
  try {
    const { records } = await pageSafe(tab.api, { current: 1, size: 24, keyword: kw.value || undefined })
    results.value = records.map((r) => ({
      ...r,
      __key: `${tab.key}-${r.id}`,
      __to: tab.to(r),
      __title: r[tab.name] || '未命名',
      __summary: r[tab.sum] || '',
      __badge: tab.badge,
      __cls: tab.cls,
      __meta: [],
      __price: tab.key === 'product' ? formatPrice(skuMap[r.id] ?? '—') : ''
    }))
  } finally {
    loading.value = false
  }
}

watch(() => route.query.q, (v) => {
  kw.value = String(v || '')
  runSearch()
})

onMounted(async () => {
  await loadSkus()
  runSearch()
})
</script>

<style scoped>
.toolbar { margin-bottom: 8px; }
</style>
