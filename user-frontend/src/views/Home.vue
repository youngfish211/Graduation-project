<template>
  <div class="home">
    <!-- ============ 主视觉 ============ -->
    <section class="hero">
      <div class="container hero-inner">
        <div class="hero-left">
          <span class="eyebrow">数 字 文 化 传 承 平 台</span>
          <h1>让传统文化<br /><em>可看 · 可学 · 可传</em></h1>
          <p class="lead">
            从文化目录到非遗技艺，从数字展馆到文创好物，
            在这里与千年文脉相遇，做传统文化的见证者与传承者。
          </p>
          <div class="hero-search">
            <el-input
              v-model="kw"
              size="large"
              placeholder="搜索文化项目、非遗技艺、文物展品…"
              :prefix-icon="Search"
              @keyup.enter="goSearch"
            />
            <button class="btn btn-primary" @click="goSearch">搜 索</button>
          </div>
          <div class="quick">
            <router-link v-for="q in quicks" :key="q.to" :to="q.to" class="q-item">
              <span class="ic">{{ q.i }}</span>
              <span>{{ q.t }}</span>
            </router-link>
          </div>
        </div>

        <div class="hero-right">
          <div class="stat-card">
            <div class="stat-item" v-for="s in stats" :key="s.label">
              <b>{{ s.value }}</b>
              <span>{{ s.label }}</span>
            </div>
          </div>
          <div class="seal-deco">傳</div>
        </div>
      </div>
      <span class="wave"></span>
    </section>

    <div class="container">
      <!-- ============ 文化目录 ============ -->
      <SectionTitle title="文化目录" desc="系统梳理地方文脉与传统文化知识" more="/culture" />
      <LoadingBlock v-if="loading.culture" />
      <EmptyState v-else-if="!resources.length" icon="📜" title="暂无文化资源" desc="文化目录内容正在整理中，敬请期待" />
      <div v-else class="grid grid-4">
        <ContentCard
          v-for="r in resources"
          :key="r.id"
          :to="`/culture/${r.id}`"
          :title="r.title"
          :cover="fileUrl(r.coverFileId)"
          :seed="r.title"
          :summary="r.summary"
          :meta="[r.sourceName || '平台收录']"
        >
          <template #badge>
            <span class="pill pill-red">文化</span>
          </template>
        </ContentCard>
      </div>

      <!-- ============ 非遗展示 ============ -->
      <SectionTitle title="非遗技艺" desc="一期一会，见证匠心传承" more="/intangible" />
      <LoadingBlock v-if="loading.intangible" />
      <EmptyState v-else-if="!intangible.length" icon="🏮" title="暂无非遗项目" desc="非遗项目资料正在收集整理中" />
      <div v-else class="grid grid-4">
        <ContentCard
          v-for="p in intangible"
          :key="p.id"
          :to="`/intangible/${p.id}`"
          :title="p.name"
          :cover="fileUrl(p.coverFileId)"
          :seed="p.name"
          :summary="p.history"
          :meta="[p.level ? '级别：' + p.level : '非遗项目']"
        >
          <template #badge>
            <span class="pill pill-gold">非遗</span>
          </template>
        </ContentCard>
      </div>
    </div>

    <!-- ============ 数字文化展馆（现代风格） ============ -->
    <section class="museum-band theme-museum">
      <div class="container museum-inner">
        <SectionTitle title="数字文化展馆" desc="沉浸式线上展览，细读文物之美" more="/museum" more-text="进入展馆" />
        <LoadingBlock v-if="loading.exhibition" />
        <EmptyState
          v-else-if="!exhibitions.length"
          icon="🏛️"
          title="暂无线上展览"
          desc="展馆正在布展中，敬请期待"
        />
        <div v-else class="grid grid-3">
          <router-link
            v-for="e in exhibitions"
            :key="e.id"
            :to="`/museum/exhibition/${e.id}`"
            class="glass card-hover ex-item"
          >
            <div class="ex-cover">
              <CoverImage :src="fileUrl(e.coverFileId)" :seed="e.title" :label="e.title" :alt="e.title" />
            </div>
            <div class="ex-body">
              <div class="ex-theme">{{ e.theme || '专题展览' }}</div>
              <div class="ex-title clamp-2">{{ e.title }}</div>
              <div class="ex-intro clamp-2">{{ e.intro }}</div>
              <div class="ex-time">{{ dateRange(e.startAt, e.endAt) }}</div>
            </div>
          </router-link>
        </div>

        <div class="recognize-cta glass">
          <div>
            <h3>拍照识文物</h3>
            <p class="muted">上传文物照片，智能检索可能对应的文物与知识介绍</p>
          </div>
          <router-link to="/museum/recognize" class="m-btn">
            <el-icon><Camera /></el-icon> 立即识别
          </router-link>
        </div>
      </div>
    </section>

    <div class="container">
      <!-- ============ 文化活动 ============ -->
      <SectionTitle title="文化活动" desc="讲座、展览、非遗体验，与同好相遇" more="/event" />
      <LoadingBlock v-if="loading.event" />
      <EmptyState v-else-if="!events.length" icon="🎫" title="暂无活动" desc="近期活动正在筹备中" />
      <div v-else class="event-list">
        <router-link v-for="e in events" :key="e.id" :to="`/event/${e.id}`" class="event-row card card-hover">
          <div class="date-box">
            <b>{{ dayOf(e.startAt) }}</b>
            <span>{{ monthOf(e.startAt) }}</span>
          </div>
          <div class="event-main">
            <div class="event-title ellipsis">{{ e.title }}</div>
            <div class="event-meta">
              <span><el-icon><Location /></el-icon>{{ e.address || '线上/待定' }}</span>
              <span><el-icon><Clock /></el-icon>{{ formatDateTime(e.startAt) }}</span>
            </div>
          </div>
          <div class="event-right">
            <el-tag :type="dictTagType('eventStatus', e.status)" effect="plain" size="small">
              {{ dictText('eventStatus', e.status) }}
            </el-tag>
            <span class="capacity">名额 {{ e.capacity ?? '不限' }}</span>
          </div>
        </router-link>
      </div>

      <!-- ============ 文创精选 ============ -->
      <SectionTitle title="文创精选" desc="把文化带回家" more="/mall" />
      <LoadingBlock v-if="loading.product" />
      <EmptyState v-else-if="!products.length" icon="🛍️" title="暂无商品" desc="文创好物正在上新中" />
      <div v-else class="grid grid-4">
        <ContentCard
          v-for="p in products"
          :key="p.id"
          :to="`/mall/product/${p.id}`"
          :title="p.name"
          :cover="fileUrl(p.coverFileId)"
          :seed="p.name"
          :summary="p.subtitle || p.culturalStory"
        >
          <template #foot>
            <span class="price"><span class="unit">¥</span>{{ formatPrice(skuPriceOf(p.id)) }}</span>
            <el-icon class="go"><ArrowRightBold /></el-icon>
          </template>
        </ContentCard>
      </div>

      <!-- ============ 文化社区 + 专家问答 ============ -->
      <div class="two-col">
        <div>
          <SectionTitle title="文化社区" desc="分享你的文化见闻" more="/community" />
          <LoadingBlock v-if="loading.post" />
          <EmptyState v-else-if="!posts.length" icon="💬" title="暂无动态" desc="快来发布第一条文化动态吧" />
          <div v-else class="feed">
            <router-link
              v-for="p in posts"
              :key="p.id"
              :to="`/community/post/${p.id}`"
              class="feed-item card card-hover"
            >
              <CoverImage
                :src="fileUrl(p.coverFileId)"
                :seed="String(p.id)"
                :label="userName(p.userId)"
                round
                class="feed-avatar"
              />
              <div class="feed-body">
                <div class="feed-top">
                  <b>{{ userName(p.userId) }}</b>
                  <span class="muted">{{ fromNow(p.createdAt) }}</span>
                </div>
                <p class="clamp-2">{{ p.content }}</p>
                <div class="feed-acts">
                  <span><el-icon><Star /></el-icon>{{ p.likeCount ?? 0 }}</span>
                  <span><el-icon><ChatDotRound /></el-icon>{{ p.commentCount ?? 0 }}</span>
                </div>
              </div>
            </router-link>
          </div>
        </div>

        <div>
          <SectionTitle title="专家问答" desc="向专家请教文化难题" more="/expert" />
          <LoadingBlock v-if="loading.question" />
          <EmptyState v-else-if="!questions.length" icon="❓" title="暂无提问" desc="成为第一个提问的人" />
          <div v-else class="qa-list">
            <router-link
              v-for="q in questions"
              :key="q.id"
              :to="`/expert/question/${q.id}`"
              class="qa-item card card-hover"
            >
              <div class="qa-title clamp-2">
                <span class="qa-mark">问</span>{{ q.title }}
              </div>
              <div class="qa-meta">
                <span>{{ userName(q.userId) }}</span>
                <span class="muted">{{ fromNow(q.createdAt) }}</span>
                <span class="muted"><el-icon><View /></el-icon> {{ q.viewCount ?? 0 }}</span>
              </div>
            </router-link>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { Search, Camera, Location, Clock, Star, ChatDotRound, View, ArrowRightBold } from '@element-plus/icons-vue'
