<template>
  <div class="container">
    <el-breadcrumb separator="/" class="crumb">
      <el-breadcrumb-item :to="{ path: '/' }">首页</el-breadcrumb-item>
      <el-breadcrumb-item :to="{ path: '/intangible' }">非遗展示</el-breadcrumb-item>
      <el-breadcrumb-item>{{ item ? item.name : '详情' }}</el-breadcrumb-item>
    </el-breadcrumb>

    <LoadingBlock v-if="loading" />

    <EmptyState
      v-else-if="!item"
      icon="🏮"
      title="未找到该非遗项目"
      desc="该项目可能已下架或不存在"
    >
      <button class="btn btn-primary" @click="goBack">返回非遗展示</button>
    </EmptyState>

    <template v-else>
      <div class="detail-head">
        <div class="head-cover">
          <CoverImage :src="''" :seed="item.name" :label="item.name" :alt="item.name" />
        </div>
        <div class="head-body">
          <h1>{{ item.name }}</h1>
          <div class="pill-row">
            <el-tag v-if="item.level" type="warning" effect="plain">{{ item.level }}</el-tag>
            <el-tag v-if="regionName !== '—'" type="info" effect="plain">{{ regionName }}</el-tag>
            <el-tag v-if="protectionText" type="success" effect="plain">{{ protectionText }}</el-tag>
          </div>
          <div class="head-actions">
            <button class="btn btn-primary" @click="onFavorite">
              <el-icon><Star /></el-icon> 收藏
            </button>
          </div>
        </div>
      </div>

      <div v-if="sections.length" class="sections">
        <div v-for="s in sections" :key="s.title" class="panel">
          <div class="panel-title">{{ s.title }}</div>
          <div class="prose">{{ s.text }}</div>
        </div>
      </div>
      <EmptyState
        v-else
        icon="🏮"
        title="暂无项目资料"
        desc="该非遗项目的详细介绍正在补充整理中"
      />

      <div v-if="inheritors.length" class="block">
        <SectionTitle title="传承人" desc="该项目代表性传承人" />
        <div class="grid grid-4">
          <router-link
            v-for="h in inheritors"
            :key="h.id"
            :to="'/inheritor/' + h.id"
            class="inheritor card card-hover"
          >
            <CoverImage :src="''" :seed="h.name" :label="h.name" round class="i-avatar" />
            <div class="i-name ellipsis">{{ h.name }}</div>
            <div class="i-specialty ellipsis muted">{{ h.specialty || '—' }}</div>
            <el-tag :type="dictTagType('verificationStatus', h.verificationStatus)" effect="plain" size="small">
              {{ dictText('verificationStatus', h.verificationStatus) }}
            </el-tag>
          </router-link>
        </div>
      </div>

      <div v-if="products.length" class="block">
        <SectionTitle title="相关文创" desc="源自该非遗项目的文创好物" />
        <div class="grid grid-4">
          <ContentCard
            v-for="p in products"
            :key="p.id"
            :to="'/mall/product/' + p.id"
            :title="p.name"
            :seed="p.name"
            :summary="p.subtitle || p.culturalStory"
            :badge="{ text: '文创', type: 'info' }"
          />
        </div>
      </div>

      <div v-if="points.length" class="block">
        <SectionTitle title="地理位置" desc="该项目相关的文化点位" more="/map" more-text="查看文化地图" />
        <div class="grid grid-3">
          <div v-for="p in points" :key="p.id" class="panel point-item">
            <div class="p-name">{{ p.name }}</div>
            <div class="muted">{{ p.address || '地址待补充' }}</div>
          </div>
        </div>
      </div>
    </template>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { Star } from '@element-plus/icons-vue'
import CoverImage from '@/components/CoverImage.vue'
import EmptyState from '@/components/EmptyState.vue'
import LoadingBlock from '@/components/LoadingBlock.vue'
import SectionTitle from '@/components/SectionTitle.vue'
import ContentCard from '@/components/ContentCard.vue'
import { API, allSafe, bySafe, fetchById, pageSafe, createOne } from '@/api'
import { dictText, dictTagType } from '@/config/dicts'
import { useUserStore } from '@/store/user'

const route = useRoute()
const router = useRouter()
const userStore = useUserStore()

const id = route.params.id
const item = ref(null)
const loading = ref(true)
const regionName = ref('—')
const inheritors = ref([])
const products = ref([])
const points = ref([])

const protectionText = computed(() => {
  const v = item.value && item.value.protectionStatus
  return v === null || v === undefined || v === '' ? '' : String(v)
})

const sections = computed(() => {
  if (!item.value) return []
  return [
    { title: '历史沿革', text: item.value.history },
    { title: '制作工艺', text: item.value.processDesc },
    { title: '文化价值', text: item.value.valueDesc },
    { title: '保护现状', text: item.value.protectionStatus }
  ].filter((s) => s.text)
})

async function loadInheritors() {
  const rels = await bySafe(API.intangibleProjectInheritor, 'list-by-project-id', { projectId: id })
  const list = []
  for (const rel of rels) {
    try {
      const h = await fetchById(API.inheritorProfile, rel.inheritorId)
      if (h) list.push(h)
    } catch (e) {
      // 忽略单条异常
    }
  }
  inheritors.value = list
}

async function load() {
  loading.value = true
  try {
    item.value = await fetchById(API.intangibleProject, id)
  } catch (e) {
    item.value = null
  } finally {
    loading.value = false
  }
  if (!item.value) return

  const [regions, productRes, pointRes] = await Promise.all([
    allSafe(API.region),
    pageSafe(API.product, { current: 1, size: 4, originProjectId: id }),
    bySafe(API.cultureMapPoint, 'list-by-resource-id', { resourceId: id })
  ])
  const reg = regions.find((r) => String(r.id) === String(item.value.regionId))
  regionName.value = reg ? reg.regionName : '—'
  products.value = productRes.records
  points.value = pointRes
  await loadInheritors()
}

async function onFavorite() {
  if (!userStore.isLogin) {
    ElMessage.warning('请先登录')
    router.push('/login')
    return
  }
  try {
    await createOne(API.userFavorite, {
      userId: userStore.userId,
      targetType: 'intangible',
      targetId: Number(id)
    })
    ElMessage.success('已收藏')
  } catch (e) {
    // 失败提示由 http 拦截器处理
  }
}

function goBack() {
  router.push('/intangible')
}

onMounted(load)
</script>

<style scoped>
.crumb { margin: 26px 0 10px; }
.head-cover {
  aspect-ratio: 4 / 3;
  border-radius: var(--radius);
  overflow: hidden;
  border: 1px solid var(--line);
}
.head-body { display: flex; flex-direction: column; gap: 18px; }
.head-body h1 { font-size: 30px; line-height: 1.35; }
.pill-row { display: flex; flex-wrap: wrap; gap: 8px; }
.head-actions { margin-top: 6px; }
.sections { margin-top: 34px; }
.block { margin-top: 40px; }
.inheritor {
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 8px;
  padding: 26px 18px;
  text-align: center;
}
.i-avatar { width: 76px; height: 76px; }
.i-name { font-family: var(--font-serif); font-size: 17px; font-weight: 700; }
.i-specialty { font-size: 12.5px; max-width: 100%; }
.point-item .p-name { font-family: var(--font-serif); font-size: 16px; font-weight: 700; margin-bottom: 6px; }
</style>
