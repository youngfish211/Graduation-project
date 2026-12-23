import request from '@/utils/request'

/**
 * 通用资源 CRUD 接口工厂，配合后端统一 REST 风格。
 */

// 分页查询
export const fetchPage = (api, params) => request.get(api, { params })

// 查询全部
export const fetchList = (api) => request.get(`${api}/list`)

// 根据 ID 查询
export const fetchById = (api, id) => request.get(`${api}/${id}`)

// 新增
export const createOne = (api, data) => request.post(api, data)

// 修改
export const updateOne = (api, data) => request.put(api, data)

// 删除
export const removeOne = (api, id) => request.delete(`${api}/${id}`)