import SectionTitle from '@/components/SectionTitle.vue'
import ContentCard from '@/components/ContentCard.vue'
import CoverImage from '@/components/CoverImage.vue'
import EmptyState from '@/components/EmptyState.vue'
import LoadingBlock from '@/components/LoadingBlock.vue'
import { API, pageSafe, allSafe } from '@/api'
import { dictText, dictTagType } from '@/config/dicts'
import { formatDateTime, fromNow, formatPrice } from '@/utils/format'

const router = useRouter()
const kw = ref('')

const quicks = [
  { i: '📜', t: '文化目录', to: '/culture' },
  { i: '🏮', t: '非遗展示', to: '/intangible' },
  { i: '🗺️', t: '文化地图', to: '/map' },
  { i: '🏛️', t: '数字展馆', to: '/museum' },
  { i: '🔍', t: '拍照识文物', to: '/museum/recognize' },
  { i: '🤖', t: 'AI 问答', to: '/expert/ai' }
]

const resources = ref([])
const intangible = ref([])
const exhibitions = ref([])
const events = ref([])
const products = ref([])
const posts = ref([])
const questions = ref([])

const skuMap = ref({})
const userMap = ref({})

const stats = ref([
  { label: '文化条目', value: '—' },
  { label: '非遗项目', value: '—' },
  { label: '文物展品', value: '—' },
  { label: '文创商品', value: '—' }
])

