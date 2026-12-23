/**
 * 业务状态字典（与《数据库字段中文注释版》7.21 状态值建议一致）。
 * 结构：{ 值: [中文, 颜色标签] }，颜色标签映射 Element Plus 的 tag type。
 */

export const DICTS = {
  // 用户状态
  userStatus: {
    0: ['已禁用', 'red'],
    1: ['正常', 'jade'],
    2: ['待验证', 'gold']
  },
  // 内容审核状态
  auditStatus: {
    0: ['草稿', 'info'],
    1: ['待审核', 'gold'],
    2: ['已通过', 'jade'],
    3: ['已驳回', 'red'],
    4: ['已下架', 'info']
  },
  // 内容发布状态（文化资源等）
  publishStatus: {
    0: ['草稿', 'info'],
    1: ['已发布', 'jade'],
    2: ['已下架', 'info']
  },
  // 文物识别任务状态
  recognitionStatus: {
    0: ['待处理', 'info'],
    1: ['处理中', 'gold'],
    2: ['识别成功', 'jade'],
    3: ['低置信度', 'gold'],
    4: ['识别失败', 'red']
  },
  // 专家申请状态
  expertApplicationStatus: {
    0: ['待审核', 'gold'],
    1: ['已通过', 'jade'],
    2: ['已驳回', 'red'],
    3: ['已撤回', 'info']
  },
  // 文化活动状态
  eventStatus: {
    0: ['草稿', 'info'],
    1: ['待审核', 'gold'],
    2: ['报名中', 'jade'],
    3: ['进行中', 'red'],
    4: ['已结束', 'info'],
    5: ['已取消', 'info']
  },
  // 订单状态
  orderStatus: {
    0: ['待付款', 'gold'],
    1: ['待发货', 'gold'],
    2: ['待收货', 'jade'],
    3: ['已完成', 'info'],
    4: ['已取消', 'info'],
    5: ['售后处理中', 'red']
  },
  // 支付状态
  payStatus: {
    0: ['未支付', 'gold'],
    1: ['处理中', 'gold'],
    2: ['已支付', 'jade'],
    3: ['支付失败', 'red'],
    4: ['已退款', 'info'],
    5: ['部分退款', 'info']
  },
  // 认证状态（传承人 / 文物等）
  verificationStatus: {
    0: ['待认证', 'gold'],
    1: ['已认证', 'jade'],
    2: ['未通过', 'red']
  },
  // 反馈审核状态
  reviewStatus: {
    0: ['待审核', 'gold'],
    1: ['已通过', 'jade'],
    2: ['已驳回', 'red']
  },
  // 推送状态
  pushStatus: {
    0: ['待发送', 'info'],
    1: ['已提交', 'gold'],
    2: ['发送成功', 'jade'],
    3: ['发送失败', 'red'],
    4: ['已取消', 'info']
  },
  // 活动报名状态
  registrationStatus: {
    0: ['已取消', 'info'],
    1: ['报名成功', 'jade'],
    2: ['已签到', 'jade']
  },
  // 优惠券状态
  couponStatus: {
    0: ['未使用', 'gold'],
    1: ['已使用', 'info'],
    2: ['已过期', 'info']
  },
  // 是否类
  yesNo: {
    0: ['否', 'info'],
    1: ['是', 'jade']
  }
}

/** 收藏/点赞等目标类型中文 */
export const TARGET_TYPE_LABELS = {
  culture: '文化目录',
  culture_resource: '文化目录',
  intangible: '非遗项目',
  intangible_project: '非遗项目',
  artifact: '文物展品',
  exhibition: '线上展览',
  product: '文创商品',
  event: '文化活动',
  post: '社区动态',
  question: '专家问答',
  answer: '回答',
  comment: '评论'
}

const TAG_TYPE = { red: 'danger', jade: 'success', gold: 'warning', info: 'info' }

/** 取字典项 [文本, 颜色] */
export function dictItem(name, value) {
  const d = DICTS[name]
  if (!d) return null
  if (value === null || value === undefined) return null
  return d[value] || d[String(value)] || null
}

/** 取字典文本 */
export function dictText(name, value, fallback = '—') {
  const item = dictItem(name, value)
  if (item) return item[0]
  if (value === null || value === undefined || value === '') return fallback
  return String(value)
}

/** 取 Element Plus 标签类型 */
export function dictTagType(name, value) {
  const item = dictItem(name, value)
  if (!item) return 'info'
  return TAG_TYPE[item[1]] || 'info'
}

/** 目标类型文本 */
export function targetTypeText(type) {
  return TARGET_TYPE_LABELS[type] || type || '—'
}
