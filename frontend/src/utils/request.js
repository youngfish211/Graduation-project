import axios from 'axios'
import { ElMessage } from 'element-plus'

/**
 * axios 实例：统一注入访问令牌、统一处理响应结构。
 */
const service = axios.create({
  baseURL: '',
  timeout: 15000
})

// 请求拦截：注入令牌
service.interceptors.request.use(
  (config) => {
    const token = localStorage.getItem('accessToken')
    if (token) {
      config.headers.Authorization = 'Bearer ' + token
    }
    return config
  },
  (error) => Promise.reject(error)
)

// 响应拦截：解包 { code, msg, data }
service.interceptors.response.use(
  (response) => {
    const res = response.data
    // 非标准结构（如文件流）直接返回
    if (res == null || typeof res.code === 'undefined') {
      return res
    }
    if (res.code === 200) {
      return res.data
    }
    if (res.code === 401) {
      handleUnauthorized(res.msg)
      return Promise.reject(new Error(res.msg || '登录已失效'))
    }
    ElMessage.error(res.msg || '请求失败')
    return Promise.reject(new Error(res.msg || '请求失败'))
  },
  (error) => {
    if (error.response && error.response.status === 401) {
      handleUnauthorized()
    } else {
      ElMessage.error(error.message || '网络异常，请稍后重试')
    }
    return Promise.reject(error)
  }
)

function handleUnauthorized(msg) {
  ElMessage.error(msg || '登录状态已失效，请重新登录')
  localStorage.removeItem('accessToken')
  localStorage.removeItem('refreshToken')
  localStorage.removeItem('userInfo')
  if (!window.location.pathname.startsWith('/login')) {
    window.location.href = '/login'
  }
}

export default service
