<template>
  <div class="container">
    <div class="page-hero">
      <h1>文创商城</h1>
      <p class="sub">把文化带回家——非遗好物、文博衍生与匠人作品</p>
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

    <div class="toolbar">
      <el-input
        v-model="keyword"
        size="large"
        class="grow"
        placeholder="搜索文创好物，如「剪纸」「团扇」"
        :prefix-icon="Search"
        clearable
        @keyup.enter="reload"
      />
      <button class="btn btn-primary" @click="reload">搜 索</button>
      <div class="chip-row">
        <span
          v-for="s in sorts"
          :key="s.value"
          class="chip"
          :class="{ active: sort === s.value }"
          @click="setSort(s.value)"
        >{{ s.label }}</span>
      </div>
    </div>

    <SectionTitle title="营销专区" desc="主题好物 · 一键直达" />
    <div class="chip-row cats">
      <span v-for="t in themes" :key="t.key" class="chip" @click="applyTheme(t)">{{ t.icon }} {{ t.key }}</span>
    </div>

    <SectionTitle title="全部商品" :desc="total ? `共 ${total} 件` : ''" />

    <LoadingBlock v-if="loading" />

    <template v-else>
      <EmptyState v-if="!products.length" icon="🛍️" title="暂无商品" desc="文创好物正在上新中" />
      <template v-else>
        <div class="grid grid-4">
          <ContentCard
            v-for="p in products"
            :key="p.id"
            :to="'/mall/product/' + p.id"
            :title="p.name"
            :seed="p.name"
            :summary="p.subtitle || p.culturalStory"
            :badge="badgeOf(p)"
          >
            <template #foot>
              <span class="price"><span class="unit">¥</span>{{ formatPrice(priceOf(p)) }}</span>
              <button class="btn btn-gold btn-sm" @click.stop.prevent="addToCart(p)">加入购物车</button>
            </template>
          </ContentCard>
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
    </template>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { Search } from '@element-plus/icons-vue'
import ContentCard from '@/components/ContentCard.vue'
import EmptyState from '@/components/EmptyState.vue'
import LoadingBlock from '@/components/LoadingBlock.vue'
import SectionTitle from '@/components/SectionTitle.vue'
import { API, pageSafe, allSafe, bySafe } from '@/api'
import { formatPrice } from '@/utils/format'
import { useUserStore } from '@/store/user'
import { useCartStore } from '@/store/cart'

const router = useRouter()
const userStore = useUserStore()
const cartStore = useCartStore()

const categories = ref([])
const products = ref([])
const loading = ref(true)
const keyword = ref('')
const categoryId = ref('')
const sort = ref('default')
const current = ref(1)
const size = 12
const total = ref(0)

const skuMap = ref(new Map())
const skuIdMap = ref(new Map())
const catMap = ref(new Map())

const sorts = [
  { value: 'default', label: '综合' },
  { value: 'price-asc', label: '价格升序' },
  { value: 'price-desc', label: '价格降序' },
  { value: 'new', label: '上新' }
]

const themes = [
  { key: '春节', icon: '🧧', kw: '春节' },
  { key: '中秋', icon: '🌕', kw: '中秋' },
  { key: '端午', icon: '🐉', kw: '端午' },
  { key: '非遗主题', icon: '🏮', kw: '非遗' },
  { key: '地方文化专题', icon: '⛰️', kw: '地方' }
]

function badgeOf(p) {
  const name = catMap.value.get(p.categoryId)
  return name ? { text: name, type: 'info' } : null
}

function priceOf(p) {
  const v = skuMap.value.get(p.id)
  return v === undefined ? '—' : v
}

function priceVal(p, def) {
  const v = skuMap.value.get(p.id)
  return v === undefined ? def : v
}

async function loadSkus() {
  const skus = await allSafe(API.productSku)
  const pm = new Map()
  const idm = new Map()
  skus.forEach((s) => {
    const price = Number(s.salePrice)
    const cur = pm.get(s.productId)
    if (cur === undefined || (price && price < cur)) pm.set(s.productId, price)
    if (!idm.has(s.productId)) idm.set(s.productId, s.id)
  })
  skuMap.value = pm
  skuIdMap.value = idm
}

async function loadCategories() {
  const list = await allSafe(API.productCategory)
  categories.value = Array.isArray(list) ? list : []
  const m = new Map()
  categories.value.forEach((c) => m.set(c.id, c.name))
  catMap.value = m
}

function sortRecords(records) {
  const list = [...records]
  if (sort.value === 'price-asc') list.sort((a, b) => priceVal(a, Infinity) - priceVal(b, Infinity))
  else if (sort.value === 'price-desc') list.sort((a, b) => priceVal(b, -Infinity) - priceVal(a, -Infinity))
  else if (sort.value === 'new') list.sort((a, b) => new Date(b.publishedAt || 0) - new Date(a.publishedAt || 0))
  return list
}

async function loadProducts() {
  loading.value = true
  try {
    const { records, total: t } = await pageSafe(API.product, {
      current: current.value,
      size,
      keyword: keyword.value || undefined,
      status: 1,
      categoryId: categoryId.value || undefined
    })
    products.value = sortRecords(records)
    total.value = t
  } finally {
    loading.value = false
  }
}

function reload() {
  current.value = 1
  loadProducts()
}

function selectCategory(id) {
  categoryId.value = id
  reload()
}

function setSort(v) {
  sort.value = v
  products.value = sortRecords(products.value)
}

function onPageChange(page) {
  current.value = page
  loadProducts()
}

function applyTheme(t) {
  keyword.value = t.kw
  reload()
}

async function addToCart(p) {
  if (!userStore.isLogin) {
    ElMessage.warning('请先登录')
    router.push('/login')
    return
  }
  try {
    let skuId = skuIdMap.value.get(p.id)
    if (!skuId) {
      const list = await bySafe(API.productSku, 'list-by-product-id', { productId: p.id })
      skuId = list[0] && list[0].id
    }
    if (!skuId) {
      ElMessage.warning('该商品暂无可售规格')
      return
    }
    await cartStore.add(skuId, 1)
    ElMessage.success('已加入购物车')
  } catch (e) {
    // 失败提示由 http 拦截器处理
  }
}

onMounted(async () => {
  await loadSkus()
  await loadCategories()
  await loadProducts()
})
</script>

<style scoped>
.cats { margin-bottom: 26px; }
.toolbar .chip-row { margin-left: auto; }
.btn-sm { padding: 6px 14px; font-size: 13px; }
.pager {
  display: flex;
  justify-content: center;
  margin-top: 30px;
}
</style>
