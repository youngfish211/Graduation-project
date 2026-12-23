<template>
  <div class="container">
    <el-breadcrumb separator="/" class="crumb">
      <el-breadcrumb-item :to="{ path: '/' }">首页</el-breadcrumb-item>
      <el-breadcrumb-item :to="{ path: '/intangible' }">非遗展示</el-breadcrumb-item>
      <el-breadcrumb-item>{{ item ? item.name : '传承人' }}</el-breadcrumb-item>
    </el-breadcrumb>

    <LoadingBlock v-if="loading" />

    <EmptyState
      v-else-if="!item"
      icon="🏮"
      title="未找到该传承人"
      desc="该传承人信息可能已下架或不存在"
    >
      <button class="btn btn-primary" @click="goBack">返回非遗展示</button>
    </EmptyState>

    <template v-else>
      <div class="profile card">
        <CoverImage :src="''" :seed="item.name" :label="item.name" round class="p-avatar" />
        <div class="p-main">
          <div class="p-top">
            <h1>{{ item.name }}</h1>
            <el-tag :type="dictTagType('verificationStatus', item.verificationStatus)" effect="plain">
              {{ dictText('verificationStatus', item.verificationStatus) }}
            </el-tag>
          </div>
          <div class="p-specialty">
            <span class="muted">专长领域：</span>{{ item.specialty || '—' }}
          </div>
          <div class="p-intro prose">{{ item.intro || '暂无个人简介' }}</div>
        </div>
      </div>

      <div v-if="item.credentialDesc" class="panel cred">
        <div class="panel-title">资质证明说明</div>
        <div class="prose">{{ item.credentialDesc }}</div>
      </div>

      <div class="block">
        <SectionTitle title="关联非遗项目" desc="该传承人参与的代表性项目" />
        <div v-if="projects.length" class="grid grid-4">
          <ContentCard
            v-for="p in projects"
            :key="p.id"
            :to="'/intangible/' + p.id"
            :title="p.name"
            :seed="p.name"
            :summary="p.history"
            :badge="{ text: '非遗', type: 'warning' }"
            :meta="[p.level || '非遗项目']"
          />
        </div>
        <EmptyState
          v-else
          icon="🏮"
          title="暂无关联项目"
          desc="该传承人暂未关联非遗项目"
        />
      </div>
    </template>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import CoverImage from '@/components/CoverImage.vue'
import EmptyState from '@/components/EmptyState.vue'
import LoadingBlock from '@/components/LoadingBlock.vue'
import SectionTitle from '@/components/SectionTitle.vue'
import ContentCard from '@/components/ContentCard.vue'
import { API, allSafe, fetchById } from '@/api'
import { dictText, dictTagType } from '@/config/dicts'

const route = useRoute()
const router = useRouter()

const id = route.params.id
const item = ref(null)
const loading = ref(true)
const projects = ref([])

async function loadProjects() {
  const rels = await allSafe(API.intangibleProjectInheritor)
  const ids = rels
    .filter((r) => String(r.inheritorId) === String(id))
    .map((r) => r.projectId)
  const list = []
  for (const pid of ids) {
    try {
      const p = await fetchById(API.intangibleProject, pid)
      if (p) list.push(p)
    } catch (e) {
      // 忽略单条异常
    }
  }
  projects.value = list
}

async function load() {
  loading.value = true
  try {
    item.value = await fetchById(API.inheritorProfile, id)
  } catch (e) {
    item.value = null
  } finally {
    loading.value = false
  }
  if (!item.value) return
  await loadProjects()
}

function goBack() {
  router.push('/intangible')
}

onMounted(load)
</script>

<style scoped>
.crumb { margin: 26px 0 10px; }
.profile {
  display: flex;
  align-items: flex-start;
  gap: 30px;
  padding: 34px 36px;
}
.p-avatar { width: 120px; height: 120px; flex-shrink: 0; }
.p-main { flex: 1; min-width: 0; }
.p-top { display: flex; align-items: center; gap: 14px; flex-wrap: wrap; }
.p-top h1 { font-size: 28px; }
.p-specialty { margin-top: 14px; font-size: 14.5px; }
.p-intro { margin-top: 16px; }
.cred { margin-top: 26px; }
.block { margin-top: 40px; }
@media (max-width: 640px) {
  .profile { flex-direction: column; align-items: center; text-align: center; }
  .p-top { justify-content: center; }
}
</style>
