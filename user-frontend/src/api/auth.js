import http from '@/utils/http'

/** 认证相关接口 */
export const loginApi = (data) => http.post('/auth/login', data)

export const registerApi = (data) => http.post('/auth/register', data)

export const getMeApi = () => http.get('/auth/me')

export const logoutApi = () => http.post('/auth/logout')

export const refreshApi = (refreshToken) => http.post('/auth/refresh', { refreshToken })