const loading = reactive({
  culture: true, intangible: true, exhibition: true, event: true,
  product: true, post: true, question: true
})

const FALLBACK_USERS = ['文心雕龙', '拾遗君', '非遗小筑', '观物志', '匠作手记', '青瓷旧梦']

function userName(userId) {
  return userMap.value[userId] || '文化爱好者'
}
function fileUrl() {
  // 后端未提供文件访问接口，统一交由 CoverImage 占位渲染
  return ''
}
function dayOf(v) {
  const d = new Date(String(v || '').replace(' ', 'T'))
  return isNaN(d.getTime()) ? '--' : String(d.getDate()).padStart(2, '0')
}
function monthOf(v) {
  const d = new Date(String(v || '').replace(' ', 'T'))
  return isNaN(d.getTime()) ? '日期待定' : `${d.getMonth() + 1}月`
}
function dateRange(a, b) {
  if (!a && !b) return '长期开放'
  const f = (v) => {
    const d = new Date(String(v || '').replace(' ', 'T'))
    return isNaN(d.getTime()) ? '—' : `${d.getFullYear()}.${d.getMonth() + 1}.${d.getDate()}`
  }
  return `${f(a)} — ${f(b)}`
}

async function loadStats() {
  const [c, i, a, p] = await Promise.all([
    pageSafe(API.cultureResource, { current: 1, size: 1 }),
    pageSafe(API.intangibleProject, { current: 1, size: 1 }),
    pageSafe(API.artifact, { current: 1, size: 1 }),
    pageSafe(API.product, { current: 1, size: 1 })
  ])
  stats.value = [
    { label: '文化条目', value: c.total },
    { label: '非遗项目', value: i.total },
    { label: '文物展品', value: a.total },
    { label: '文创商品', value: p.total }
  ]
}

async function loadSkus() {
  const skus = await allSafe(API.productSku)
  const map = {}
  skus.forEach((s) => {
    const pid = s.productId
    const price = Number(s.salePrice)
    if (!map[pid] || (price && price < map[pid])) map[pid] = price
  })
  skuMap.value = map
}
function skuPriceOf(productId) {
  return skuMap.value[productId] || '—'
}

function buildUserMap(...lists) {
  const map = {}
  lists.forEach((list) => {
    ;(list || []).forEach((row) => {
      if (row.userId && !map[row.userId]) {
        map[row.userId] = FALLBACK_USERS[row.userId % FALLBACK_USERS.length]
      }
    })
  })
  userMap.value = map
}

