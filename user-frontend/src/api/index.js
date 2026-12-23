import http from '@/utils/http'

/**
 * 后端资源接口地址常量（与后端 Controller 的 @RequestMapping 一一对应）。
 */
export const API = {
  // 用户中心
  userProfile: '/api/user/user-profile',
  userAddress: '/api/user/user-address',
  userFavorite: '/api/user/user-favorite',
  region: '/api/region/region',
  fileAsset: '/api/file/file-asset',

  // 文化目录
  cultureCategory: '/api/culture/culture-category',
  cultureResource: '/api/culture/culture-resource',
  cultureMedia: '/api/culture/culture-media',
  cultureTag: '/api/culture/culture-tag',
  cultureResourceTag: '/api/culture/culture-resource-tag',
  cultureMapPoint: '/api/culture/culture-map-point',

  // 非遗展示
  intangibleProject: '/api/intangible/intangible-project',
  inheritorProfile: '/api/intangible/inheritor-profile',
  intangibleProjectInheritor: '/api/intangible/intangible-project-inheritor',

  // 数字展馆
  museumExhibition: '/api/museum/museum-exhibition',
  artifact: '/api/museum/artifact',
  artifactImage: '/api/museum/artifact-image',
  artifactTag: '/api/museum/artifact-tag',
  artifactTagRelation: '/api/museum/artifact-tag-relation',
  museumExhibitionItem: '/api/museum/museum-exhibition-item',

  // 文物识别
  recognitionModelVersion: '/api/recognition/recognition-model-version',
  recognitionTask: '/api/recognition/recognition-task',
  recognitionCandidate: '/api/recognition/recognition-candidate',
  recognitionFeedback: '/api/recognition/recognition-feedback',

  // 专家交流 / 入驻
  expertApplication: '/api/expert/expert-application',
  expertApplicationFile: '/api/expert/expert-application-file',
  expertProfile: '/api/expert/expert-profile',
  question: '/api/expert/question',
  answer: '/api/expert/answer',
  answerComment: '/api/expert/answer-comment',

  // 文化社区
  communityPost: '/api/community/community-post',
  communityPostMedia: '/api/community/community-post-media',
  communityComment: '/api/community/community-comment',
  communityLike: '/api/community/community-like',
  communityFollow: '/api/community/community-follow',
  contentReport: '/api/community/content-report',

  // 文化活动
  culturalEvent: '/api/event/cultural-event',
  eventRegistration: '/api/event/event-registration',
  eventCheckin: '/api/event/event-checkin',
  eventReview: '/api/event/event-review',

  // 文创商城
  merchant: '/api/mall/merchant',
  productCategory: '/api/mall/product-category',
  product: '/api/mall/product',
  productSku: '/api/mall/product-sku',
  productMedia: '/api/mall/product-media',
  productTag: '/api/mall/product-tag',
  productTagRelation: '/api/mall/product-tag-relation',
  cart: '/api/mall/cart',
  cartItem: '/api/mall/cart-item',

  // 交易履约
  shoppingOrder: '/api/order/shopping-order',
  orderItem: '/api/order/order-item',
  orderStatusLog: '/api/order/order-status-log',
  paymentRecord: '/api/order/payment-record',
  refundRecord: '/api/order/refund-record',
  shipment: '/api/order/shipment',
  shipmentTracking: '/api/order/shipment-tracking',
  productReview: '/api/order/product-review',
  productReviewMedia: '/api/order/product-review-media',

  // 营销
  coupon: '/api/marketing/coupon',
  userCoupon: '/api/marketing/user-coupon',
  promotion: '/api/marketing/promotion',
  promotionProduct: '/api/marketing/promotion-product',
  pointsAccount: '/api/marketing/points-account',
  pointsLog: '/api/marketing/points-log',

  // 推荐与消息
  userBehavior: '/api/recommend/user-behavior',
  userInterest: '/api/recommend/user-interest',
  itemFeature: '/api/recommend/item-feature',
  userMessage: '/api/message/user-message',
  pushPreference: '/api/message/push-preference'
}

/** 分页查询：返回 { records, total, current, size } */
export const fetchPage = (api, params) => http.get(api, { params })

/** 查询全部：返回数组 */
export const fetchAll = (api) => http.get(`${api}/list`)

/** 根据 ID 查询单条 */
export const fetchById = (api, id) => http.get(`${api}/${id}`)

/** 按外键查询：如 list-by-user-id */
export const fetchBy = (api, path, params) => http.get(`${api}/${path}`, { params })

/** 新增 */
export const createOne = (api, data) => http.post(api, data)

/** 修改 */
export const updateOne = (api, data) => http.put(api, data)

/** 删除 */
export const removeOne = (api, id) => http.delete(`${api}/${id}`)

/**
 * 安全分页：出错时返回空结果，保证页面在数据库为空或异常时也能正常渲染。
 */
export async function pageSafe(api, params) {
  try {
    const data = await fetchPage(api, params)
    return {
      records: (data && data.records) || [],
      total: (data && data.total) || 0
    }
  } catch (e) {
    return { records: [], total: 0 }
  }
}

/** 安全查询全部：出错时返回空数组 */
export async function allSafe(api) {
  try {
    const data = await fetchAll(api)
    return Array.isArray(data) ? data : []
  } catch (e) {
    return []
  }
}

/** 安全条件查询 */
export async function bySafe(api, path, params) {
  try {
    const data = await fetchBy(api, path, params)
    return Array.isArray(data) ? data : []
  } catch (e) {
    return []
  }
}
