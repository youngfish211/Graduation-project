<template>
  <div class="container">
    <LoadingBlock v-if="loading" />

    <template v-else>
      <EmptyState
        v-if="!event"
        icon="🎫"
        title="活动不存在或已下架"
        desc="换个活动看看吧"
      >
        <button class="btn btn-primary" @click="router.push('/event')">返回活动列表</button>
      </EmptyState>

      <template v-else>
        <div class="page-hero">
          <h1>{{ event.title }}</h1>
          <p class="sub">与同好现场相遇，共赴一场文化活动</p>
        </div>

        <!-- 顶部概览 -->
        <div class="card ev-head">
          <div class="ev-head-top">
            <h2 class="ev-title">{{ event.title }}</h2>
            <el-tag :type="dictTagType('eventStatus', event.status)" effect="dark">
              {{ dictText('eventStatus', event.status) }}
            </el-tag>
          </div>
          <div class="ev-head-info">
            <span class="hi">
              <el-icon><Clock /></el-icon>
              {{ formatDateTime(event.startAt) }} ~ {{ formatDateTime(event.endAt) }}
            </span>
            <span class="hi">
              <el-icon><Calendar /></el-icon>报名截止 {{ formatDateTime(event.registrationDeadline) }}
            </span>
            <span class="hi">
              <el-icon><Location /></el-icon>{{ event.address || '地点待定' }}
            </span>
          </div>
          <div class="stat-row ev-stats">
            <div class="stat">
              <div class="n">{{ event.capacity ?? '—' }}</div>
              <div class="l">名额</div>
            </div>
            <div class="stat">
              <div class="n">{{ regCount }}</div>
              <div class="l">已报名</div>
            </div>
          </div>
          <router-link
            v-if="event.longitude && event.latitude"
            class="btn btn-ghost map-link"
            to="/map"
          >
            <el-icon><MapLocation /></el-icon>查看文化地图
          </router-link>
        </div>

        <!-- 活动介绍 -->
        <div class="panel">
          <div class="panel-title">活动介绍</div>
          <div class="prose">{{ event.intro || '暂无活动介绍' }}</div>
        </div>

        <!-- 活动信息 -->
        <div class="panel">
          <div class="panel-title">活动信息</div>
          <div class="info-list">
            <div class="row"><span class="k">主题</span><span class="v">{{ event.title }}</span></div>
            <div class="row"><span class="k">类别</span><span class="v">{{ categoryName }}</span></div>
            <div class="row">
              <span class="k">时间</span>
              <span class="v">{{ formatDateTime(event.startAt) }} ~ {{ formatDateTime(event.endAt) }}</span>
            </div>
            <div class="row"><span class="k">地点</span><span class="v">{{ event.address || '待定' }}</span></div>
            <div class="row"><span class="k">名额</span><span class="v">{{ event.capacity ?? '不限' }}</span></div>
            <div class="row">
              <span class="k">报名截止</span>
              <span class="v">{{ formatDateTime(event.registrationDeadline) }}</span>
            </div>
            <div class="row"><span class="k">主办方</span><span class="v">{{ event.organizer || '平台主办' }}</span></div>
          </div>
        </div>

        <!-- 报名 -->
        <div class="panel">
          <div class="panel-title">活动报名</div>

          <div v-if="myRegistration" class="registered">
            <div class="reg-state">
              <el-tag type="success" effect="dark">已报名</el-tag>
              <span class="muted">联系人：{{ myRegistration.contactName }} · {{ myRegistration.contactPhone }}</span>
            </div>
            <button class="btn btn-ghost" type="button" @click="cancelRegister">取消报名</button>
          </div>

          <template v-else>
            <div v-if="deadlinePassed" class="deadline-tip">
              <el-icon><WarningFilled /></el-icon>报名已截止，无法报名
            </div>
            <el-form ref="formRef" :model="form" :rules="rules" label-width="84px" class="reg-form">
              <el-form-item label="联系人" prop="contactName">
                <el-input v-model="form.contactName" placeholder="请输入联系人姓名" maxlength="20" />
              </el-form-item>
              <el-form-item label="联系电话" prop="contactPhone">
                <el-input v-model="form.contactPhone" placeholder="请输入手机号" maxlength="11" />
              </el-form-item>
              <el-form-item>
                <button
                  class="btn btn-primary"
                  type="button"
                  :disabled="deadlinePassed || submitting"
                  @click="submitRegister"
                >立即报名</button>
              </el-form-item>
            </el-form>
          </template>
        </div>

        <!-- 活动评价 -->
        <div class="panel">
          <div class="panel-title">活动评价</div>

          <EmptyState
            v-if="!reviews.length"
            icon="⭐"
            title="暂无评价"
            desc="参与后欢迎留下你的评价"
          />

          <div v-else class="review-list">
            <div v-for="r in reviews" :key="r.id" class="review">
              <div class="rv-head">
                <span class="rv-name">{{ nickName(r.userId) }}</span>
                <el-rate :model-value="Number(r.rating) || 0" disabled size="small" />
                <span class="muted rv-time">{{ fromNow(reviewTime(r)) }}</span>
              </div>
              <div class="rv-body">{{ r.content }}</div>
            </div>
          </div>

          <div class="review-form">
            <div class="rf-row">
              <span class="rf-label">我的评分</span>
              <el-rate v-model="reviewForm.rating" />
            </div>
            <el-input
              v-model="reviewForm.content"
              type="textarea"
              :rows="3"
              maxlength="300"
              show-word-limit
              resize="none"
              placeholder="分享你对本次活动的感受…"
            />
            <div class="rf-actions">
              <button class="btn btn-primary" type="button" @click="submitReview">提交评价</button>
            </div>
          </div>
        </div>
      </template>
    </template>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { Location, Clock, Calendar, MapLocation, WarningFilled } from '@element-plus/icons-vue'
