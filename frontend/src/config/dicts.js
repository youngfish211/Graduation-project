// 状态字典：把 TINYINT 状态字段渲染为带业务含义的彩色标签
// 参考《技术方案 7.21 数据字典与状态值建议》

const tag = (label, type) => ({ label, type })

// 通用字段字典：按字段名跨资源匹配
export const fieldDicts = {
  // 内容 / 商品审核状态
  auditStatus: {
    0: tag('草稿', 'info'),
    1: tag('待审核', 'warning'),
    2: tag('已通过', 'success'),
    3: tag('已驳回', 'danger'),
    4: tag('已下架', 'info')
  },
  // 订单状态
  orderStatus: {
    0: tag('待付款', 'warning'),
    1: tag('待发货', 'primary'),
    2: tag('待收货', 'primary'),
    3: tag('已完成', 'success'),
    4: tag('已取消', 'info'),
    5: tag('售后处理中', 'danger')
  },
  // 支付状态
  payStatus: {
    0: tag('未支付', 'info'),
    1: tag('处理中', 'warning'),
    2: tag('已支付', 'success'),
    3: tag('支付失败', 'danger'),
    4: tag('已退款', 'info'),
    5: tag('部分退款', 'warning')
  },
  // 核验状态（文物 / 传承人）
  verificationStatus: {
    0: tag('待核验', 'warning'),
    1: tag('已核验', 'success'),
    2: tag('未通过', 'danger')
  },
  // 识别反馈审核状态
  reviewStatus: {
    0: tag('待审核', 'warning'),
    1: tag('已通过', 'success'),
    2: tag('已驳回', 'danger')
  },
  // 用户优惠券实例状态
  couponStatus: {
    0: tag('未使用', 'primary'),
    1: tag('已使用', 'success'),
    2: tag('已过期', 'info'),
    3: tag('已作废', 'info')
  },
  // 推送偏好启用状态
  enabled: {
    0: tag('关闭', 'info'),
    1: tag('开启', 'success')
  },
  // 布尔标记
  isDefault: { 0: tag('否', 'info'), 1: tag('是', 'success') },
  isPrimary: { 0: tag('否', 'info'), 1: tag('是', 'success') },
  coverFlag: { 0: tag('否', 'info'), 1: tag('是', 'success') },
  // 默认状态（配置 / 字典类表：0 停用、1 启用）
  status: {
    0: tag('停用', 'info'),
    1: tag('启用', 'success')
  }
}

// 发布类内容状态（草稿 / 待审核 / 已发布 / 已驳回 / 已下架）
const publishStatus = {
  0: tag('草稿', 'info'),
  1: tag('待审核', 'warning'),
  2: tag('已发布', 'success'),
  3: tag('已驳回', 'danger'),
  4: tag('已下架', 'info')
}

// 社区 / 评论类内容治理状态
const moderationStatus = {
  0: tag('正常', 'success'),
  1: tag('已屏蔽', 'info'),
  2: tag('已删除', 'danger')
}

// 资源级覆盖：同名 status 字段在不同业务下含义不同
export const resourceFieldDicts = {
  sys_user: {
    status: {
      0: tag('禁用', 'danger'),
      1: tag('正常', 'success'),
      2: tag('待验证', 'warning')
    }
  },
  culture_resource: { status: publishStatus },
  intangible_project: { status: publishStatus },
  museum_exhibition: { status: publishStatus },
  recognition_task: {
    status: {
      0: tag('待处理', 'warning'),
      1: tag('处理中', 'primary'),
      2: tag('成功', 'success'),
      3: tag('低置信度', 'warning'),
      4: tag('失败', 'danger')
    }
  },
  expert_application: {
    status: {
      0: tag('待审核', 'warning'),
      1: tag('已通过', 'success'),
      2: tag('已驳回', 'danger'),
      3: tag('已撤回', 'info')
    }
  },
  cultural_event: {
    status: {
      0: tag('草稿', 'info'),
      1: tag('待审核', 'warning'),
      2: tag('报名中', 'primary'),
      3: tag('进行中', 'primary'),
      4: tag('已结束', 'success'),
      5: tag('已取消', 'info')
    }
  },
  push_delivery_log: {
    status: {
      0: tag('待发送', 'info'),
      1: tag('已提交', 'primary'),
      2: tag('发送成功', 'success'),
      3: tag('发送失败', 'danger'),
      4: tag('已取消', 'info')
    }
  },
  merchant: {
    qualificationStatus: {
      0: tag('待审核', 'warning'),
      1: tag('已通过', 'success'),
      2: tag('已驳回', 'danger')
    }
  },
  content_report: {
    status: {
      0: tag('待处理', 'warning'),
      1: tag('已处理', 'success'),
      2: tag('已驳回', 'info')
    }
  },
  refund_record: {
    status: {
      0: tag('待处理', 'warning'),
      1: tag('已同意', 'success'),
      2: tag('已驳回', 'danger')
    }
  },
  shipment: {
    status: {
      0: tag('待发货', 'warning'),
      1: tag('已发货', 'primary'),
      2: tag('已签收', 'success')
    }
  },
  payment_record: {
    status: {
      0: tag('未支付', 'info'),
      1: tag('处理中', 'warning'),
      2: tag('已支付', 'success'),
      3: tag('支付失败', 'danger')
    }
  },
  question: { status: moderationStatus },
  answer: { status: moderationStatus },
  answer_comment: { status: moderationStatus },
  community_post: { status: moderationStatus },
  community_comment: { status: moderationStatus },
  product_review: { status: moderationStatus }
}

/**
 * 解析某资源某字段的状态字典，资源级覆盖优先于通用字段字典。
 */
export function resolveDict(resourceKey, prop) {
  const override =
    resourceFieldDicts[resourceKey] && resourceFieldDicts[resourceKey][prop]
  if (override) return override
  return fieldDicts[prop] || null
}

/**
 * 解析状态值对应的标签；未命中字典时返回 null。
 */
export function resolveTag(resourceKey, prop, value) {
  const dict = resolveDict(resourceKey, prop)
  if (!dict) return null
  if (value === null || value === undefined || value === '') return null
  return dict[value] || { label: String(value), type: 'info' }
}
