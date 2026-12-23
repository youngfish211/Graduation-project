<template>
  <div class="auth-page">
    <aside class="visual">
      <div class="visual-inner">
        <router-link to="/" class="brand">
          <span class="seal">文</span>
          <b>传统文化传承平台</b>
        </router-link>
        <h1>开 启 文 化 之 旅</h1>
        <p class="slogan">
          注册成为平台成员，收藏心之所属，<br />
          在非遗与文物之间，找到属于自己的文化坐标。
        </p>
        <div class="quote">
          <span class="q">“</span>
          <p>为往圣继绝学，为万世开太平。</p>
        </div>
      </div>
      <span class="ring a"></span>
      <span class="ring b"></span>
    </aside>

    <section class="form-side">
      <div class="form-box">
        <div class="head">
          <h2>创建账号</h2>
          <p class="muted">仅需几步，即可加入文化传承社区</p>
        </div>

        <el-form ref="formRef" :model="form" :rules="rules" size="large" @submit.prevent>
          <el-form-item prop="username">
            <el-input v-model="form.username" placeholder="用户名（3-50 位）" :prefix-icon="User" clearable />
          </el-form-item>
          <el-form-item prop="password">
            <el-input
              v-model="form.password"
              :type="showPwd ? 'text' : 'password'"
              placeholder="密码（6-32 位）"
              :prefix-icon="Lock"
            >
              <template #suffix>
                <el-icon class="pwd-eye" @click="showPwd = !showPwd">
                  <component :is="showPwd ? 'View' : 'Hide'" />
                </el-icon>
              </template>
            </el-input>
          </el-form-item>
          <el-form-item prop="confirm">
            <el-input
              v-model="form.confirm"
              type="password"
              placeholder="确认密码"
              :prefix-icon="Lock"
            />
          </el-form-item>
          <el-form-item prop="email">
            <el-input v-model="form.email" placeholder="电子邮箱" :prefix-icon="Message" clearable />
          </el-form-item>
          <el-form-item prop="phone">
            <el-input v-model="form.phone" placeholder="手机号码" :prefix-icon="Phone" clearable />
          </el-form-item>

          <el-form-item prop="agree" class="agree-item">
            <el-checkbox v-model="form.agree">
              我已阅读并同意
              <span class="link" @click.prevent="showTerms">《用户服务条款》</span>
              与
              <span class="link" @click.prevent="showPrivacy">《隐私政策》</span>
            </el-checkbox>
          </el-form-item>

          <el-button type="primary" class="submit" :loading="loading" @click="submit">
            注 册
          </el-button>
        </el-form>

        <div class="foot">
          已有账号？
          <router-link class="link strong" to="/login">返回登录</router-link>
        </div>
      </div>
    </section>
  </div>
</template>

<script setup>
import { ref, reactive } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage, ElMessageBox } from 'element-plus'
import { User, Lock, Message, Phone } from '@element-plus/icons-vue'
import { useUserStore } from '@/store/user'

const router = useRouter()
const userStore = useUserStore()

const formRef = ref()
const loading = ref(false)
const showPwd = ref(false)

const form = reactive({
  username: '',
  password: '',
  confirm: '',
  email: '',
  phone: '',
  agree: false
})

const validateConfirm = (rule, value, cb) => {
  if (value !== form.password) cb(new Error('两次输入的密码不一致'))
  else cb()
}

const rules = {
  username: [
    { required: true, message: '请输入用户名', trigger: 'blur' },
    { min: 3, max: 50, message: '用户名长度为 3-50 位', trigger: 'blur' }
  ],
  password: [
    { required: true, message: '请输入密码', trigger: 'blur' },
    { min: 6, max: 32, message: '密码长度为 6-32 位', trigger: 'blur' }
  ],
  confirm: [
    { required: true, message: '请再次输入密码', trigger: 'blur' },
    { validator: validateConfirm, trigger: 'blur' }
  ],
  email: [
    { required: true, message: '请输入邮箱', trigger: 'blur' },
    { type: 'email', message: '邮箱格式不正确', trigger: 'blur' }
  ],
  phone: [
    { required: true, message: '请输入手机号', trigger: 'blur' },
    { pattern: /^1[3-9]\d{9}$/, message: '手机号格式不正确', trigger: 'blur' }
  ],
  agree: [
    {
      validator: (r, v, cb) => (v ? cb() : cb(new Error('请先阅读并同意服务条款'))),
      trigger: 'change'
    }
  ]
}