import EmptyState from '@/components/EmptyState.vue'
import LoadingBlock from '@/components/LoadingBlock.vue'
import { API, fetchById, pageSafe, allSafe, bySafe, createOne, removeOne, updateOne } from '@/api'
import { formatDateTime, fromNow } from '@/utils/format'
import { dictText, dictTagType } from '@/config/dicts'
import { useUserStore } from '@/store/user'

const route = useRoute()
const router = useRouter()
const userStore = useUserStore()

const eventId = route.params.id
const loading = ref(true)
const event = ref(null)
const categories = ref([])
const regCount = ref(0)
const myRegs = ref([])
const reviews = ref([])
const submitting = ref(false)

const formRef = ref()
const form = ref({ contactName: '', contactPhone: '' })
const reviewForm = ref({ rating: 0, content: '' })

const rules = {
  contactName: [{ required: true, message: '请输入联系人姓名', trigger: 'blur' }],
  contactPhone: [
    { required: true, message: '请输入联系电话', trigger: 'blur' },
    { pattern: /^1[3-9]\d{9}$/, message: '请输入有效的手机号', trigger: 'blur' }
  ]
}

const NICKNAMES = ['文脉拾遗', '墨客', '青瓷小生', '山间访古', '节气收藏家', '匠人学徒', '听风者', '古韵新声']
function nickName(userId) {
  const n = Number(userId)
  if (!n || Number.isNaN(n)) return '文化爱好者'
  return NICKNAMES[(n - 1 + NICKNAMES.length) % NICKNAMES.length]
}

function reviewTime(r) {
  return r.createdAt || r.created_at || ''
}

const categoryName = computed(() => {
  if (!event.value) return '—'
  const c = categories.value.find((x) => x.id === event.value.categoryId)
  return c ? c.name : '—'
})

const myRegistration = computed(() =>
  myRegs.value.find((r) => String(r.eventId) === String(eventId) && r.status !== 0)
)

const deadlinePassed = computed(() => {
  const d = event.value && event.value.registrationDeadline
  if (!d) return false
  const t = new Date(String(d).replace(' ', 'T')).getTime()
  if (isNaN(t)) return false
  return t < Date.now()
})

async function loadEvent() {
  try {
    event.value = await fetchById(API.culturalEvent, eventId)
  } catch (e) {
    event.value = null
  }
}

async function loadCategories() {
  categories.value = await allSafe(API.cultureCategory)
}

async function loadRegCount() {
  const { total } = await pageSafe(API.eventRegistration, { current: 1, size: 1, eventId })
  regCount.value = total || 0
}

async function loadMyRegs() {
  if (!userStore.isLogin) {
    myRegs.value = []
    return
  }
  myRegs.value = await bySafe(API.eventRegistration, 'list-by-user-id', { userId: userStore.userId })
}

