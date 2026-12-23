<template>
  <div class="container">
    <div class="page-hero">
      <h1>文化社区</h1>
      <p class="sub">分享你的文化见闻，与同好一起记录文脉</p>
    </div>

    <div class="community">
      <!-- ===== 左侧主区 ===== -->
      <main class="main">
        <!-- 发布动态 -->
        <div class="card publish">
          <div class="publish-head">
            <CoverImage :seed="myName" :label="myName" round class="pub-avatar" />
            <div class="pub-tip">
              <div class="pub-name">{{ isLogin ? myName : '游客' }}</div>
              <div class="muted pub-sub">记录此刻的文化见闻…</div>
            </div>
          </div>
          <el-input
            v-model="draft"
            type="textarea"
            :rows="3"
            maxlength="500"
            show-word-limit
            resize="none"
            placeholder="分享你的文化见闻、探店心得或一件旧物…"
          />
          <div class="publish-foot">
            <span class="muted">{{ isLogin ? '发布后即刻展示在社区' : '发布前请先登录' }}</span>
            <button class="btn btn-primary" :disabled="publishing" @click="submitPost">发 布</button>
          </div>
        </div>

        <!-- 搜索与排序 -->
        <div class="toolbar">
          <el-input
            v-model="keyword"
            class="grow"
            placeholder="搜索动态内容"
            :prefix-icon="Search"
            clearable
            @keyup.enter="reload"
          />
          <button class="btn btn-ghost" @click="reload">搜 索</button>
        </div>

        <div class="feed-head">
          <div class="chip-row">
            <span class="chip" :class="{ active: sort === 'new' }" @click="setSort('new')">最新</span>
            <span class="chip" :class="{ active: sort === 'hot' }" @click="setSort('hot')">最热</span>
          </div>
          <div class="chip-row">
            <span
              v-for="t in TOPICS"
              :key="t"
              class="chip"
              :class="{ active: keyword === t }"
              @click="pickTopic(t)"
            >#{{ t }}</span>
          </div>
        </div>

        <LoadingBlock v-if="loading" />

        <template v-else>
          <EmptyState
            v-if="!list.length"
            icon="💬"
            title="社区暂无动态"
            desc="成为第一个分享的人"
          />
          <template v-else>
            <article v-for="p in list" :key="p.id" class="card card-hover post">
              <header class="post-head">
                <CoverImage
                  :seed="String(p.userId)"
                  :label="nickName(p.userId)"
                  round
                  class="post-avatar"
                />
                <div class="post-user">
                  <div class="post-name">{{ nickName(p.userId) }}</div>
                  <div class="muted post-time">{{ fromNow(postTime(p)) }}</div>
                </div>
              </header>

              <div class="post-body clamp-3" @click="goDetail(p.id)">{{ p.content }}</div>

              <footer class="post-foot">
                <button class="act" type="button" @click="like(p)">
                  <el-icon><Star /></el-icon><span>点赞 {{ p.likeCount || 0 }}</span>
                </button>
                <button class="act" type="button" @click="goDetail(p.id)">
                  <el-icon><ChatDotRound /></el-icon><span>评论 {{ p.commentCount || 0 }}</span>
                </button>
              </footer>
            </article>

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
      </main>

      <!-- ===== 右侧栏 ===== -->
      <aside class="side">
        <div class="panel">
          <div class="panel-title">社区规范</div>
          <ul class="rules">
            <li v-for="(r, i) in RULES" :key="i">{{ r }}</li>
          </ul>
        </div>
        <div class="panel">
          <div class="panel-title">热门话题</div>
          <div class="chip-row">
            <span
              v-for="t in TOPICS"
              :key="t"
              class="chip"
              :class="{ active: keyword === t }"
              @click="pickTopic(t)"
            >#{{ t }}</span>
          </div>
        </div>
      </aside>
    </div>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { Search, Star, ChatDotRound } from '@element-plus/icons-vue'
import CoverImage from '@/components/CoverImage.vue'
import EmptyState from '@/components/EmptyState.vue'
import LoadingBlock from '@/components/LoadingBlock.vue'
import { API, pageSafe, createOne } from '@/api'
import { fromNow } from '@/utils/format'
import { useUserStore } from '@/store/user'

const router = useRouter()
const userStore = useUserStore()

const isLogin = computed(() => userStore.isLogin)
const myName = computed(() => userStore.displayName || '文化爱好者')

// 话题标签（纯装饰性常量）
const TOPICS = ['烟台民俗', '非遗技艺', '传统书画', '文物探访', '节气之美', '匠人手记']

// 社区规范（纯装饰性常量文案）
const RULES = [
  '发布规则：围绕传统文化、非遗、文物、民俗等主题分享真实见闻，禁止广告与违规内容。',
  '版权提示：请尊重原作者版权，转载图文请注明出处，避免上传无授权素材。',
  '违规处理：涉及虚假、侵权或骚扰内容，平台将下架动态并视情节限制账号功能。'
]

