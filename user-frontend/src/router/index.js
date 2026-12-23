import { createRouter, createWebHistory } from 'vue-router'
import UserLayout from '@/layout/UserLayout.vue'

const routes = [
  {
    path: '/login',
    component: () => import('@/views/Login.vue'),
    meta: { title: '登录' }
  },
  {
    path: '/register',
    component: () => import('@/views/Register.vue'),
    meta: { title: '注册' }
  },
  {
    path: '/',
    component: UserLayout,
    children: [
      { path: '', name: 'home', component: () => import('@/views/Home.vue'), meta: { title: '首页' } },
      { path: 'search', component: () => import('@/views/Search.vue'), meta: { title: '搜索' } },

      // 文化目录
      { path: 'culture', component: () => import('@/views/culture/CultureList.vue'), meta: { title: '文化目录' } },
      { path: 'culture/:id', component: () => import('@/views/culture/CultureDetail.vue'), meta: { title: '文化详情' } },

      // 非遗展示
      { path: 'intangible', component: () => import('@/views/intangible/IntangibleList.vue'), meta: { title: '非遗展示' } },
      { path: 'intangible/:id', component: () => import('@/views/intangible/IntangibleDetail.vue'), meta: { title: '非遗项目' } },
      { path: 'inheritor/:id', component: () => import('@/views/intangible/InheritorDetail.vue'), meta: { title: '传承人' } },

      // 文化地图
      { path: 'map', component: () => import('@/views/map/CultureMap.vue'), meta: { title: '文化地图' } },

      // 数字文化展馆
      { path: 'museum', component: () => import('@/views/museum/MuseumHome.vue'), meta: { title: '数字文化展馆' } },
      { path: 'museum/recognize', component: () => import('@/views/museum/Recognize.vue'), meta: { title: '拍照识文物' } },
      { path: 'museum/artifacts', component: () => import('@/views/museum/ArtifactList.vue'), meta: { title: '文物展品' } },
      { path: 'museum/exhibition/:id', component: () => import('@/views/museum/ExhibitionDetail.vue'), meta: { title: '线上展览' } },
      { path: 'museum/artifact/:id', component: () => import('@/views/museum/ArtifactDetail.vue'), meta: { title: '文物详情' } },

      // 专家交流 / 入驻 / AI
      { path: 'expert', component: () => import('@/views/expert/ExpertHome.vue'), meta: { title: '专家交流' } },
      { path: 'expert/ai', component: () => import('@/views/expert/AiChat.vue'), meta: { title: 'AI 问答' } },
      { path: 'expert/apply', component: () => import('@/views/expert/ExpertApply.vue'), meta: { title: '专家入驻' } },
      { path: 'expert/question/:id', component: () => import('@/views/expert/QuestionDetail.vue'), meta: { title: '问题详情' } },
      { path: 'expert/profile/:id', component: () => import('@/views/expert/ExpertProfile.vue'), meta: { title: '专家主页' } },

      // 文化社区
      { path: 'community', component: () => import('@/views/community/CommunityList.vue'), meta: { title: '文化社区' } },
      { path: 'community/post/:id', component: () => import('@/views/community/PostDetail.vue'), meta: { title: '动态详情' } },

      // 文化活动
      { path: 'event', component: () => import('@/views/event/EventList.vue'), meta: { title: '文化活动' } },
      { path: 'event/:id', component: () => import('@/views/event/EventDetail.vue'), meta: { title: '活动详情' } },

      // 文创商城
      { path: 'mall', component: () => import('@/views/mall/MallHome.vue'), meta: { title: '文创商城' } },
      { path: 'mall/product/:id', component: () => import('@/views/mall/ProductDetail.vue'), meta: { title: '商品详情' } },
      { path: 'mall/craftsman/:id', component: () => import('@/views/mall/CraftsmanZone.vue'), meta: { title: '非遗匠人专区' } },
      { path: 'cart', component: () => import('@/views/mall/Cart.vue'), meta: { title: '购物车' } },
      { path: 'checkout', component: () => import('@/views/mall/Checkout.vue'), meta: { title: '确认订单' } },
      { path: 'order/:id', component: () => import('@/views/mall/OrderDetail.vue'), meta: { title: '订单详情' } },

      // 个人中心
      {
        path: 'user',
        component: () => import('@/views/user/UserCenter.vue'),
        redirect: '/user/profile',
        children: [
          { path: 'profile', component: () => import('@/views/user/Profile.vue'), meta: { title: '个人资料' } },
          { path: 'favorites', component: () => import('@/views/user/Favorites.vue'), meta: { title: '我的收藏' } },
          { path: 'orders', component: () => import('@/views/user/Orders.vue'), meta: { title: '我的订单' } },
          { path: 'messages', component: () => import('@/views/user/Messages.vue'), meta: { title: '消息中心' } },
          { path: 'interests', component: () => import('@/views/user/Interests.vue'), meta: { title: '兴趣偏好' } },
          { path: 'addresses', component: () => import('@/views/user/Addresses.vue'), meta: { title: '收货地址' } }
        ]
      }
    ]
  },
  {
    path: '/:pathMatch(.*)*',
    component: () => import('@/views/NotFound.vue'),
    meta: { title: '页面未找到' }
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes,
  scrollBehavior() {
    return { top: 0 }
  }
})

// 需要登录才能访问的路径前缀
const AUTH_PREFIXES = ['/user', '/checkout']

router.beforeEach((to, from, next) => {
  const needAuth = AUTH_PREFIXES.some((p) => to.path === p || to.path.startsWith(p + '/'))
  if (needAuth && !localStorage.getItem('uc_access_token')) {
    return next({ path: '/login', query: { redirect: to.fullPath } })
  }
  next()
})

router.afterEach((to) => {
  const base = '传统文化传承平台'
  document.title = to.meta && to.meta.title ? `${to.meta.title} · ${base}` : base
})

export default router