async function loadAll() {
  const tasks = [
    pageSafe(API.cultureResource, { current: 1, size: 8, status: 1 }).then((r) => {
      resources.value = r.records
      loading.culture = false
    }),
    pageSafe(API.intangibleProject, { current: 1, size: 8, status: 1 }).then((r) => {
      intangible.value = r.records
      loading.intangible = false
    }),
    pageSafe(API.museumExhibition, { current: 1, size: 6 }).then((r) => {
      exhibitions.value = r.records
      loading.exhibition = false
    }),
    pageSafe(API.culturalEvent, { current: 1, size: 5 }).then((r) => {
      events.value = r.records
      loading.event = false
    }),
    pageSafe(API.product, { current: 1, size: 8, status: 1 }).then((r) => {
      products.value = r.records
      loading.product = false
    }),
    pageSafe(API.communityPost, { current: 1, size: 5 }).then((r) => {
      posts.value = r.records
      loading.post = false
    }),
    pageSafe(API.question, { current: 1, size: 5 }).then((r) => {
      questions.value = r.records
      loading.question = false
    }),
    loadStats(),
    loadSkus()
  ]
  await Promise.all(tasks)
  buildUserMap(posts.value, questions.value)
}

function goSearch() {
  const q = kw.value.trim()
  router.push({ path: '/search', query: q ? { q } : {} })
}

onMounted(loadAll)
</script>

<style scoped>
/* ---------- Hero ---------- */
.hero {
  position: relative;
  padding: 76px 0 96px;
  overflow: hidden;
  background:
    radial-gradient(circle at 14% 20%, rgba(217, 185, 105, 0.18), transparent 42%),
    radial-gradient(circle at 88% 12%, rgba(158, 43, 33, 0.12), transparent 40%),
    linear-gradient(180deg, rgba(255, 253, 247, 0.9), rgba(246, 240, 228, 0));
}
.hero-inner {
  display: grid;
  grid-template-columns: 1.5fr 1fr;
  gap: 50px;
  align-items: center;
}
.eyebrow {
  display: inline-block;
  font-size: 12.5px;
  letter-spacing: 0.36em;
  color: var(--gold);
  padding: 6px 16px;
  border: 1px solid var(--gold-soft);
  border-radius: 999px;
  background: var(--paper-2);
}
.hero h1 {
  margin-top: 22px;
  font-size: 50px;
  line-height: 1.28;
  letter-spacing: 0.04em;
}
.hero h1 em {
  font-style: normal;
  color: var(--cinnabar);
  position: relative;
}
.hero h1 em::after {
  content: '';
  position: absolute;
  left: 0; right: 0; bottom: 4px;
  height: 10px;
  background: linear-gradient(90deg, rgba(217, 185, 105, 0.5), transparent);
  z-index: -1;
}
.lead {
  margin-top: 22px;
  max-width: 560px;
  color: var(--ink-soft);
  font-size: 15.5px;
  line-height: 2;
}
.hero-search {
  margin-top: 30px;
  display: flex;
  gap: 12px;
  max-width: 560px;
}
.hero-search .btn { padding: 0 30px; height: 40px; }
.quick {
  margin-top: 26px;
  display: flex;
  flex-wrap: wrap;
  gap: 10px;
}
.q-item {
  display: inline-flex;
  align-items: center;
  gap: 6px;
  padding: 7px 15px;
  border-radius: 999px;
  background: var(--paper-2);
  border: 1px solid var(--line);
  font-size: 13px;
  color: var(--ink-soft);
  transition: all 0.2s;
}
.q-item:hover {
  border-color: var(--cinnabar);
  color: var(--cinnabar);
  transform: translateY(-2px);
  box-shadow: var(--shadow-sm);
}
.hero-right { position: relative; display: grid; place-items: center; }
.stat-card {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 2px;
  padding: 26px;
  border-radius: var(--radius-lg);
  background: var(--paper-2);
  border: 1px solid var(--line);
  box-shadow: var(--shadow);
  width: 100%;
  max-width: 360px;
}
.stat-item {
  padding: 16px 10px;
  text-align: center;
  border-radius: var(--radius);
  transition: background 0.2s;
}
.stat-item:hover { background: var(--paper-3); }
.stat-item b {
  display: block;
  font-family: var(--font-serif);
  font-size: 34px;
  color: var(--cinnabar);
  line-height: 1.1;
}
.stat-item span { font-size: 12.5px; color: var(--ink-mute); }
.seal-deco {
  position: absolute;
  right: -10px;
  top: -24px;
  font-family: var(--font-serif);
  font-size: 130px;
  color: rgba(158, 43, 33, 0.06);
  pointer-events: none;
  user-select: none;
}
.wave {
  position: absolute;
  left: 0; right: 0; bottom: 0;
  height: 3px;
  background: linear-gradient(90deg, transparent, var(--gold), var(--cinnabar), transparent);
  opacity: 0.5;
}

