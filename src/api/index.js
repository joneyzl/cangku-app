import axios from 'axios'

const api = axios.create({
  baseURL: '/api',
  timeout: 10000
})

// 请求拦截器
api.interceptors.request.use(
  config => {
    const token = localStorage.getItem('token')
    if (token) {
      config.headers.Authorization = `Bearer ${token}`
    }
    return config
  },
  error => {
    return Promise.reject(error)
  }
)

// 响应拦截器
api.interceptors.response.use(
  response => {
    return response.data
  },
  error => {
    if (error.response && error.response.status === 401) {
      // 未授权，跳转到登录页
      window.location.href = '/login'
    } else if (error.message.includes('Network Error')) {
      // 网络错误，显示友好提示
      console.error('网络错误，请检查后端服务是否正常运行')
    }
    return Promise.reject(error)
  }
)

// 登录相关接口
export const loginApi = {
  login: (params) => api.post('/login', params),
  logout: () => api.post('/logout')
}

// 用户相关接口
export const userApi = {
  getUserInfo: () => api.get('/user/info'),
  getUserList: (params) => api.get('/user/list', { params }),
  addUser: (data) => api.post('/user/add', data),
  updateUser: (data) => api.put('/user/update', data),
  deleteUser: (id) => api.delete(`/user/delete/${id}`),
  getRoles: () => api.get('/user/roles')
}

// 角色相关接口
export const roleApi = {
  getRoleList: (params) => api.get('/role/list', { params }),
  addRole: (data) => api.post('/role/add', data),
  updateRole: (data) => api.put('/role/update', data),
  deleteRole: (id) => api.delete(`/role/delete/${id}`)
}

// 权限相关接口
export const permissionApi = {
  getPermissionList: () => api.get('/permission/list'),
  getMenuList: () => api.get('/permission/menu')
}

// 物料相关接口
export const materialApi = {
  getMaterialList: (params) => api.get('/material/list', { params }),
  addMaterial: (data) => api.post('/material/add', data),
  updateMaterial: (data) => api.put('/material/update', data),
  deleteMaterial: (id) => api.delete(`/material/delete/${id}`)
}

// 仓库相关接口
export const warehouseApi = {
  getWarehouseList: (params) => api.get('/warehouse/list', { params }),
  addWarehouse: (data) => api.post('/warehouse/add', data),
  updateWarehouse: (data) => api.put('/warehouse/update', data),
  deleteWarehouse: (id) => api.delete(`/warehouse/delete/${id}`)
}

// 生产订单相关接口
export const productionOrderApi = {
  getProductionOrderList: (params) => api.get('/production/order/list', { params }),
  addProductionOrder: (data) => api.post('/production/order/add', data),
  updateProductionOrder: (data) => api.put('/production/order/update', data),
  deleteProductionOrder: (id) => api.delete(`/production/order/delete/${id}`)
}

// 库存相关接口
export const inventoryApi = {
  getInventoryList: (params) => api.get('/inventory/info/list', { params }),
  addInventory: (data) => api.post('/inventory/info/add', data),
  updateInventory: (data) => api.put('/inventory/info/update', data),
  deleteInventory: (id) => api.delete(`/inventory/info/delete/${id}`)
}

// 入库单相关接口
export const inboundOrderApi = {
  getInboundOrderList: (params) => api.get('/purchase/inbound_order/list', { params }),
  addInboundOrder: (data) => api.post('/purchase/inbound_order/add', data),
  updateInboundOrder: (data) => api.put('/purchase/inbound_order/update', data),
  deleteInboundOrder: (id) => api.delete(`/purchase/inbound_order/delete/${id}`)
}

// 质检单相关接口
export const qualityInspectionApi = {
  getQualityInspectionList: (params) => api.get('/quality/inspection/list', { params }),
  addQualityInspection: (data) => api.post('/quality/inspection/add', data),
  updateQualityInspection: (data) => api.put('/quality/inspection/update', data),
  deleteQualityInspection: (id) => api.delete(`/quality/inspection/delete/${id}`)
}

// 调拨单相关接口
export const transferOrderApi = {
  getTransferOrderList: (params) => api.get('/transfer/order/list', { params }),
  addTransferOrder: (data) => api.post('/transfer/order/add', data),
  updateTransferOrder: (data) => api.put('/transfer/order/update', data),
  deleteTransferOrder: (id) => api.delete(`/transfer/order/delete/${id}`)
}

// 统计相关接口
export const statisticsApi = {
  getInboundStatistics: (params) => api.get('/statistics/inbound', { params }),
  getOutboundStatistics: (params) => api.get('/statistics/outbound', { params })
}

export default api