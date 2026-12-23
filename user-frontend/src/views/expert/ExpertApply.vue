<template>
  <div class="container">
    <div class="page-hero">
      <h1>专家入驻</h1>
      <p class="sub">成为文化传承的共建者</p>
    </div>

    <!-- 权益展示 -->
    <div class="grid grid-4 benefit-row">
      <div v-for="b in benefits" :key="b.title" class="card benefit">
        <div class="benefit-ic">{{ b.icon }}</div>
        <div class="benefit-title">{{ b.title }}</div>
        <p class="muted">{{ b.desc }}</p>
      </div>
    </div>

    <!-- 申请表单 -->
    <div class="panel">
      <div class="panel-title">入驻申请</div>
      <el-form ref="formRef" :model="form" :rules="rules" label-width="120px" class="apply-form">
        <el-form-item label="真实姓名" prop="realName">
          <el-input v-model="form.realName" maxlength="30" placeholder="请输入真实姓名" />
        </el-form-item>
        <el-form-item label="手机号" prop="phone">
          <el-input v-model="form.phone" maxlength="11" placeholder="请输入手机号" />
        </el-form-item>
        <el-form-item label="邮箱" prop="email">
          <el-input v-model="form.email" placeholder="请输入邮箱" />
        </el-form-item>
        <el-form-item label="专业领域" prop="fieldId">
          <el-select v-model="form.fieldId" placeholder="请选择专业领域" style="width: 100%">
            <el-option v-for="c in categories" :key="c.id" :label="c.name" :value="c.id" />
          </el-select>
        </el-form-item>
        <el-form-item label="专业能力说明" prop="expertiseDesc">
          <el-input
            v-model="form.expertiseDesc"
            type="textarea"
            :rows="5"
            maxlength="500"
            show-word-limit
            placeholder="请介绍您的专业背景、研究成果或传承经历（不超过 500 字）"
          />
        </el-form-item>
        <el-form-item label="证明材料上传">
          <el-upload
            drag
            multiple
            :auto-upload="false"
            :limit="5"
            accept=".pdf,.doc,.docx,.jpg,.jpeg,.png"
            :file-list="fileList"
            :on-change="onFileChange"
            :on-remove="onFileRemove"
          >
            <el-icon class="el-icon--upload"><UploadFilled /></el-icon>
            <div class="el-upload__text">将文件拖到此处，或<em>点击上传</em></div>
            <template #tip>
              <div class="el-upload__tip">
                支持 PDF / Word / 图片，最多 5 个。证明文件仅记录元数据，不会实际上传文件内容。
              </div>
            </template>
          </el-upload>
        </el-form-item>
        <el-form-item>
          <button class="btn btn-primary" :disabled="submitting" @click.prevent="submit">提交申请</button>
        </el-form-item>
      </el-form>
    </div>

    <!-- 我的申请状态 -->
    <div class="panel">
      <div class="panel-title">我的申请状态</div>
      <LoadingBlock v-if="loadingApps" />
      <EmptyState
        v-else-if="!myApps.length"
        icon="📄"
        title="暂无申请记录"
        desc="提交申请后可在上方查看审核进度"
      />
      <div v-else class="app-list">
        <div v-for="a in myApps" :key="a.id" class="app-row card">
          <div class="app-top">
            <b>{{ a.realName }}</b>
            <el-tag :type="dictTagType('expertApplicationStatus', a.status)" effect="plain" size="small">
              {{ dictText('expertApplicationStatus', a.status) }}
            </el-tag>
          </div>
          <div class="app-line"><span class="k">专业领域</span>{{ fieldName(a.fieldId) }}</div>
          <div class="app-line"><span class="k">能力说明</span><span class="clamp-2">{{ a.expertiseDesc }}</span></div>
          <div v-if="a.reviewComment" class="app-review">审核意见：{{ a.reviewComment }}</div>
          <div class="app-time muted">
            提交于 {{ fromNow(a.createdAt) }}
            <template v-if="a.reviewedAt"> · 审核于 {{ formatDateTime(a.reviewedAt) }}</template>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { UploadFilled } from '@element-plus/icons-vue'
import LoadingBlock from '@/components/LoadingBlock.vue'
import EmptyState from '@/components/EmptyState.vue'
import { API, allSafe, pageSafe, createOne } from '@/api'
import { useUserStore } from '@/store/user'
import { dictText, dictTagType } from '@/config/dicts'
import { fromNow, formatDateTime } from '@/utils/format'

const router = useRouter()
const userStore = useUserStore()

