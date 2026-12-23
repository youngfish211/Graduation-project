<template>
  <div class="auth-page">
    <!-- 左侧意象 -->
    <aside class="visual">
      <div class="visual-inner">
        <router-link to="/" class="brand">
          <span class="seal">文</span>
          <b>传统文化传承平台</b>
        </router-link>
        <h1>守 护 城 市 文 脉</h1>
        <p class="slogan">
          一纸丹青，一缕窑火，一段匠心。<br />
          登录平台，与千年文化相遇、相知、相传。
        </p>
        <ul class="points">
          <li v-for="p in points" :key="p.t">
            <span class="ic">{{ p.i }}</span>
            <div>
              <b>{{ p.t }}</b>
              <i>{{ p.d }}</i>
            </div>
          </li>
        </ul>
      </div>
      <span class="ring a"></span>
      <span class="ring b"></span>
    </aside>

    <!-- 右侧表单 -->
    <section class="form-side">
      <div class="form-box">
        <div class="head">
          <h2>欢迎回来</h2>
          <p class="muted">登录后即可收藏文化、参与活动、选购文创</p>
        </div>

        <el-form ref="formRef" :model="form" :rules="rules" size="large" @submit.prevent>
          <el-form-item prop="username">
            <el-input v-model="form.username" placeholder="用户名 / 邮箱" :prefix-icon="User" clearable />
          </el-form-item>
          <el-form-item prop="password">
            <el-input
              v-model="form.password"
              :type="showPwd ? 'text' : 'password'"
              placeholder="密码"
              :prefix-icon="Lock"
              @keyup.enter="submit"
            >
              <template #suffix>
                <el-icon class="pwd-eye" @click="showPwd = !showPwd">
                  <component :is="showPwd ? 'View' : 'Hide'" />
                </el-icon>
              </template>
            </el-input>
          </el-form-item>

          <div class="row-between">
            <el-checkbox v-model="remember">记住我</el-checkbox>
            <span class="link" @click="tip">忘记密码？</span>
          </div>

          <el-button type="primary" class="submit" :loading="loading" @click="submit">
            登 录
          </el-button>
        </el-form>

        <div class="foot">
          还没有账号？
          <router-link class="link strong" to="/register">立即注册</router-link>
        </div>
      </div>
    </section>
  </div>
</template>

<script setup>
import { ref, reactive } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { User, Lock } from '@element-plus/icons-vue'
import { useUserStore } from '@/store/user'

const route = useRoute()
const router = useRouter()
const userStore = useUserStore()

const formRef = ref()
const loading = ref(false)
const showPwd = ref(false)
const remember = ref(true)

const form = reactive({ username: '', password: '' })

const rules = {
  username: [{ required: true, message: '请输入用户名或邮箱', trigger: 'blur' }],
  password: [
    { required: true, message: '请输入密码', trigger: 'blur' },
    { min: 6, max: 32, message: '密码长度为 6-32 位', trigger: 'blur' }
  ]
}

const points = [
  { i: '📜', t: '文化目录', d: '系统梳理地方文脉知识' },
  { i: '🏛️', t: '数字展馆', d: '线上展览与文物细读' },
  { i: '🛍️', t: '文创商城', d: '非遗好物与匠人作品' }
]

function tip() {
  ElMessage.info('请联系平台管理员重置密码')
}

async function submit() {
  await formRef.value.validate().catch(() => Promise.reject())
  loading.value = true
  try {
    await userStore.login({ username: form.username.trim(), password: form.password })
    ElMessage.success('登录成功')
    const redirect = route.query.redirect ? String(route.query.redirect) : '/'
    router.replace(redirect)
  } catch (e) {
    // 异常提示已由 http 拦截器统一处理
  } finally {
    loading.value = false
  }
}
</script>

<style scoped>
.auth-page {
  min-height: 100vh;
  display: grid;
  grid-template-columns: 1.15fr 1fr;
}
.visual {
  position: relative;
  overflow: hidden;
  padding: 62px 60px;
  display: flex;
  align-items: center;
  color: #f4ece0;
  background:
    radial-gradient(circle at 78% 18%, rgba(217, 185, 105, 0.30), transparent 46%),
    radial-gradient(circle at 12% 88%, rgba(192, 57, 43, 0.34), transparent 44%),
    linear-gradient(150deg, #2a231c, #171310 62%, #241d17);
}
.visual-inner { position: relative; z-index: 2; max-width: 520px; }
.brand {
  display: flex;
  align-items: center;
  gap: 12px;
  margin-bottom: 52px;
}
.brand b {
  font-family: var(--font-serif);
  font-size: 19px;
  letter-spacing: 0.08em;
}
.seal {
  width: 44px; height: 44px;
  border-radius: 11px;
  display: grid; place-items: center;
  font-family: var(--font-serif);
  font-size: 25px; font-weight: 700;
  color: #fff8ef;
  background: linear-gradient(140deg, var(--cinnabar-2), #7d2019);
  box-shadow: 0 8px 22px rgba(158, 43, 33, 0.5);
}
.visual h1 {
  font-size: 40px;
  letter-spacing: 0.22em;
  color: #fff;
  line-height: 1.4;
}
.slogan {
  margin-top: 22px;
  font-size: 15.5px;
  line-height: 2.1;
  color: rgba(244, 236, 224, 0.76);
}
.points {
  margin-top: 46px;
  display: grid;
  gap: 18px;
}
.points li {
  display: flex;
  align-items: center;
  gap: 16px;
}
.points .ic {
  width: 46px; height: 46px;
  border-radius: 12px;
  display: grid; place-items: center;
  font-size: 21px;
  background: rgba(255, 255, 255, 0.07);
  border: 1px solid rgba(217, 185, 105, 0.3);
}
.points b {
  display: block;
  font-size: 15px;
  font-family: var(--font-serif);
  letter-spacing: 0.06em;
}
.points i {
  font-style: normal;
  font-size: 12.5px;
  color: rgba(244, 236, 224, 0.6);
}
.ring {
  position: absolute;
  border-radius: 50%;
  border: 1px solid rgba(217, 185, 105, 0.18);
}
.ring.a { width: 420px; height: 420px; right: -120px; bottom: -120px; }
.ring.b { width: 260px; height: 260px; right: 40px; bottom: 30px; border-style: dashed; }

.form-side {
  display: grid;
  place-items: center;
  padding: 40px;
  background: var(--paper);
}
.form-box { width: 100%; max-width: 396px; }
.head { margin-bottom: 30px; }
.head h2 { font-size: 30px; letter-spacing: 0.06em; }
.head p { margin-top: 10px; font-size: 13.5px; }
.row-between {
  display: flex;
  align-items: center;
  justify-content: space-between;
  margin: -6px 0 22px;
}
.submit { width: 100%; letter-spacing: 0.3em; height: 46px; }
.link { color: var(--cinnabar); cursor: pointer; font-size: 13.5px; }
.link.strong { font-weight: 600; }
.pwd-eye { cursor: pointer; color: var(--ink-mute); }
.foot {
  margin-top: 26px;
  text-align: center;
  font-size: 13.5px;
  color: var(--ink-mute);
}
@media (max-width: 880px) {
  .auth-page { grid-template-columns: 1fr; }
  .visual { display: none; }
}
</style>
