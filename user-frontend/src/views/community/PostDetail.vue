<template>
  <div class="container">
    <div class="page-hero">
      <h1>动态详情</h1>
      <p class="sub">与同好一同品读、留言，记录文化的每一处细节</p>
    </div>

    <LoadingBlock v-if="loading" />

    <template v-else>
      <EmptyState
        v-if="!post"
        icon="💬"
        title="动态不存在或已删除"
        desc="换一条动态看看吧"
      >
        <button class="btn btn-primary" @click="router.push('/community')">返回社区</button>
      </EmptyState>

      <div v-else class="detail-wrap">
        <!-- 正文 -->
        <article class="card post-main">
          <header class="post-head">
            <CoverImage
              :seed="String(post.userId)"
              :label="nickName(post.userId)"
              round
              class="post-avatar"
            />
            <div class="post-user">
              <div class="post-name">{{ nickName(post.userId) }}</div>
              <div class="muted post-time">{{ fromNow(postTime(post)) }}</div>
            </div>
          </header>

          <div class="prose post-content">{{ post.content }}</div>

          <!-- 媒体 -->
          <div v-if="media.length" class="media-grid">
            <CoverImage
              v-for="m in media"
              :key="m.id"
              :seed="String(m.fileId || m.id)"
              :label="'图' + m.sortNo"
              alt="动态图片"
              class="media-item"
            />
          </div>

          <!-- 互动条 -->
          <footer class="post-foot">
            <button class="act" type="button" @click="like">
              <el-icon><Star /></el-icon><span>点赞 {{ post.likeCount || 0 }}</span>
            </button>
            <button class="act" type="button" @click="favorite">
              <el-icon><CollectionTag /></el-icon><span>收藏</span>
            </button>
            <button class="act" type="button" @click="report">
              <el-icon><Warning /></el-icon><span>举报</span>
            </button>
          </footer>
        </article>

        <!-- 评论区 -->
        <section class="panel">
          <div class="panel-title">评论（{{ flatComments.length }}）</div>

          <EmptyState
            v-if="!comments.length"
            icon="💬"
            title="还没有评论，来说两句吧"
          />

          <div v-else class="comment-list">
            <div v-for="c in comments" :key="c.id" class="comment">
              <CoverImage
                :seed="String(c.userId)"
                :label="nickName(c.userId)"
                round
                class="cm-avatar"
              />
              <div class="cm-main">
                <div class="cm-head">
                  <span class="cm-name">{{ nickName(c.userId) }}</span>
                  <span class="muted cm-time">{{ fromNow(postTime(c)) }}</span>
                </div>
                <div class="cm-body">{{ c.content }}</div>
                <div class="cm-actions">
                  <button class="link" type="button" @click="toggleReply(c.id)">
                    {{ replyTo === c.id ? '收起' : '回复' }}
                  </button>
                </div>

                <div v-if="replyTo === c.id" class="reply-box">
                  <el-input
                    v-model="replyText"
                    type="textarea"
                    :rows="2"
                    maxlength="300"
                    resize="none"
                    placeholder="写下你的回复…"
                  />
                  <div class="reply-actions">
                    <button class="btn btn-ghost" type="button" @click="replyTo = null">取消</button>
                    <button class="btn btn-primary" type="button" @click="submitReply(c.id)">回复</button>
                  </div>
                </div>

                <!-- 子评论 -->
                <div v-if="c.children && c.children.length" class="children">
                  <div v-for="child in c.children" :key="child.id" class="comment child">
                    <CoverImage
                      :seed="String(child.userId)"
                      :label="nickName(child.userId)"
                      round
                      class="cm-avatar"
                    />
                    <div class="cm-main">
                      <div class="cm-head">
                        <span class="cm-name">{{ nickName(child.userId) }}</span>
                        <span class="muted cm-time">{{ fromNow(postTime(child)) }}</span>
                      </div>
                      <div class="cm-body">{{ child.content }}</div>
                    </div>
                  </div>
                </div>
              </div>
            </div>
          </div>

          <!-- 发表评论 -->
          <div class="comment-form">
            <el-input
              v-model="commentText"
              type="textarea"
              :rows="3"
              maxlength="500"
              show-word-limit
              resize="none"
              placeholder="发表你的评论…"
            />
            <div class="form-actions">
              <button class="btn btn-primary" type="button" @click="submitComment">发表评论</button>
            </div>
          </div>
        </section>
      </div>
    </template>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { Star, CollectionTag, Warning } from '@element-plus/icons-vue'
