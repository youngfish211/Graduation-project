<template>
  <div class="container">
    <LoadingBlock v-if="loading" />
    <template v-else>
      <EmptyState v-if="!question" icon="❓" title="问题不存在或已删除" desc="换个问题看看吧">
        <router-link to="/expert" class="btn btn-primary">返回专家交流</router-link>
      </EmptyState>

      <template v-else>
        <!-- 问题头部 -->
        <div class="panel q-head">
          <h1 class="q-title"><span class="q-mark">问</span>{{ question.title }}</h1>
          <div class="q-meta">
            <span><el-icon><User /></el-icon>{{ userName(question.userId) }}</span>
            <span><el-icon><Clock /></el-icon>{{ fromNow(question.createdAt) }}</span>
            <span v-if="categoryName"><el-icon><CollectionTag /></el-icon>{{ categoryName }}</span>
            <span><el-icon><View /></el-icon>{{ question.viewCount || 0 }} 次浏览</span>
            <el-tag :type="question.status === 1 ? 'success' : 'warning'" effect="plain" size="small">
              {{ question.status === 1 ? '已解决' : '待回答' }}
            </el-tag>
          </div>
          <div class="prose q-body">{{ question.content }}</div>
        </div>

        <!-- 回答区 -->
        <div class="panel">
          <div class="panel-title">全部回答（{{ answers.length }}）</div>
          <EmptyState v-if="!answers.length" icon="💬" title="还没有回答" desc="来写下第一条回答吧" />
          <div v-else class="ans-list">
            <div v-for="a in answers" :key="a.id" class="ans-item">
              <CoverImage
                round
                class="ans-avatar"
                :seed="String(a.userId || a.id)"
                :label="isExpert(a) ? '专家' : '答'"
              />
              <div class="ans-body">
                <div class="ans-top">
                  <b>{{ isExpert(a) ? '认证专家' : '文化爱好者' }}</b>
                  <span v-if="isExpert(a)" class="pill pill-gold">专家</span>
                  <span class="muted">{{ fromNow(a.createdAt) }}</span>
                </div>
                <div class="prose ans-content">{{ a.content }}</div>

                <div class="ans-acts">
                  <button class="ans-act" @click="likeAnswer(a)">
                    <el-icon><Star /></el-icon> 点赞 {{ a.likeCount || 0 }}
                  </button>
                  <button class="ans-act" @click="toggleComment(a.id)">
                    <el-icon><ChatDotRound /></el-icon> 评论
                  </button>
                </div>

                <!-- 评论列表 -->
                <div v-if="comments[a.id] && comments[a.id].length" class="cmt-list">
                  <div
                    v-for="c in comments[a.id]"
                    :key="c.id"
                    class="cmt-item"
                    :class="{ child: c.parentId }"
                  >
                    <div class="cmt-top">
                      <b>{{ userName(c.userId) }}</b>
                      <span class="muted">{{ fromNow(c.createdAt) }}</span>
                    </div>
                    <p>{{ c.content }}</p>
                  </div>
                </div>

                <!-- 评论输入 -->
                <div v-if="openComment === a.id" class="cmt-form">
                  <el-input
                    v-model="commentText[a.id]"
                    type="textarea"
                    :rows="2"
                    maxlength="300"
                    placeholder="写下你的评论…"
                  />
                  <div class="cmt-form-foot">
                    <button class="btn btn-primary btn-sm" @click="submitComment(a)">提交评论</button>
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>

        <!-- 我来回答 -->
        <div class="panel">
          <div class="panel-title">我来回答</div>
          <el-input
            v-model="answerText"
            type="textarea"
            :rows="5"
            maxlength="2000"
            show-word-limit
            placeholder="分享你的知识与见解，帮助提问者解答疑问…"
          />
          <div class="ans-form-foot">
            <button class="btn btn-primary" :disabled="answering" @click="submitAnswer">提交回答</button>
          </div>
        </div>
      </template>
    </template>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { User, Clock, View, CollectionTag, Star, ChatDotRound } from '@element-plus/icons-vue'
import CoverImage from '@/components/CoverImage.vue'
import LoadingBlock from '@/components/LoadingBlock.vue'
import EmptyState from '@/components/EmptyState.vue'
import { API, fetchById, updateOne, createOne, bySafe, allSafe } from '@/api'
import { useUserStore } from '@/store/user'
import { fromNow } from '@/utils/format'

const route = useRoute()
const router = useRouter()
const userStore = useUserStore()

const id = Number(route.params.id)
const categoryName = ref('')

const question = ref(null)
const loading = ref(true)

const answers = ref([])
const comments = reactive({})
const commentText = reactive({})
const openComment = ref(null)

const answerText = ref('')
const answering = ref(false)

const NICKNAMES = ['文心雕龙', '拾遗君', '非遗小筑', '观物志', '匠作手记', '青瓷旧梦', '南山隐士', '纸上春秋']
function userName(userId) {
  if (userId === null || userId === undefined) return '文化爱好者'
  return NICKNAMES[Number(userId) % NICKNAMES.length] || '文化爱好者'
}

function isExpert(a) {
  return a.isExpertAnswer === 1 || a.isExpertAnswer === true
}

async function loadQuestion() {
  try {
    const data = await fetchById(API.question, id)
    question.value = data || null
  } catch (e) {
    question.value = null
  }
  loading.value = false
}