// 纯装饰性权益文案
const benefits = [
  { icon: '🏅', title: '专家认证', desc: '通过审核后可获得平台认证标识，彰显专业身份' },
  { icon: '✍️', title: '内容共建', desc: '参与文化知识库的内容创作与校对，共建优质内容' },
  { icon: '📣', title: '文化传播', desc: '优先参与线上讲座、非遗推广等文化传播活动' },
  { icon: '🏪', title: '匠人 / 商家通道', desc: '认证匠人与商家可申请开通专区与文创经营通道' }
]

const categories = ref([])
const fileList = ref([])
const submitting = ref(false)

const myApps = ref([])
const loadingApps = ref(false)

const formRef = ref()
const form = reactive({
  realName: '',
  phone: '',
  email: '',
  fieldId: null,
  expertiseDesc: ''
})

const rules = {
  realName: [{ required: true, message: '请输入真实姓名', trigger: 'blur' }],
  phone: [
    { required: true, message: '请输入手机号', trigger: 'blur' },
    { pattern: /^1[3-9]\d{9}$/, message: '请输入正确的手机号', trigger: 'blur' }
  ],
  email: [
    { required: true, message: '请输入邮箱', trigger: 'blur' },
    { type: 'email', message: '请输入正确的邮箱地址', trigger: 'blur' }
  ],
  fieldId: [{ required: true, message: '请选择专业领域', trigger: 'change' }],
  expertiseDesc: [{ required: true, message: '请填写专业能力说明', trigger: 'blur' }]
}

function fieldName(fieldId) {
  const hit = categories.value.find((c) => c.id === fieldId)
  return hit ? hit.name : '—'
}

function onFileChange(file, list) {
  fileList.value = list
}
function onFileRemove(file, list) {
  fileList.value = list
}

async function loadCategories() {
  const cats = await allSafe(API.cultureCategory)
  categories.value = cats.filter((c) => c && c.name)
}

async function loadMyApps() {
  if (!userStore.isLogin) {
    myApps.value = []
    loadingApps.value = false
    return
  }
  loadingApps.value = true
  try {
    const { records } = await pageSafe(API.expertApplication, {
      current: 1,
      size: 5,
      userId: userStore.userId
    })
    myApps.value = records
  } finally {
    loadingApps.value = false
  }
}

async function submit() {
  if (!userStore.isLogin) {
    ElMessage.warning('请先登录后再提交申请')
    router.push('/login')
    return
  }
  try {
    await formRef.value.validate()
  } catch (e) {
    return
  }
  submitting.value = true
  try {
    const res = await createOne(API.expertApplication, {
      userId: userStore.userId,
      realName: form.realName,
      phone: form.phone,
      email: form.email,
      fieldId: form.fieldId,
      expertiseDesc: form.expertiseDesc,
      status: 0
    })
    // 证明材料仅记录文件名等元数据（fileId 无真实文件故传 0）
    const applicationId = res && (res.id || res.applicationId) ? res.id || res.applicationId : null
    if (applicationId && fileList.value.length) {
      for (const f of fileList.value) {
        try {
          await createOne(API.expertApplicationFile, {
            applicationId,
            fileId: 0,
            fileType: f.name
          })
        } catch (e) {
          // 单个文件记录失败不影响主流程
        }
      }
    }
    ElMessage.success('申请已提交，请等待审核')
    formRef.value.resetFields()
    fileList.value = []
    await loadMyApps()
  } catch (e) {
    // 失败提示交由 http 拦截器处理
  } finally {
    submitting.value = false
  }
}

onMounted(() => {
  loadCategories()
  loadMyApps()
})
</script>

<style scoped>
.benefit-row { margin-bottom: 26px; }
.benefit {
  padding: 24px 22px;
  text-align: center;
}
.benefit-ic { font-size: 30px; }
.benefit-title {
  margin-top: 12px;
  font-family: var(--font-serif);
  font-size: 16.5px;
  font-weight: 700;
}
.benefit p { margin-top: 8px; font-size: 13px; line-height: 1.7; }

.apply-form { max-width: 720px; }

.app-list { display: grid; gap: 14px; }
.app-row { padding: 18px 22px; }
.app-top {
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 12px;
}
.app-top b { font-size: 15.5px; }
.app-line {
  margin-top: 10px;
  display: flex;
  gap: 12px;
  font-size: 13.5px;
  color: var(--ink-soft);
}
.app-line .k { color: var(--ink-mute); flex-shrink: 0; min-width: 64px; }
.app-review {
  margin-top: 10px;
  padding: 10px 14px;
  border-radius: var(--radius-sm);
  background: var(--paper-3);
  font-size: 13.5px;
  color: var(--cinnabar);
}
.app-time { margin-top: 12px; font-size: 12.5px; }
</style>
