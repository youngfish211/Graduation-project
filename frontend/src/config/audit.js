// 审核 / 状态流转操作配置
// 管理员在对应资源页通过「审核」操作直接更新状态字段（复用通用 PUT 接口）
// commentField / operatorField / timeField 为可选，用于同时写入审核意见、审核人和审核时间

export const auditConfigs = {
  expert_application: {
    title: '专家入驻审核',
    field: 'status',
    options: [
      { label: '通过', value: 1, tag: 'success' },
      { label: '驳回', value: 2, tag: 'danger' },
      { label: '撤回', value: 3, tag: 'info' }
    ],
    commentField: 'reviewComment',
    operatorField: 'reviewerId',
    timeField: 'reviewedAt'
  },
  merchant: {
    title: '商家资质审核',
    field: 'qualificationStatus',
    options: [
      { label: '通过', value: 1, tag: 'success' },
      { label: '驳回', value: 2, tag: 'danger' }
    ],
    timeField: 'reviewedAt'
  },
  product: {
    title: '商品上架审核',
    field: 'auditStatus',
    options: [
      { label: '通过', value: 2, tag: 'success' },
      { label: '驳回', value: 3, tag: 'danger' },
      { label: '下架', value: 4, tag: 'info' }
    ]
  },
  culture_resource: {
    title: '文化内容审核',
    field: 'status',
    options: [
      { label: '发布', value: 2, tag: 'success' },
      { label: '驳回', value: 3, tag: 'danger' },
      { label: '下架', value: 4, tag: 'info' }
    ]
  },
  intangible_project: {
    title: '非遗项目审核',
    field: 'status',
    options: [
      { label: '发布', value: 2, tag: 'success' },
      { label: '驳回', value: 3, tag: 'danger' },
      { label: '下架', value: 4, tag: 'info' }
    ]
  },
  museum_exhibition: {
    title: '展览审核',
    field: 'status',
    options: [
      { label: '发布', value: 2, tag: 'success' },
      { label: '驳回', value: 3, tag: 'danger' },
      { label: '下架', value: 4, tag: 'info' }
    ]
  },
  inheritor_profile: {
    title: '传承人核验',
    field: 'verificationStatus',
    options: [
      { label: '核验通过', value: 1, tag: 'success' },
      { label: '驳回', value: 2, tag: 'danger' }
    ]
  },
  artifact: {
    title: '文物资料核验',
    field: 'verificationStatus',
    options: [
      { label: '核验通过', value: 1, tag: 'success' },
      { label: '驳回', value: 2, tag: 'danger' }
    ]
  },
  recognition_feedback: {
    title: '识别反馈审核',
    field: 'reviewStatus',
    options: [
      { label: '采纳', value: 1, tag: 'success' },
      { label: '驳回', value: 2, tag: 'danger' }
    ],
    commentField: 'comment',
    operatorField: 'reviewedBy'
  },
  content_report: {
    title: '举报处理',
    field: 'status',
    options: [
      { label: '已处理', value: 1, tag: 'success' },
      { label: '驳回', value: 2, tag: 'info' }
    ],
    operatorField: 'handlerId',
    timeField: 'handledAt'
  },
  refund_record: {
    title: '退款处理',
    field: 'status',
    options: [
      { label: '同意退款', value: 1, tag: 'success' },
      { label: '驳回', value: 2, tag: 'danger' }
    ],
    commentField: 'reason',
    operatorField: 'reviewerId',
    timeField: 'refundedAt'
  },
  sys_user: {
    title: '账号状态管理',
    field: 'status',
    options: [
      { label: '正常', value: 1, tag: 'success' },
      { label: '禁用', value: 0, tag: 'danger' },
      { label: '待验证', value: 2, tag: 'warning' }
    ]
  },
  cultural_event: {
    title: '活动状态管理',
    field: 'status',
    options: [
      { label: '报名中', value: 2, tag: 'primary' },
      { label: '进行中', value: 3, tag: 'primary' },
      { label: '已结束', value: 4, tag: 'success' },
      { label: '已取消', value: 5, tag: 'info' }
    ]
  }
}

export function getAuditConfig(resourceKey) {
  return auditConfigs[resourceKey] || null
}
