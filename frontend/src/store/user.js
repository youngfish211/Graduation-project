import { defineStore } from 'pinia'
import { loginApi, logoutApi, getMeApi } from '@/api/auth'

/**
 * 用户状态管理。
 */
export const useUserStore = defineStore('user', {
  state: () => ({
    accessToken: localStorage.getItem('accessToken') || '',
    refreshToken: localStorage.getItem('refreshToken') || '',
    userInfo: JSON.parse(localStorage.getItem('userInfo') || 'null')
  }),

  getters: {
    isLogin: (state) => !!state.accessToken,
    roles: (state) => state.userInfo?.roles || [],
    displayName: (state) => state.userInfo?.username || '未登录'
  },

  actions: {
    async login(payload) {
      const data = await loginApi(payload)
      this.accessToken = data.accessToken
      this.refreshToken = data.refreshToken
      this.userInfo = data.userInfo
      localStorage.setItem('accessToken', data.accessToken)
      localStorage.setItem('refreshToken', data.refreshToken)
      localStorage.setItem('userInfo', JSON.stringify(data.userInfo))
      return data
    },

    async fetchInfo() {
      const data = await getMeApi()
      this.userInfo = data
      localStorage.setItem('userInfo', JSON.stringify(data))
      return data
    },

    async logout() {
      try {
        await logoutApi()
      } catch (e) {
        // 忽略退出接口异常，本地清理即可
      }
      this.reset()
    },

    reset() {
      this.accessToken = ''
      this.refreshToken = ''
      this.userInfo = null
      localStorage.removeItem('accessToken')
      localStorage.removeItem('refreshToken')
      localStorage.removeItem('userInfo')
    }
  }
})