import CoverImage from '@/components/CoverImage.vue'
import EmptyState from '@/components/EmptyState.vue'
import LoadingBlock from '@/components/LoadingBlock.vue'
import { API, fetchById, bySafe, createOne } from '@/api'
import { fromNow } from '@/utils/format'
import { useUserStore } from '@/store/user'

const route = useRoute()
const router = useRouter()
const userStore = useUserStore()

const postId = route.params.id
const loading = ref(true)
const post = ref(null)
const media = ref([])
const comments = ref([])
const commentText = ref('')
const replyTo = ref(null)
const replyText = ref('')

const NICKNAMES = ['文脉拾遗', '墨客', '青瓷小生', '山间访古', '节气收藏家', '匠人学徒', '听风者', '古韵新声']
function nickName(userId) {
  const n = Number(userId)
  if (!n || Number.isNaN(n)) return '文化爱好者'
  return NICKNAMES[(n - 1 + NICKNAMES.length) % NICKNAMES.length]
}

function postTime(p) {
  return p.createdAt || p.created_at || ''
}

const flatComments = computed(() => {
  const arr = []
  comments.value.forEach((c) => {
    arr.push(c)
    if (c.children && c.children.length) arr.push(...c.children)
  })
  return arr
})

function buildTree(list) {
  const map = {}
  list.forEach((c) => {
    map[c.id] = { ...c, children: [] }
  })
  const roots = []
  list.forEach((c) => {
    const node = map[c.id]
    const pid = c.parentId
    if (pid && map[pid]) map[pid].children.push(node)
    else roots.push(node)
  })
  return roots
}

async function loadPost() {
  try {
    post.value = await fetchById(API.communityPost, postId)
  } catch (e) {
    post.value = null
  }
}

async function loadMedia() {
  media.value = await bySafe(API.communityPostMedia, 'list-by-post-id', { postId })
}

async function loadComments() {
  const list = await bySafe(API.communityComment, 'list-by-post-id', { postId })
  comments.value = buildTree(list)
}

async function loadAll() {
  loading.value = true
  try {
    await loadPost()
    if (post.value) {
      await Promise.all([loadMedia(), loadComments()])
    }
  } finally {
    loading.value = false
  }
}

async function like() {
  if (!userStore.isLogin) {
    ElMessage.warning('请先登录后再点赞')
    router.push('/login')
    return
  }
  if (!post.value) return
  try {
    await createOne(API.communityLike, {
      userId: userStore.userId,
      targetType: 'post',
      targetId: post.value.id
    })
    post.value.likeCount = (post.value.likeCount || 0) + 1
  } catch (e) {
    // 静默降级
  }
}

async function favorite() {
  if (!userStore.isLogin) {
    ElMessage.warning('请先登录后再收藏')
    router.push('/login')
    return
  }
  try {
    await createOne(API.userFavorite, {
      userId: userStore.userId,
      targetType: 'post',
      targetId: post.value.id
    })
    ElMessage.success('已收藏')
  } catch (e) {
    // 失败提示交由 http 拦截器处理
  }
}

async function report() {
  if (!userStore.isLogin) {
    ElMessage.warning('请先登录后再举报')
    router.push('/login')
    return
  }
  try {
    await createOne('/api/community/content-report', {
      reporterId: userStore.userId,
      targetType: 'post',
      targetId: post.value.id,
      reason: '用户举报',
      status: 0
    })
    ElMessage.success('举报已记录')
  } catch (e) {
    ElMessage.info('已收到您的举报，我们会尽快处理')
  }
}

