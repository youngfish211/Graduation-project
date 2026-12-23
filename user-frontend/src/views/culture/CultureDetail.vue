<template>
  <div class="container">
    <el-breadcrumb separator="/" class="crumb">
      <el-breadcrumb-item :to="{ path: '/' }">首页</el-breadcrumb-item>
      <el-breadcrumb-item :to="{ path: '/culture' }">文化目录</el-breadcrumb-item>
      <el-breadcrumb-item>{{ item ? item.title : '详情' }}</el-breadcrumb-item>
    </el-breadcrumb>

    <LoadingBlock v-if="loading" />

    <EmptyState
      v-else-if="!item"
      icon="📜"
      title="未找到该文化条目"
      desc="该条目可能已下架或不存在"
    >
      <button class="btn btn-primary" @click="goBack">返回文化目录</button>
    </EmptyState>

    <template v-else>
      <div class="detail-head">
        <div class="head-cover">
          <CoverImage :src="''" :seed="item.title" :label="item.title" :alt="item.title" />
        </div>
        <div class="head-body">
          <h1>{{ item.title }}</h1>
          <div class="head-meta">
            <span>来源：{{ item.sourceName || '平台收录' }}</span>
            <span>发布时间：{{ formatDate(item.publishedAt) }}</span>
          </div>
          <div v-if="tags.length" class="pill-row">
            <span v-for="t in tags" :key="t" class="pill pill-jade">{{ t }}</span>
          </div>
          <div class="head-actions">
            <button class="btn btn-primary" @click="onFavorite">
              <el-icon><Star /></el-icon> 收藏
            </button>
            <button class="btn btn-ghost" @click="onShare">
              <el-icon><Share /></el-icon> 分享
            </button>
          </div>
        </div>
      </div>

      <div class="layout">
        <div class="main">
          <div class="panel">
            <div class="panel-title">详细介绍</div>
            <div v-if="item.content" class="prose">{{ item.content }}</div>
            <div v-else class="muted">暂无详细介绍</div>
          </div>

          <div v-if="media.length" class="panel">
            <div class="panel-title">相关媒体</div>
            <div class="grid grid-4 media-grid">
              <div v-for="m in media" :key="m.id" class="media-item card-hover">
                <CoverImage :src="''" :seed="item.title + '-' + m.id" :label="item.title" />
              </div>
            </div>
          </div>
        </div>

        <aside class="side">
          <div class="panel">
            <div class="panel-title">基本信息</div>
            <div class="info-list">
              <div class="row"><span class="k">分类</span><span class="v">{{ categoryName }}</span></div>
              <div class="row"><span class="k">地区</span><span class="v">{{ regionName }}</span></div>
              <div class="row"><span class="k">来源名称</span><span class="v">{{ item.sourceName || '—' }}</span></div>
              <div class="row">
                <span class="k">来源链接</span>
                <span class="v">
                  <a v-if="item.sourceUrl" :href="item.sourceUrl" target="_blank" rel="noopener">{{ item.sourceUrl }}</a>
                  <template v-else>—</template>
                </span>
              </div>
              <div class="row"><span class="k">发布时间</span><span class="v">{{ formatDate(item.publishedAt) }}</span></div>
            </div>
          </div>

          <div v-if="tags.length" class="panel">
            <div class="panel-title">相关标签</div>
            <div class="pill-row">
              <span v-for="t in tags" :key="t" class="pill">{{ t }}</span>
            </div>
          </div>
        </aside>
      </div>

      <div v-if="related.length" class="related">
        <SectionTitle title="相关推荐" desc="同分类文化资源" />
        <div class="grid grid-4">
          <ContentCard
            v-for="r in related"
            :key="r.id"
            :to="'/culture/' + r.id"
            :title="r.title"
            :seed="r.title"
            :summary="r.summary"
            :badge="{ text: '文化', type: 'info' }"
            :meta="[r.sourceName || '平台收录']"
          />
        </div>
      </div>
    </template>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { ElMessage, ElMessageBox } from 'element-plus'
import { Star, Share } from '@element-plus/icons-vue'
import CoverImage from '@/components/CoverImage.vue'
import EmptyState from '@/components/EmptyState.vue'
import LoadingBlock from '@/components/LoadingBlock.vue'
import SectionTitle from '@/components/SectionTitle.vue'
import ContentCard from '@/components/ContentCard.vue'
import { API, allSafe, bySafe, fetchById, pageSafe, createOne } from '@/api'
import { formatDate } from '@/utils/format'
import { useUserStore } from '@/store/user'

const route = useRoute()
const router = useRouter()
const userStore = useUserStore()

const id = route.params.id
const item = ref(null)
const loading = ref(true)
const media = ref([])
const tags = ref([])
const related = ref([])
const categoryName = ref('—')
const regionName = ref('—')

async function load() {
  loading.value = true
  try {
    item.value = await fetchById(API.cultureResource, id)
  } catch (e) {
    item.value = null
  } finally {
    loading.value = false
  }
  if (!item.value) return

  const [cats, regions, resourceTags, mediaList] = await Promise.all([
    allSafe(API.cultureCategory),
    allSafe(API.region),
    bySafe(API.cultureResourceTag, 'list-by-resource-id', { resourceId: id }),
    bySafe(API.cultureMedia, 'list-by-resource-id', { resourceId: id })
  ])
  media.value = mediaList

  const cat = cats.find((c) => String(c.id) === String(item.value.categoryId))
  categoryName.value = cat ? cat.name : '—'
  const reg = regions.find((r) => String(r.id) === String(item.value.regionId))
  regionName.value = reg ? reg.regionName : '—'

  if (resourceTags.length) {
    const allTags = await allSafe(API.cultureTag)
    const map = {}
    allTags.forEach((t) => { map[t.id] = t.tagName })
    tags.value = resourceTags.map((r) => map[r.tagId]).filter(Boolean)
  }

  if (item.value.categoryId) {
    const { records } = await pageSafe(API.cultureResource, {
      current: 1,
      size: 4,
      categoryId: item.value.categoryId
    })
    related.value = records.filter((r) => String(r.id) !== String(id)).slice(0, 4)
  }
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
      targetType: 'culture',
      targetId: Number(id)
    })
    ElMessage.success('已收藏')
  } catch (e) {
    // 失败提示由 http 拦截器处理
  }
}

function onShare() {
  ElMessageBox.alert('复制链接分享给好友：' + window.location.href, '分享', {
    confirmButtonText: '知道了'
  })
}

function goBack() {
  router.push('/culture')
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
.head-body { display: flex; flex-direction: column; gap: 16px; }
.head-body h1 { font-size: 30px; line-height: 1.35; }
.head-meta { display: flex; flex-wrap: wrap; gap: 20px; color: var(--ink-mute); font-size: 13.5px; }
.pill-row { display: flex; flex-wrap: wrap; gap: 8px; }
.head-actions { display: flex; gap: 12px; margin-top: 6px; }
.layout {
  display: grid;
  grid-template-columns: 1fr 330px;
  gap: 26px;
  margin-top: 34px;
}
.main, .side { min-width: 0; }
.side .info-list { grid-template-columns: 1fr; }
.media-grid { margin-top: 4px; }
.media-item {
  aspect-ratio: 1 / 1;
  border-radius: var(--radius);
  overflow: hidden;
  border: 1px solid var(--line);
}
.related { margin-top: 40px; }
@media (max-width: 900px) {
  .layout { grid-template-columns: 1fr; }
}
</style>