async function incView(q) {
  try {
    await updateOne(API.question, { ...q, viewCount: (Number(q.viewCount) || 0) + 1 })
  } catch (e) {
    // 浏览量累加失败可忽略
  }
}

async function loadCategoryName(categoryId) {
  if (!categoryId) return
  const cats = await allSafe(API.cultureCategory)
  const hit = cats.find((c) => c.id === categoryId)
  categoryName.value = hit ? hit.name : ''
}

async function loadAnswers() {
  const list = await bySafe(API.answer, 'list-by-question-id', { questionId: id })
  list.sort((x, y) => (isExpert(y) ? 1 : 0) - (isExpert(x) ? 1 : 0))
  answers.value = list
  list.forEach((a) => loadComments(a.id))
}

async function loadComments(answerId) {
  comments[answerId] = await bySafe(API.answerComment, 'list-by-answer-id', { answerId })
}

function requireLogin() {
  if (userStore.isLogin) return true
  ElMessage.warning('请先登录')
  router.push('/login')
  return false
}

async function likeAnswer(a) {
  if (!requireLogin()) return
  try {
    const next = (Number(a.likeCount) || 0) + 1
    await updateOne(API.answer, { ...a, likeCount: next })
    a.likeCount = next
    ElMessage.success('已点赞')
  } catch (e) {
    // 失败忽略
  }
}

function toggleComment(answerId) {
  openComment.value = openComment.value === answerId ? null : answerId
}

async function submitComment(a) {
  if (!requireLogin()) return
  const content = (commentText[a.id] || '').trim()
  if (!content) {
    ElMessage.warning('请输入评论内容')
    return
  }
  try {
    await createOne(API.answerComment, {
      answerId: a.id,
      userId: userStore.userId,
      content,
      status: 0
    })
    commentText[a.id] = ''
    openComment.value = null
    await loadComments(a.id)
    ElMessage.success('评论成功')
  } catch (e) {
    // 失败交由 http 拦截器提示
  }
}

async function submitAnswer() {
  if (!requireLogin()) return
  const content = answerText.value.trim()
  if (!content) {
    ElMessage.warning('请输入回答内容')
    return
  }
  answering.value = true
  try {
    await createOne(API.answer, {
      questionId: id,
      userId: userStore.userId,
      content,
      isExpertAnswer: 0,
      likeCount: 0,
      status: 0
    })
    answerText.value = ''
    await loadAnswers()
    ElMessage.success('回答已发布')
  } catch (e) {
    // 失败交由 http 拦截器提示
  } finally {
    answering.value = false
  }
}

onMounted(async () => {
  await loadQuestion()
  if (question.value) {
    incView(question.value)
    loadCategoryName(question.value.categoryId)
    await loadAnswers()
  }
})
</script>

<style scoped>
.q-head { margin-bottom: 22px; }
.q-title {
  font-family: var(--font-serif);
  font-size: 24px;
  font-weight: 700;
  line-height: 1.5;
  display: flex;
  gap: 12px;
}
.q-mark {
  flex-shrink: 0;
  width: 30px;
  height: 30px;
  border-radius: 7px;
  display: grid;
  place-items: center;
  font-size: 15px;
  color: #fff;
  background: var(--cinnabar);
  margin-top: 4px;
}
.q-meta {
  margin-top: 16px;
  display: flex;
  align-items: center;
  gap: 20px;
  flex-wrap: wrap;
  font-size: 13px;
  color: var(--ink-mute);
}
.q-meta span { display: inline-flex; align-items: center; gap: 5px; }
.q-body { margin-top: 18px; }

.ans-list { display: grid; gap: 22px; }
.ans-item {
  display: flex;
  gap: 16px;
  padding-bottom: 22px;
  border-bottom: 1px dashed var(--line);
}
.ans-item:last-child { border-bottom: none; padding-bottom: 0; }
.ans-avatar { width: 46px; height: 46px; flex-shrink: 0; }
.ans-body { flex: 1; min-width: 0; }
.ans-top {
  display: flex;
  align-items: center;
  gap: 10px;
  flex-wrap: wrap;
}
.ans-top b { font-size: 14.5px; }
.ans-top .muted { font-size: 12px; }
.ans-content { margin-top: 10px; }
.ans-acts {
  margin-top: 12px;
  display: flex;
  gap: 22px;
}
.ans-act {
  display: inline-flex;
  align-items: center;
  gap: 5px;
  border: none;
  background: none;
  padding: 0;
  cursor: pointer;
  color: var(--ink-mute);
  font-size: 13px;
  transition: color 0.2s;
}
.ans-act:hover { color: var(--cinnabar); }

.cmt-list {
  margin-top: 14px;
  padding: 12px 16px;
  border-radius: var(--radius);
  background: var(--paper-3);
  display: grid;
  gap: 10px;
}
.cmt-item.child { margin-left: 26px; }
.cmt-top { display: flex; align-items: center; gap: 10px; }
.cmt-top b { font-size: 13px; }
.cmt-top .muted { font-size: 12px; }
.cmt-item p { margin-top: 4px; font-size: 13.5px; color: var(--ink-soft); line-height: 1.7; }
.cmt-form { margin-top: 14px; }
.cmt-form-foot { margin-top: 10px; text-align: right; }
.cmt-form-foot .btn { padding: 0 20px; height: 34px; font-size: 13.5px; }

.ans-form-foot { margin-top: 16px; text-align: right; }
</style>