function toggleReply(id) {
  if (replyTo.value === id) {
    replyTo.value = null
  } else {
    replyTo.value = id
    replyText.value = ''
  }
}

async function submitReply(parentId) {
  if (!userStore.isLogin) {
    ElMessage.warning('请先登录后再回复')
    router.push('/login')
    return
  }
  const content = replyText.value.trim()
  if (!content) {
    ElMessage.warning('请输入回复内容')
    return
  }
  try {
    await createOne(API.communityComment, {
      postId,
      userId: userStore.userId,
      parentId,
      content,
      status: 0
    })
    ElMessage.success('回复成功')
    replyTo.value = null
    replyText.value = ''
    await loadComments()
  } catch (e) {
    // 失败提示交由 http 拦截器处理
  }
}

async function submitComment() {
  if (!userStore.isLogin) {
    ElMessage.warning('请先登录后再评论')
    router.push('/login')
    return
  }
  const content = commentText.value.trim()
  if (!content) {
    ElMessage.warning('请输入评论内容')
    return
  }
  try {
    await createOne(API.communityComment, {
      postId,
      userId: userStore.userId,
      parentId: null,
      content,
      status: 0
    })
    ElMessage.success('评论成功')
    commentText.value = ''
    await loadComments()
  } catch (e) {
    // 失败提示交由 http 拦截器处理
  }
}

onMounted(loadAll)
</script>

<style scoped>
.detail-wrap {
  display: grid;
  gap: 22px;
  padding-bottom: 30px;
  max-width: 860px;
  margin: 0 auto;
}

/* 正文 */
.post-main { padding: 26px 30px; }
.post-head { display: flex; align-items: center; gap: 12px; }
.post-avatar { width: 48px; height: 48px; flex: none; }
.post-name { font-family: var(--font-serif); font-weight: 700; font-size: 16px; }
.post-time { font-size: 12.5px; }
.post-content { margin: 18px 0; }

/* 媒体网格 */
.media-grid {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  gap: 10px;
  margin-bottom: 18px;
}
.media-item { aspect-ratio: 1; border-radius: var(--radius-sm); overflow: hidden; }

/* 互动条 */
.post-foot {
  display: flex;
  gap: 26px;
  border-top: 1px dashed var(--line);
  padding-top: 14px;
}
.act {
  display: inline-flex;
  align-items: center;
  gap: 6px;
  border: none;
  background: none;
  color: var(--ink-mute);
  font-size: 14px;
  cursor: pointer;
  transition: color 0.2s;
}
.act:hover { color: var(--cinnabar); }

/* 评论区 */
.comment-list { display: grid; gap: 20px; }
.comment { display: flex; gap: 12px; }
.cm-avatar { width: 38px; height: 38px; flex: none; }
.cm-main { flex: 1; min-width: 0; }
.cm-head { display: flex; align-items: center; gap: 10px; }
.cm-name { font-weight: 700; font-size: 14px; }
.cm-time { font-size: 12px; }
.cm-body {
  margin-top: 4px;
  font-size: 14.5px;
  line-height: 1.75;
  color: var(--ink-soft);
  word-break: break-word;
}
.cm-actions { margin-top: 4px; }
.link {
  border: none;
  background: none;
  color: var(--ink-mute);
  font-size: 12.5px;
  cursor: pointer;
  padding: 0;
}
.link:hover { color: var(--cinnabar); }

.children {
  margin-top: 16px;
  padding-left: 14px;
  border-left: 2px solid var(--line);
  display: grid;
  gap: 16px;
}
.child .cm-avatar { width: 32px; height: 32px; }

.reply-box { margin-top: 12px; }
.reply-actions {
  display: flex;
  justify-content: flex-end;
  gap: 10px;
  margin-top: 10px;
}

/* 发表评论 */
.comment-form {
  margin-top: 26px;
  padding-top: 22px;
  border-top: 1px dashed var(--line);
}
.form-actions {
  display: flex;
  justify-content: flex-end;
  margin-top: 12px;
}
</style>
