import axios from 'axios'
import { ElMessage } from 'element-plus'
import {
  getAccessToken,
  getRefreshToken,
  saveAuth,
  clearAuth
} from '@/utils/token'

/**
 * axios 实例：统一注入访问令牌、解包响应、失效自动刷新与跳转登录。
 */
const service = axios.create({
  baseURL: '',
  timeout: 15000
})

// 请求拦截：注入令牌
service.interceptors.request.use(
  (config) => {
    const token = getAccessToken()
    if (token) config.headers.Authorization = 'Bearer ' + token
    return config
  },
  (error) => Promise.reject(error)
)

// 刷新令牌的并发去重
let refreshingPromise = null

async function refreshAccessToken() {
  const refreshToken = getRefreshToken()
  if (!refreshToken) throw new Error('无刷新令牌')
  if (!refreshingPromise) {
    refreshingPromise = axios
      .post('/auth/refresh', { refreshToken })
      .then((res) => {
        const body = res.data
        const data = body && typeof body.code !== 'undefined' ? body.data : body
        if (!data || !data.accessToken) throw new Error('刷新令牌失败')
        saveAuth(data)
        return data.accessToken
      })
      .finally(() => {
        refreshingPromise = null
      })
  }
  return refreshingPromise
}

function forceLogin(msg) {
  clearAuth()
  if (msg) ElMessage.warning(msg)
  const path = window.location.pathname
  if (!path.startsWith('/login')) {
    const redirect = encodeURIComponent(path + window.location.search)
    window.location.href = '/login?redirect=' + redirect
  }
}

// 响应拦截：解包 { code, msg, data }
service.interceptors.response.use(
  (response) => {
    const res = response.data
    // 非标准结构（如文件流）直接返回
    if (res == null || typeof res.code === 'undefined') return res
    if (res.code === 200) return res.data
    if (res.code === 401) return handleUnauthorized(response.config)
    ElMessage.error(res.msg || '请求失败')
    return Promise.reject(new Error(res.msg || '请求失败'))
  },
  async (error) => {
    const status = error.response && error.response.status
    if (status === 401) return handleUnauthorized(error.config)
    ElMessage.error((error.response && error.response.data && error.response.data.msg) || error.message || '网络异常，请稍后重试')
    return Promise.reject(error)
  }
)

async function handleUnauthorized(config) {
  if (config && !config.__isRetry && getRefreshToken()) {
    try {
      const token = await refreshAccessToken()
      config.__isRetry = true
      config.headers = config.headers || {}
      config.headers.Authorization = 'Bearer ' + token
      return service(config)
    } catch (e) {
      forceLogin('登录状态已失效，请重新登录')
      return Promise.reject(e)
    }
  }
  forceLogin('登录状态已失效，请重新登录')
  return Promise.reject(new Error('登录已失效'))
}

export default service
