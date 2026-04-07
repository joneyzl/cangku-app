import { createRouter, createWebHistory } from 'vue-router'
import Login from '../views/Login.vue'
import Home from '../views/Home.vue'

const routes = [
  {
    path: '/',
    redirect: '/login'
  },
  {
    path: '/login',
    name: 'Login',
    component: Login
  },
  {
    path: '/home',
    name: 'Home',
    component: Home,
    children: [
      // 系统管理
      {
        path: '/system/user',
        name: 'User',
        component: () => import('../views/system/UserManagement.vue')
      },
      {
        path: '/system/role',
        name: 'Role',
        component: () => import('../views/system/RoleManagement.vue')
      },
      // 数据管理
      {
        path: '/data/material',
        name: 'Material',
        component: () => import('../views/data/Material.vue')
      },
      {
        path: '/data/warehouse',
        name: 'Warehouse',
        component: () => import('../views/data/Warehouse.vue')
      },
      // 采购管理
      {
        path: '/purchase/inbound_order',
        name: 'InboundOrder',
        component: () => import('../views/purchase/InboundOrder.vue')
      },
      // 质检管理
      {
        path: '/quality/inspection',
        name: 'QualityInspection',
        component: () => import('../views/quality/QualityInspection.vue')
      },
      // 生产管理
      {
        path: '/production/order',
        name: 'ProductionOrder',
        component: () => import('../views/production/ProductionOrder.vue')
      },
      // 库存管理
      {
        path: '/inventory/info',
        name: 'InventoryInfo',
        component: () => import('../views/inventory/InventoryInfo.vue')
      },
      // 调拨管理
      {
        path: '/transfer/order',
        name: 'TransferOrder',
        component: () => import('../views/transfer/TransferOrder.vue')
      },
      // 统计管理
      {
        path: '/statistics/inbound',
        name: 'InboundStatistics',
        component: () => import('../views/statistics/InboundStatistics.vue')
      }
    ]
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

// 路由守卫
router.beforeEach((to, from, next) => {
  const token = localStorage.getItem('token')
  if (to.path === '/login') {
    next()
  } else {
    if (token) {
      next()
    } else {
      next('/login')
    }
  }
})

export default router