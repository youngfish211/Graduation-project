import { defineStore } from 'pinia'
import { loginApi, registerApi, getMeApi, logoutApi } from '@/api/auth'
import {
  getAccessToken,
  getRefreshToken,
  getUser,
  saveAuth,
  saveUser,
  clearAuth
} from '@/utils/token'

/**
 * 用户登录态与个人信息。
 */
export const useUserStore = defineStore('user', {
  state: () => ({
    accessToken: getAccessToken(),
    refreshToken: getRefreshToken(),
    userInfo: getUser()
  }),

  getters: {
    isLogin: (s) => !!s.accessToken,
    userId: (s) => (s.userInfo && s.userInfo.userId) || null,
    displayName: (s) => (s.userInfo && s.userInfo.username) || '游客',
    roles: (s) => (s.userInfo && s.userInfo.roles) || []
  },

  actions: {
    setAuth(data) {
      this.accessToken = data.accessToken
      this.refreshToken = data.refreshToken
      this.userInfo = data.userInfo
      saveAuth(data)
    },

    async login(payload) {
      const data = await loginApi(payload)
      this.setAuth(data)
      return data
    },

    async register(payload) {
      await registerApi(payload)
    },

    async fetchMe() {
      const data = await getMeApi()
      this.userInfo = data
      saveUser(data)
      return data
    },

    async logout() {
      try {
        await logoutApi()
      } catch (e) {
        // 忽略登出接口异常，确保本地登录态被清除
      }
      this.reset()
    },

    reset() {
      this.accessToken = ''
      this.refreshToken = ''
      this.userInfo = null
      clearAuth()
    }
  }
})
