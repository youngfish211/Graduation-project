// 管理员端菜单配置：按《技术方案 六、后台管理与运营支撑》的 8 大管理模块
// 对 resources.js 中的全部资源（数据表）重新分组，并建立索引供路由 / 页面复用
import { modules as rawModules } from './resources'

// 展平全部资源并建立 key 索引
const resourceIndex = {}
rawModules.forEach((m) => {
  m.resources.forEach((r) => {
    resourceIndex[r.key] = r
  })
})

// 8 大运营管理模块定义（resourceKeys 顺序即菜单顺序）
const adminModuleDefs = [
  {
    key: 'm-user',
    title: '用户与权限',
    icon: 'UserFilled',
    desc: '用户查询、角色分配、封禁/解封、认证状态管理',
    resourceKeys: [
      'sys_user',
      'sys_role',
      'sys_permission',
      'sys_user_role',
      'sys_role_permission',
      'user_profile',
      'user_address',
      'user_favorite',
      'region',
      'file_asset',
      'sys_audit_log',
      'sys_config'
    ]
  },
  {
    key: 'm-culture',
    title: '文化内容',
    icon: 'Collection',
    desc: '文化目录、非遗项目、文物资料、展览专题的新增、编辑和审核',
    resourceKeys: [
      'culture_category',
      'culture_resource',
      'culture_media',
      'culture_tag',
      'culture_resource_tag',
      'culture_map_point',
      'intangible_project',
      'inheritor_profile',
      'intangible_project_inheritor',
      'museum_exhibition',
      'artifact',
      'artifact_image',
      'artifact_tag',
      'artifact_tag_relation',
      'museum_exhibition_item'
    ]
  },
  {
    key: 'm-expert',
    title: '专家审核',
    icon: 'ChatDotRound',
    desc: '专家入驻申请、证明材料、审核意见和认证状态',
    resourceKeys: [
      'expert_application',
      'expert_application_file',
      'expert_profile',
      'question',
      'answer',
      'answer_comment'
    ]
  },
  {
    key: 'm-community',
    title: '社区内容',
    icon: 'Comment',
    desc: '动态、评论、举报和违规内容处理',
    resourceKeys: [
      'community_post',
      'community_post_media',
      'community_comment',
      'community_like',
      'community_follow',
      'content_report'
    ]
  },
  {
    key: 'm-event',
    title: '活动管理',
    icon: 'Calendar',
    desc: '活动发布审核、报名名单、签到和活动状态',
    resourceKeys: [
      'cultural_event',
      'event_registration',
      'event_checkin',
      'event_review'
    ]
  },
  {
    key: 'm-mall',
    title: '商城运营',
    icon: 'ShoppingCart',
    desc: '商品、分类、商家、库存、订单、售后、优惠券和评价',
    resourceKeys: [
      'merchant',
      'product_category',
      'product',
      'product_sku',
      'product_media',
      'product_tag',
      'product_tag_relation',
      'cart',
      'cart_item',
      'shopping_order',
      'order_item',
      'order_status_log',
      'payment_record',
      'refund_record',
      'shipment',
      'shipment_tracking',
      'product_review',
      'product_review_media',
      'coupon',
      'user_coupon',
      'promotion',
      'promotion_product',
      'points_account',
      'points_log'
    ]
  },
  {
    key: 'm-recognition',
    title: '文物识别数据',
    icon: 'Camera',
    desc: '文物图片样本、元数据、标签、识别反馈和错误样本审核',
    resourceKeys: [
      'recognition_model_version',
      'recognition_task',
      'recognition_candidate',
      'recognition_feedback'
    ]
  },
  {
    key: 'm-recommend',
    title: '推荐与推送',
    icon: 'Bell',
    desc: '推荐位配置、推送模板、推送频率、模型版本和效果统计',
    resourceKeys: [
      'user_behavior',
      'user_interest',
      'item_feature',
      'recommendation_model',
      'recommendation_impression',
      'recommendation_feedback',
      'message_template',
      'user_message',
      'push_preference',
      'push_delivery_log'
    ]
  }
]

export const adminModules = adminModuleDefs.map((m) => ({
  ...m,
  resources: m.resourceKeys.map((k) => resourceIndex[k]).filter(Boolean)
}))

export function findResource(key) {
  return resourceIndex[key] || null
}