/* ---------- 展馆带 ---------- */
.museum-band {
  margin-top: 64px;
  padding: 52px 0 58px;
}
.ex-item {
  display: block;
  overflow: hidden;
}
.ex-cover { aspect-ratio: 16 / 10; }
.ex-body { padding: 16px 18px 20px; }
.ex-theme {
  font-size: 11.5px;
  letter-spacing: 0.22em;
  color: var(--m-gold);
  margin-bottom: 8px;
}
.ex-title { font-family: var(--font-serif); font-size: 18px; color: #fff; line-height: 1.4; }
.ex-intro { margin-top: 8px; font-size: 13px; color: var(--m-text-mute); line-height: 1.7; }
.ex-time { margin-top: 12px; font-size: 12px; color: var(--m-text-mute); letter-spacing: 0.06em; }
.recognize-cta {
  margin-top: 30px;
  padding: 26px 32px;
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 20px;
  flex-wrap: wrap;
}
.recognize-cta h3 { color: #fff; font-size: 21px; letter-spacing: 0.08em; }
.recognize-cta p { margin-top: 6px; font-size: 13.5px; }

/* ---------- 活动 ---------- */
.event-list { display: grid; gap: 14px; }
.event-row {
  display: flex;
  align-items: center;
  gap: 22px;
  padding: 16px 22px;
}
.date-box {
  flex-shrink: 0;
  width: 66px; height: 66px;
  border-radius: var(--radius);
  display: grid; place-content: center; text-align: center;
  background: linear-gradient(150deg, var(--cinnabar), #7d2019);
  color: #fff8ef;
}
.date-box b { font-family: var(--font-serif); font-size: 24px; line-height: 1; }
.date-box span { font-size: 11.5px; opacity: 0.85; }
.event-main { flex: 1; min-width: 0; }
.event-title { font-family: var(--font-serif); font-size: 17px; font-weight: 700; }
.event-meta {
  margin-top: 8px;
  display: flex;
  gap: 20px;
  flex-wrap: wrap;
  font-size: 13px;
  color: var(--ink-mute);
}
.event-meta span { display: inline-flex; align-items: center; gap: 5px; }
.event-right { text-align: right; display: grid; gap: 8px; justify-items: end; }
.capacity { font-size: 12.5px; color: var(--ink-mute); }

/* ---------- 社区 + 问答 ---------- */
.two-col {
  display: grid;
  grid-template-columns: 1.35fr 1fr;
  gap: 40px;
  margin-top: 20px;
}
.feed { display: grid; gap: 14px; }
.feed-item { display: flex; gap: 14px; padding: 18px 20px; }
.feed-avatar { width: 44px; height: 44px; flex-shrink: 0; }
.feed-body { flex: 1; min-width: 0; }
.feed-top { display: flex; align-items: center; justify-content: space-between; gap: 10px; }
.feed-top b { font-size: 14.5px; }
.feed-top span { font-size: 12px; }
.feed-body p { margin-top: 8px; font-size: 14px; color: var(--ink-soft); line-height: 1.75; }
.feed-acts { margin-top: 10px; display: flex; gap: 20px; font-size: 12.5px; color: var(--ink-mute); }
.feed-acts span { display: inline-flex; align-items: center; gap: 5px; }
.qa-list { display: grid; gap: 12px; }
.qa-item { display: block; padding: 16px 18px; }
.qa-title {
  font-family: var(--font-serif);
  font-size: 15.5px;
  font-weight: 700;
  line-height: 1.55;
  display: flex;
  gap: 9px;
}
.qa-mark {
  flex-shrink: 0;
  width: 22px; height: 22px;
  border-radius: 6px;
  display: grid; place-items: center;
  font-size: 12px;
  color: #fff;
  background: var(--cinnabar);
  margin-top: 2px;
}
.qa-meta {
  margin-top: 10px;
  display: flex;
  gap: 16px;
  font-size: 12px;
  color: var(--ink-mute);
}
.qa-meta span { display: inline-flex; align-items: center; gap: 4px; }
@media (max-width: 980px) {
  .hero-inner { grid-template-columns: 1fr; }
  .hero-right { display: none; }
  .two-col { grid-template-columns: 1fr; }
  .hero h1 { font-size: 38px; }
}
</style>
