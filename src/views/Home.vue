<template>
  <div class="home-container">
    <!-- 左侧菜单 -->
    <div class="sidebar" :class="{ collapsed: sidebarCollapsed }">
      <div class="logo">
        <h3 v-if="!sidebarCollapsed">仓库管理系统</h3>
        <h3 v-else>仓管</h3>
      </div>
      <el-menu :default-active="activeMenu" class="el-menu-vertical-demo" @select="handleMenuSelect">
        <!-- 系统管理 -->
        <el-sub-menu index="system" v-if="hasPermission('system')">
          <template #title>
            <el-icon><Setting /></el-icon>
            <span v-if="!sidebarCollapsed">系统管理</span>
          </template>
          <el-menu-item index="/system/user" v-if="hasPermission('user')">用户管理</el-menu-item>
          <el-menu-item index="/system/role" v-if="hasPermission('role')">角色管理</el-menu-item>
          <el-menu-item index="/system/menu" v-if="hasPermission('menu')">菜单管理</el-menu-item>
        </el-sub-menu>
        <!-- 数据管理 -->
        <el-sub-menu index="data" v-if="hasPermission('data')">
          <template #title>
            <el-icon><DataLine /></el-icon>
            <span v-if="!sidebarCollapsed">数据管理</span>
          </template>
          <el-menu-item index="/data/material" v-if="hasPermission('material')">物料管理</el-menu-item>
          <el-menu-item index="/data/warehouse" v-if="hasPermission('warehouse')">仓库管理</el-menu-item>
        </el-sub-menu>
        <!-- 采购管理 -->
        <el-sub-menu index="purchase" v-if="hasPermission('purchase')">
          <template #title>
            <el-icon><ShoppingCartFull /></el-icon>
            <span v-if="!sidebarCollapsed">采购管理</span>
          </template>
          <el-menu-item index="/purchase/inbound_order" v-if="hasPermission('inbound_order')">入库单管理</el-menu-item>
        </el-sub-menu>
        <!-- 质检管理 -->
        <el-sub-menu index="quality" v-if="hasPermission('quality')">
          <template #title>
            <el-icon><Check /></el-icon>
            <span v-if="!sidebarCollapsed">质检管理</span>
          </template>
          <el-menu-item index="/quality/inspection" v-if="hasPermission('quality_inspection')">质检单管理</el-menu-item>
        </el-sub-menu>
        <!-- 生产管理 -->
        <el-sub-menu index="production" v-if="hasPermission('production')">
          <template #title>
            <el-icon><Operation /></el-icon>
            <span v-if="!sidebarCollapsed">生产管理</span>
          </template>
          <el-menu-item index="/production/order" v-if="hasPermission('production_order')">生产订单管理</el-menu-item>
        </el-sub-menu>
        <!-- 库存管理 -->
        <el-sub-menu index="inventory" v-if="hasPermission('inventory')">
          <template #title>
            <el-icon><Document /></el-icon>
            <span v-if="!sidebarCollapsed">库存管理</span>
          </template>
          <el-menu-item index="/inventory/info" v-if="hasPermission('inventory_info')">库存信息管理</el-menu-item>
        </el-sub-menu>
        <!-- 调拨管理 -->
        <el-sub-menu index="transfer" v-if="hasPermission('transfer')">
          <template #title>
            <el-icon><Flag /></el-icon>
            <span v-if="!sidebarCollapsed">调拨管理</span>
          </template>
          <el-menu-item index="/transfer/order" v-if="hasPermission('transfer_order')">调拨单管理</el-menu-item>
        </el-sub-menu>
        <!-- 统计管理 -->
        <el-sub-menu index="statistics" v-if="hasPermission('statistics')">
          <template #title>
            <el-icon><DataAnalysis /></el-icon>
            <span v-if="!sidebarCollapsed">统计管理</span>
          </template>
          <el-menu-item index="/statistics/inbound" v-if="hasPermission('inbound_statistics')">入库统计</el-menu-item>
        </el-sub-menu>
      </el-menu>
    </div>
    <!-- 右侧内容 -->
    <div class="main-content">
      <!-- 顶部导航栏 -->
      <div class="header">
        <div class="header-left">
          <el-button type="text" @click="toggleSidebar">
            <el-icon><Menu /></el-icon>
          </el-button>
        </div>
        <div class="header-right">
          <el-dropdown>
            <span class="user-info">
              <el-avatar size="small">{{ currentUser?.name?.[0] || 'A' }}</el-avatar>
              <span>{{ currentUser?.name || '管理员' }}</span>
            </span>
            <template #dropdown>
              <el-dropdown-menu>
                <el-dropdown-item @click="handleLogout">退出登录</el-dropdown-item>
              </el-dropdown-menu>
            </template>
          </el-dropdown>
        </div>
      </div>
      <!-- 内容区域 -->
      <div class="content">
        <router-view />
      </div>
    </div>
  </div>