function showTerms() {
  ElMessageBox.alert(
    '用户须遵守平台内容规范，尊重知识产权，不得发布违法违规信息。平台内容仅供学习研究与文化传播使用。',
    '用户服务条款',
    { confirmButtonText: '我知道了' }
  )
}
function showPrivacy() {
  ElMessageBox.alert(
    '平台仅采集实现推荐与个性化服务所必需的行为数据，并提供隐私设置入口。您可以随时关闭个性化推荐。',
    '隐私政策',
    { confirmButtonText: '我知道了' }
  )
}

async function submit() {
  await formRef.value.validate().catch(() => Promise.reject())
  loading.value = true
  try {
    const payload = {
      username: form.username.trim(),
      password: form.password,
      email: form.email.trim(),
      phone: form.phone.trim()
    }
    await userStore.register(payload)
    ElMessage.success('注册成功，正在为你登录…')
    try {
      await userStore.login({ username: payload.username, password: payload.password })
      router.replace('/')
    } catch (e) {
      router.replace('/login')
    }
  } catch (e) {
    // 异常提示由拦截器处理
  } finally {
    loading.value = false
  }
}
</script>

<style scoped>
.auth-page {
  min-height: 100vh;
  display: grid;
  grid-template-columns: 1.1fr 1fr;
}
.visual {
  position: relative;
  overflow: hidden;
  padding: 62px 60px;
  display: flex;
  align-items: center;
  color: #f4ece0;
  background:
    radial-gradient(circle at 20% 16%, rgba(47, 107, 88, 0.42), transparent 46%),
    radial-gradient(circle at 86% 84%, rgba(217, 185, 105, 0.26), transparent 44%),
    linear-gradient(150deg, #1e2723, #141a17 60%, #211d17);
}
.visual-inner { position: relative; z-index: 2; max-width: 520px; }
.brand { display: flex; align-items: center; gap: 12px; margin-bottom: 52px; }
.brand b { font-family: var(--font-serif); font-size: 19px; letter-spacing: 0.08em; }
.seal {
  width: 44px; height: 44px; border-radius: 11px;
  display: grid; place-items: center;
  font-family: var(--font-serif); font-size: 25px; font-weight: 700;
  color: #fff8ef;
  background: linear-gradient(140deg, var(--jade), #1d4a3c);
  box-shadow: 0 8px 22px rgba(47, 107, 88, 0.5);
}
.visual h1 { font-size: 40px; letter-spacing: 0.2em; color: #fff; line-height: 1.4; }
.slogan { margin-top: 22px; font-size: 15.5px; line-height: 2.1; color: rgba(244, 236, 224, 0.76); }
.quote {
  margin-top: 54px;
  padding: 22px 26px;
  border-left: 3px solid var(--gold);
  background: rgba(255, 255, 255, 0.05);
  border-radius: 0 14px 14px 0;
  position: relative;
}
.quote .q {
  position: absolute; top: -18px; left: 12px;
  font-family: var(--font-serif); font-size: 60px;
  color: rgba(217, 185, 105, 0.4);
}
.quote p { font-family: var(--font-serif); font-size: 17px; letter-spacing: 0.1em; color: #f4ece0; }
.ring { position: absolute; border-radius: 50%; border: 1px solid rgba(217, 185, 105, 0.16); }
.ring.a { width: 400px; height: 400px; right: -130px; bottom: -110px; }
.ring.b { width: 240px; height: 240px; right: 30px; bottom: 40px; border-style: dashed; }

.form-side { display: grid; place-items: center; padding: 40px; background: var(--paper); }
.form-box { width: 100%; max-width: 396px; }
.head { margin-bottom: 26px; }
.head h2 { font-size: 30px; letter-spacing: 0.06em; }
.head p { margin-top: 10px; font-size: 13.5px; }
.agree-item { margin-bottom: 20px; }
.agree-item :deep(.el-checkbox) { height: auto; white-space: normal; align-items: flex-start; }
.agree-item :deep(.el-checkbox__label) { line-height: 1.6; font-size: 13px; }
.submit { width: 100%; letter-spacing: 0.3em; height: 46px; }
.link { color: var(--cinnabar); cursor: pointer; font-size: 13.5px; }
.link.strong { font-weight: 600; }
.pwd-eye { cursor: pointer; color: var(--ink-mute); }
.foot { margin-top: 22px; text-align: center; font-size: 13.5px; color: var(--ink-mute); }
@media (max-width: 880px) {
  .auth-page { grid-template-columns: 1fr; }
  .visual { display: none; }
}
</style>