async function loadReviews() {
  reviews.value = await bySafe(API.eventReview, 'list-by-event-id', { eventId })
}

async function loadAll() {
  loading.value = true
  try {
    await loadEvent()
    if (event.value) {
      await Promise.all([loadCategories(), loadRegCount(), loadMyRegs(), loadReviews()])
    }
  } finally {
    loading.value = false
  }
}

async function submitRegister() {
  if (!userStore.isLogin) {
    ElMessage.warning('请先登录后再报名')
    router.push('/login')
    return
  }
  if (deadlinePassed.value) {
    ElMessage.warning('报名已截止')
    return
  }
  if (!formRef.value) return
  const valid = await formRef.value.validate().catch(() => false)
  if (!valid) return
  submitting.value = true
  try {
    await createOne(API.eventRegistration, {
      eventId,
      userId: userStore.userId,
      contactName: form.value.contactName,
      contactPhone: form.value.contactPhone,
      status: 1,
      registeredAt: new Date().toISOString().slice(0, 19).replace('T', ' ')
    })
    ElMessage.success('报名成功')
    await Promise.all([loadMyRegs(), loadRegCount()])
  } catch (e) {
    // 失败提示交由 http 拦截器处理
  } finally {
    submitting.value = false
  }
}

async function cancelRegister() {
  const record = myRegistration.value
  if (!record) return
  try {
    try {
      await removeOne(API.eventRegistration, record.id)
    } catch (e) {
      await updateOne(API.eventRegistration, { ...record, status: 0 })
    }
    ElMessage.success('已取消报名')
    await Promise.all([loadMyRegs(), loadRegCount()])
  } catch (e) {
    // 失败提示交由 http 拦截器处理
  }
}

async function submitReview() {
  if (!userStore.isLogin) {
    ElMessage.warning('请先登录后再评价')
    router.push('/login')
    return
  }
  if (!reviewForm.value.rating) {
    ElMessage.warning('请先选择评分')
    return
  }
  try {
    await createOne(API.eventReview, {
      eventId,
      userId: userStore.userId,
      rating: reviewForm.value.rating,
      content: reviewForm.value.content
    })
    ElMessage.success('评价成功')
    reviewForm.value = { rating: 0, content: '' }
    await loadReviews()
  } catch (e) {
    // 失败提示交由 http 拦截器处理
  }
}

onMounted(loadAll)
</script>

<style scoped>
.ev-head { padding: 26px 30px; }
.ev-head-top {
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 14px;
}
.ev-title { font-size: 24px; }
.ev-head-info {
  display: flex;
  flex-wrap: wrap;
  gap: 14px 28px;
  margin-top: 16px;
  color: var(--ink-soft);
  font-size: 14px;
}
.hi { display: inline-flex; align-items: center; gap: 6px; }
.ev-stats { margin-top: 22px; }
.map-link { margin-top: 20px; }

.panel { margin-top: 22px; }

/* 报名 */
.registered {
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 14px;
  flex-wrap: wrap;
}
.reg-state { display: flex; align-items: center; gap: 12px; font-size: 14px; }
.deadline-tip {
  display: inline-flex;
  align-items: center;
  gap: 6px;
  color: var(--cinnabar);
  font-size: 14px;
  margin-bottom: 16px;
}
.reg-form { max-width: 460px; }

/* 评价 */
.review-list { display: grid; gap: 18px; }
.review {
  padding-bottom: 16px;
  border-bottom: 1px dashed var(--line);
}
.review:last-child { border-bottom: none; padding-bottom: 0; }
.rv-head { display: flex; align-items: center; gap: 12px; }
.rv-name { font-weight: 700; font-size: 14px; }
.rv-time { font-size: 12px; margin-left: auto; }
.rv-body {
  margin-top: 6px;
  font-size: 14.5px;
  line-height: 1.75;
  color: var(--ink-soft);
}

.review-form {
  margin-top: 24px;
  padding-top: 22px;
  border-top: 1px dashed var(--line);
}
.rf-row { display: flex; align-items: center; gap: 12px; margin-bottom: 16px; }
.rf-label { font-size: 14px; color: var(--ink-soft); }
.rf-actions { display: flex; justify-content: flex-end; margin-top: 12px; }
</style>
