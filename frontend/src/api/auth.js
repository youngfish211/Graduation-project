import request from '@/utils/request'

/**
 * 认证相关接口。
 */
export const loginApi = (data) => request.post('/auth/login', data)

export const registerApi = (data) => request.post('/auth/register', data)

export const getMeApi = () => request.get('/auth/me')

export const logoutApi = () => request.post('/auth/logout')

export const refreshApi = (refreshToken) => request.post('/auth/refresh', { refreshToken })
