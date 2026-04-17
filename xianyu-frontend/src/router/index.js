import { createRouter, createWebHistory } from 'vue-router'
import { useUserStore } from '@/store/user'

const routes = [
  {
    path: '/',
    redirect: '/home'
  },
  {
    path: '/home',
    name: 'Home',
    component: () => import('@/views/home/index.vue'),
    meta: { title: '首页' }
  },
  {
    path: '/login',
    name: 'Login',
    component: () => import('@/views/login/index.vue'),
    meta: { title: '登录' }
  },
  {
    path: '/register',
    name: 'Register',
    component: () => import('@/views/register/index.vue'),
    meta: { title: '注册' }
  },
  {
    path: '/commodity/:id',
    name: 'CommodityDetail',
    component: () => import('@/views/commodity/detail.vue'),
    meta: { title: '商品详情' }
  },
  {
    path: '/search',
    name: 'Search',
    component: () => import('@/views/search/index.vue'),
    meta: { title: '搜索结果' }
  },
  {
    path: '/category/:id',
    name: 'Category',
    component: () => import('@/views/category/index.vue'),
    meta: { title: '分类商品' }
  },
  {
    path: '/publish',
    name: 'Publish',
    component: () => import('@/views/publish/index.vue'),
    meta: { title: '发布商品', requiresAuth: true }
  },
  {
    path: '/user',
    name: 'UserCenter',
    component: () => import('@/views/user/index.vue'),
    meta: { title: '个人中心', requiresAuth: true }
  },
  {
    path: '/user/orders',
    name: 'UserOrders',
    component: () => import('@/views/user/orders.vue'),
    meta: { title: '我的订单', requiresAuth: true }
  },
  {
    path: '/user/solds',
    name: 'UserSolds',
    component: () => import('@/views/user/solds.vue'),
    meta: { title: '我的出售', requiresAuth: true }
  },
  {
    path: '/user/address',
    name: 'UserAddress',
    component: () => import('@/views/user/address.vue'),
    meta: { title: '收货地址', requiresAuth: true }
  },
  {
    path: '/order/:id',
    name: 'OrderDetail',
    component: () => import('@/views/order/detail.vue'),
    meta: { title: '订单详情', requiresAuth: true }
  },
  {
    path: '/buy/:commodityId',
    name: 'Buy',
    component: () => import('@/views/order/buy.vue'),
    meta: { title: '确认购买', requiresAuth: true }
  },
  {
    path: '/admin',
    name: 'Admin',
    component: () => import('@/views/admin/index.vue'),
    meta: { title: '管理后台', requiresAuth: true, requiresAdmin: true },
    children: [
      {
        path: '',
        redirect: '/admin/commodity'
      },
      {
        path: 'commodity',
        name: 'AdminCommodity',
        component: () => import('@/views/admin/commodity.vue'),
        meta: { title: '商品管理' }
      },
      {
        path: 'order',
        name: 'AdminOrder',
        component: () => import('@/views/admin/order.vue'),
        meta: { title: '订单管理' }
      },
      {
        path: 'user',
        name: 'AdminUser',
        component: () => import('@/views/admin/user.vue'),
        meta: { title: '用户管理' }
      },
      {
        path: 'category',
        name: 'AdminCategory',
        component: () => import('@/views/admin/category.vue'),
        meta: { title: '栏目管理' }
      },
      {
        path: 'recommend',
        name: 'AdminRecommend',
        component: () => import('@/views/admin/recommend.vue'),
        meta: { title: '推荐管理' }
      }
    ]
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

router.beforeEach((to, from, next) => {
  document.title = to.meta.title || '二手交易商城'
  
  const userStore = useUserStore()
  const token = localStorage.getItem('token')
  
  if (to.meta.requiresAuth && !token) {
    next('/login')
    return
  }
  
  if (to.meta.requiresAdmin && !userStore.isAdmin) {
    next('/home')
    return
  }
  
  next()
})

export default router
