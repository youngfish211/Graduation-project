import { createRouter, createWebHistory } from 'vue-router'
import { adminModules } from '@/config/adminModules'
import Layout from '@/layout/index.vue'

// 依据运营管理模块的资源元数据动态生成 CRUD 页面路由
const resourceRoutes = adminModules.flatMap((m) =>
  m.resources.map((r) => ({
    path: `/resource/${r.key}`,
    name: `resource-${r.key}`,
    component: () => import('@/views/resource/ResourcePage.vue'),
    meta: {
      title: r.title,
      moduleTitle: m.title,
      moduleKey: m.key,
      resourceKey: r.key
    }
  }))
)

const routes = [
  {
    path: '/login',
    name: 'login',
    component: () => import('@/views/login/index.vue'),
    meta: { title: '登录' }
  },
  {
    path: '/',
    component: Layout,
    redirect: '/dashboard',
    children: [
      {
        path: 'dashboard',
        name: 'dashboard',
        component: () => import('@/views/dashboard/index.vue'),
        meta: { title: '工作台' }
      },
      ...resourceRoutes,
      {
        path: ':pathMatch(.*)*',
        name: 'notFound',
        component: () => import('@/views/error/NotFound.vue'),
        meta: { title: '页面不存在' }
      }
    ]
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes,
  scrollBehavior: () => ({ top: 0 })
})

// 登录鉴权守卫
router.beforeEach((to, from, next) => {
  const token = localStorage.getItem('accessToken')
  document.title = to.meta.title
    ? `${to.meta.title} · 传统文化传承平台`
    : '传统文化传承平台'
  if (to.path !== '/login' && !token) {
    next({ path: '/login', query: { redirect: to.fullPath } })
  } else if (to.path === '/login' && token) {
    next('/')
  } else {
    next()
  }
})

export default router