</template>

<script>
import { mapState, mapActions } from 'vuex'
import { Setting, DataLine, ShoppingCartFull, Check, Operation, Document, Flag, DataAnalysis, Menu } from '@element-plus/icons-vue'
import { permissionApi } from '../api'

export default {
  name: 'Home',
  components: {
    Setting,
    DataLine,
    ShoppingCartFull,
    Check,
    Operation,
    Document,
    Flag,
    DataAnalysis,
    Menu
  },
  data() {
    return {
      activeMenu: '',
      sidebarCollapsed: false,
      permissions: []
    }
  },
  computed: {
    ...mapState({
      currentUser: state => state.user
    })
  },
  methods: {
    ...mapActions(['logout']),
    handleMenuSelect(key) {
      this.$router.push(key)
      this.activeMenu = key
    },
    toggleSidebar() {
      this.sidebarCollapsed = !this.sidebarCollapsed
    },
    handleLogout() {
      this.logout()
      this.$router.push('/login')
    },
    hasPermission(permissionCode) {
      return this.permissions.includes(permissionCode)
    },
    async getMenuList() {
      try {
        const response = await permissionApi.getMenuList()
        if (response.code === 200) {
          const menuList = response.data
          this.$store.commit('setMenus', menuList)
          // 提取权限码
          this.permissions = menuList.map(menu => menu.permissionCode)
        } else {
          console.error('获取菜单失败', response.message)
          this.useMockMenuData()
        }
      } catch (error) {
        console.error('获取菜单失败', error)
        this.useMockMenuData()
      }
    },
    useMockMenuData() {
      // 使用模拟数据作为 fallback
      const menuList = [
        {
          id: 1,
          permissionName: '系统管理',
          permissionCode: 'system',
          parentId: 0,
          type: 1,
          url: '/system',
          icon: 'el-icon-setting',
          sort: 1
        },
        {
          id: 2,
          permissionName: '用户管理',
          permissionCode: 'user',
          parentId: 1,
          type: 2,
          url: '/system/user',
          icon: '',
          sort: 1
        },
        {
          id: 3,
          permissionName: '角色管理',
          permissionCode: 'role',
          parentId: 1,
          type: 2,
          url: '/system/role',
          icon: '',
          sort: 2
        },
        {
          id: 4,
          permissionName: '菜单管理',
          permissionCode: 'menu',
          parentId: 1,
          type: 2,
          url: '/system/menu',
          icon: '',
          sort: 3
        },
        {
          id: 11,
          permissionName: '数据管理',
          permissionCode: 'data',
          parentId: 0,
          type: 1,
          url: '/data',
          icon: 'el-icon-data-line',
          sort: 2
        },
        {
          id: 12,
          permissionName: '物料管理',
          permissionCode: 'material',
          parentId: 11,
          type: 2,
          url: '/data/material',
          icon: '',
          sort: 1
        },
        {
          id: 16,
          permissionName: '仓库管理',
          permissionCode: 'warehouse',
          parentId: 11,
          type: 2,
          url: '/data/warehouse',
          icon: '',
          sort: 6
        },
        {
          id: 19,
          permissionName: '采购管理',
          permissionCode: 'purchase',
          parentId: 0,
          type: 1,
          url: '/purchase',
          icon: 'el-icon-shopping-cart-full',
          sort: 3
        },
        {
          id: 21,
          permissionName: '入库单管理',
          permissionCode: 'inbound_order',
          parentId: 19,
          type: 2,
          url: '/purchase/inbound_order',
          icon: '',
          sort: 2
        },
        {
          id: 23,
          permissionName: '质检管理',
          permissionCode: 'quality',
          parentId: 0,
          type: 1,
          url: '/quality',
          icon: 'el-icon-check',
          sort: 4
        },
        {
          id: 24,
          permissionName: '质检单管理',
          permissionCode: 'quality_inspection',
          parentId: 23,
          type: 2,
          url: '/quality/inspection',
          icon: '',
          sort: 1
        },
        {
          id: 25,
          permissionName: '生产管理',
          permissionCode: 'production',
          parentId: 0,
          type: 1,
          url: '/production',
          icon: 'el-icon-s-operation',
          sort: 5
        },
        {
          id: 26,
          permissionName: '生产订单管理',
          permissionCode: 'production_order',
          parentId: 25,
          type: 2,
          url: '/production/order',
          icon: '',
          sort: 1
        },
        {
          id: 32,
          permissionName: '库存管理',
          permissionCode: 'inventory',
          parentId: 0,
          type: 1,
          url: '/inventory',
          icon: 'el-icon-s-finance',
          sort: 7
        },
        {
          id: 33,
          permissionName: '库存信息管理',
          permissionCode: 'inventory_info',
          parentId: 32,
          type: 2,
          url: '/inventory/info',
          icon: '',
          sort: 1
        },
        {
          id: 35,
          permissionName: '调拨管理',
          permissionCode: 'transfer',
          parentId: 0,
          type: 1,
          url: '/transfer',
          icon: 'el-icon-s-flag',
          sort: 8
        },
        {
          id: 36,
          permissionName: '调拨单管理',
          permissionCode: 'transfer_order',
          parentId: 35,
          type: 2,
          url: '/transfer/order',
          icon: '',
          sort: 1
        },
        {
          id: 37,
          permissionName: '统计管理',
          permissionCode: 'statistics',
          parentId: 0,
          type: 1,
          url: '/statistics',
          icon: 'el-icon-data-analysis',
          sort: 9
        },
        {
          id: 38,
          permissionName: '入库统计',
          permissionCode: 'inbound_statistics',
          parentId: 37,
          type: 2,
          url: '/statistics/inbound',
          icon: '',
          sort: 1
        },
        {
          id: 39,
          permissionName: '出库统计',
          permissionCode: 'outbound_statistics',
          parentId: 37,
          type: 2,
          url: '/statistics/outbound',
          icon: '',
          sort: 2
        }
      ]
      this.$store.commit('setMenus', menuList)
      this.permissions = menuList.map(menu => menu.permissionCode)
    }
  },
  async mounted() {
    // 初始化默认菜单
    this.activeMenu = this.$route.path
    await this.getMenuList()
  },
  watch: {
    $route(to) {
      this.activeMenu = to.path
    }
  }
}
</script>

