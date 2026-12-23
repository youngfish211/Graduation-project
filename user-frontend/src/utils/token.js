/**
 * 登录态本地存储工具。
 * 与后台管理端使用不同的 key，避免同一浏览器下互相覆盖。
 */
const ACCESS_KEY = 'uc_access_token'
const REFRESH_KEY = 'uc_refresh_token'
const USER_KEY = 'uc_user'

export function getAccessToken() {
  return localStorage.getItem(ACCESS_KEY) || ''
}

export function getRefreshToken() {
  return localStorage.getItem(REFRESH_KEY) || ''
}

export function getUser() {
  try {
    return JSON.parse(localStorage.getItem(USER_KEY) || 'null')
  } catch (e) {
    return null
  }
}

/** 保存登录返回信息 */
export function saveAuth(data) {
  if (!data) return
  if (data.accessToken) localStorage.setItem(ACCESS_KEY, data.accessToken)
  if (data.refreshToken) localStorage.setItem(REFRESH_KEY, data.refreshToken)
  if (data.userInfo) localStorage.setItem(USER_KEY, JSON.stringify(data.userInfo))
}

export function saveUser(userInfo) {
  if (userInfo) localStorage.setItem(USER_KEY, JSON.stringify(userInfo))
}

export function clearAuth() {
  localStorage.removeItem(ACCESS_KEY)
  localStorage.removeItem(REFRESH_KEY)
  localStorage.removeItem(USER_KEY)
}