// 昵称占位（后端无公开用户查询，按 userId 生成）
const NICKNAMES = ['文脉拾遗', '墨客', '青瓷小生', '山间访古', '节气收藏家', '匠人学徒', '听风者', '古韵新声']
function nickName(userId) {
  const n = Number(userId)
  if (!n || Number.isNaN(n)) return '文化爱好者'
  return NICKNAMES[(n - 1 + NICKNAMES.length) % NICKNAMES.length]
}

const loading = ref(false)
const publishing = ref(false)
const draft = ref('')
const keyword = ref('')
const sort = ref('new')
const current = ref(1)
const size = 10
const total = ref(0)
const rawList = ref([])

const list = computed(() =>
  sort.value === 'hot'
    ? [...rawList.value].sort((a, b) => (b.likeCount || 0) - (a.likeCount || 0))
    : rawList.value
)

function postTime(p) {
  return p.createdAt || p.created_at || ''
}

async function loadList() {
  loading.value = true
  try {
    const { records, total: t } = await pageSafe(API.communityPost, {
      current: current.value,
      size,
      keyword: keyword.value || undefined
    })
    rawList.value = records || []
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

function setSort(s) {
  sort.value = s
}

function pickTopic(t) {
  keyword.value = keyword.value === t ? '' : t
  reload()
}

function goDetail(id) {
  router.push(`/community/post/${id}`)
}

async function submitPost() {
  if (!isLogin.value) {
    ElMessage.warning('请先登录后再发布动态')
    router.push('/login')
    return
  }
  const content = draft.value.trim()
  if (!content) {
    ElMessage.warning('请输入要分享的内容')
    return
  }
  publishing.value = true
  try {
    await createOne(API.communityPost, {
      userId: userStore.userId,
      content,
      visibility: 0,
      status: 1,
      likeCount: 0,
      commentCount: 0
    })
    ElMessage.success('发布成功')
    draft.value = ''
    current.value = 1
    await loadList()
  } catch (e) {
    // 失败提示交由 http 拦截器处理
  } finally {
    publishing.value = false
  }
}

async function like(p) {
  if (!isLogin.value) {
    ElMessage.warning('请先登录后再点赞')
    router.push('/login')
    return
  }
  if (p.__liked) return
  try {
    await createOne(API.communityLike, {
      userId: userStore.userId,
      targetType: 'post',
      targetId: p.id
    })
    p.likeCount = (p.likeCount || 0) + 1
    p.__liked = true
  } catch (e) {
    // 静默降级
  }
}

onMounted(loadList)
</script>

<style scoped>
.community {
  display: grid;
  grid-template-columns: minmax(0, 1fr) 320px;
  gap: 28px;
  align-items: start;
  padding-bottom: 30px;
}
.main { min-width: 0; display: grid; gap: 20px; }
.side { display: grid; gap: 22px; position: sticky; top: 84px; }

/* 发布动态 */
.publish { padding: 20px 22px; }
.publish-head { display: flex; align-items: center; gap: 12px; margin-bottom: 14px; }
.pub-avatar { width: 46px; height: 46px; flex: none; }
.pub-name { font-family: var(--font-serif); font-weight: 700; font-size: 15.5px; }
.pub-sub { font-size: 12.5px; }
.publish-foot {
  display: flex;
  align-items: center;
  justify-content: space-between;
  margin-top: 14px;
  font-size: 13px;
}

/* 排序 / 话题 */
.feed-head {
  display: flex;
  flex-wrap: wrap;
  align-items: center;
  justify-content: space-between;
  gap: 12px;
}

/* 动态卡片 */
.post { padding: 20px 22px; }
.post-head { display: flex; align-items: center; gap: 12px; }
.post-avatar { width: 44px; height: 44px; flex: none; }
.post-name { font-family: var(--font-serif); font-weight: 700; font-size: 15px; }
.post-time { font-size: 12.5px; }
.post-body {
  margin: 14px 0;
  font-size: 15px;
  line-height: 1.85;
  color: var(--ink-soft);
  cursor: pointer;
  word-break: break-word;
}
.post-body:hover { color: var(--ink); }
.post-foot {
  display: flex;
  gap: 22px;
  border-top: 1px dashed var(--line);
  padding-top: 12px;
}
.act {
  display: inline-flex;
  align-items: center;
  gap: 6px;
  border: none;
  background: none;
  color: var(--ink-mute);
  font-size: 13.5px;
  cursor: pointer;
  transition: color 0.2s;
}
.act:hover { color: var(--cinnabar); }

.pager { display: flex; justify-content: center; margin-top: 8px; }

/* 右侧栏 */
.rules { display: grid; gap: 12px; }
.rules li {
  font-size: 13.5px;
  line-height: 1.7;
  color: var(--ink-soft);
  padding-left: 14px;
  position: relative;
}
.rules li::before {
  content: '';
  position: absolute;
  left: 0;
  top: 8px;
  width: 6px;
  height: 6px;
  border-radius: 50%;
  background: linear-gradient(135deg, var(--cinnabar), var(--gold));
}

@media (max-width: 900px) {
  .community { grid-template-columns: 1fr; }
  .side { position: static; }
}
</style>