<style scoped>
.home-container {
  display: flex;
  height: 100vh;
  overflow: hidden;
}

.sidebar {
  width: 200px;
  background-color: transparent;
  color: #303133;
  transition: width 0.3s;
  border-right: 1px solid #e4e7ed;
}

.sidebar.collapsed {
  width: 64px;
}

.logo {
  padding: 20px;
  text-align: center;
  border-bottom: 1px solid #e4e7ed;
}

.logo h3 {
  margin: 0;
  font-size: 16px;
  font-weight: 600;
  color: #303133;
}

.el-menu-vertical-demo {
  border-right: none;
}

.el-menu {
  background-color: transparent;
  color: #303133;
}

.el-menu-item {
  color: #606266;
  font-weight: 500;
}

.el-menu-item:hover,
.el-menu-item.is-active {
  color: #409eff;
  background-color: #ecf5ff;
}

.el-sub-menu__title {
  color: #606266;
  font-weight: 500;
}

.el-sub-menu__title:hover {
  color: #409eff;
  background-color: #ecf5ff;
}

.main-content {
  flex: 1;
  display: flex;
  flex-direction: column;
  overflow: hidden;
}

.header {
  height: 60px;
  background-color: white;
  border-bottom: 1px solid #e4e7ed;
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 0 20px;
}

.header-left {
  display: flex;
  align-items: center;
}

.header-right {
  display: flex;
  align-items: center;
}

.user-info {
  display: flex;
  align-items: center;
  cursor: pointer;
}

.user-info span {
  margin-left: 10px;
}

.content {
  flex: 1;
  padding: 20px;
  overflow-y: auto;
  background-color: #f5f7fa;
}
</style>