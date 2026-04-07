<template>
  <div class="inventory-info-container">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>库存信息管理</span>
        </div>
      </template>
      <el-form :inline="true" :model="searchForm" class="search-form">
        <el-form-item label="物料名称">
          <el-input v-model="searchForm.materialName" placeholder="请输入物料名称"></el-input>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="handleSearch">查询</el-button>
          <el-button @click="resetForm">重置</el-button>
        </el-form-item>
      </el-form>
      <el-table :data="inventoryList" style="width: 100%">
        <el-table-column prop="id" label="ID" width="80"></el-table-column>
        <el-table-column prop="materialName" label="物料名称"></el-table-column>
        <el-table-column prop="specification" label="规格"></el-table-column>
        <el-table-column prop="unit" label="单位"></el-table-column>
        <el-table-column prop="warehouseName" label="仓库"></el-table-column>
        <el-table-column prop="locationName" label="货位"></el-table-column>
        <el-table-column prop="quantity" label="数量"></el-table-column>
        <el-table-column prop="createTime" label="创建时间" width="180"></el-table-column>
        <el-table-column label="操作" width="150">
          <template #default="scope">
            <el-button type="primary" size="small" @click="handleEdit(scope.row)">编辑</el-button>
            <el-button type="danger" size="small" @click="handleDelete(scope.row.id)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
      <div class="pagination-container">
        <el-pagination
          @size-change="handleSizeChange"
          @current-change="handleCurrentChange"
          :current-page="page"
          :page-sizes="[10, 20, 50, 100]"
          :page-size="limit"
          layout="total, sizes, prev, pager, next, jumper"
          :total="total"
        ></el-pagination>
      </div>
    </el-card>
    
    <!-- 编辑库存信息对话框 -->
    <el-dialog :title="dialogTitle" v-model="dialogVisible" width="600px">
      <el-form :model="inventoryForm" :rules="rules" ref="inventoryFormRef">
        <el-form-item prop="materialId">
          <el-select v-model="inventoryForm.materialId" placeholder="请选择物料" @change="handleMaterialChange">
            <el-option v-for="material in materials" :key="material.id" :label="material.materialName" :value="material.id"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item prop="warehouseId">
          <el-select v-model="inventoryForm.warehouseId" placeholder="请选择仓库">
            <el-option v-for="warehouse in warehouses" :key="warehouse.id" :label="warehouse.warehouseName" :value="warehouse.id"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item prop="locationId">
          <el-select v-model="inventoryForm.locationId" placeholder="请选择货位">
            <el-option v-for="location in locations" :key="location.id" :label="location.locationName" :value="location.id"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item prop="quantity">
          <el-input v-model.number="inventoryForm.quantity" type="number" placeholder="请输入数量"></el-input>
        </el-form-item>
      </el-form>
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="dialogVisible = false">取消</el-button>
          <el-button type="primary" @click="handleSubmit">确定</el-button>
        </span>
      </template>
    </el-dialog>
  </div>
</template>

<script>
import { materialApi, warehouseApi, inventoryApi } from '../../api'

export default {
  name: 'InventoryInfo',
  data() {
    return {
      searchForm: {
        materialName: ''
      },
      inventoryList: [],
      page: 1,
      limit: 10,
      total: 0,
      dialogVisible: false,
      dialogTitle: '编辑库存信息',
      inventoryForm: {
        id: '',
        materialId: '',
        warehouseId: '',
        locationId: '',
        quantity: 0
      },
      rules: {
        materialId: [
          { required: true, message: '请选择物料', trigger: 'blur' }
        ],
        warehouseId: [
          { required: true, message: '请选择仓库', trigger: 'blur' }
        ],
        locationId: [
          { required: true, message: '请选择货位', trigger: 'blur' }
        ],
        quantity: [
          { required: true, message: '请输入数量', trigger: 'blur' }
        ]
      },
      materials: [],
      warehouses: [],
      locations: []
    }
  },
  methods: {
    async getInventoryList() {
      try {
        const response = await inventoryApi.getInventoryList({
          page: this.page,
          limit: this.limit,
          materialName: this.searchForm.materialName
        })
        if (response.code === 200) {
          this.inventoryList = response.data
          this.total = response.total
        } else {
          this.$message.error('获取库存信息列表失败')
        }
      } catch (error) {
        console.error('获取库存信息列表失败', error)
        this.$message.error('获取库存信息列表失败')
      }
    },
    handleSearch() {
      this.page = 1
      this.getInventoryList()
    },
    resetForm() {
      this.searchForm = {
        materialName: ''
      }
      this.page = 1
      this.getInventoryList()
    },
    handleSizeChange(size) {
      this.limit = size
      this.getInventoryList()
    },
    handleCurrentChange(current) {
      this.page = current
      this.getInventoryList()
    },
    handleEdit(row) {
      this.dialogTitle = '编辑库存信息'
      this.inventoryForm = { ...row }
      this.dialogVisible = true
    },
    handleMaterialChange() {
      const material = this.materials.find(m => m.id === this.inventoryForm.materialId)
      if (material) {
        this.inventoryForm.materialName = material.materialName
        this.inventoryForm.specification = material.specification
        this.inventoryForm.unit = material.unit
      }
    },
    async handleSubmit() {
      const { validate } = this.$refs.inventoryFormRef
      validate(async (valid) => {
        if (valid) {
          try {
            let response
            if (this.inventoryForm.id) {
              // 更新库存信息
              response = await inventoryApi.updateInventory(this.inventoryForm)
            } else {
              // 添加库存信息
              response = await inventoryApi.addInventory(this.inventoryForm)
            }
            if (response.code === 200) {
              this.$message.success(response.message || '保存成功')
              this.dialogVisible = false
              this.getInventoryList()
            } else {
              this.$message.error(response.message || '保存失败')
            }
          } catch (error) {
            console.error('保存库存信息失败', error)
            this.$message.error('保存失败')
          }
        }
      })
    },
    async handleDelete(id) {
      this.$confirm('确定要删除该库存信息吗？', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(async () => {
        try {
          const response = await inventoryApi.deleteInventory(id)
          if (response.code === 200) {
            this.$message.success(response.message || '删除成功')
            this.getInventoryList()
          } else {
            this.$message.error(response.message || '删除失败')
          }
        } catch (error) {
          console.error('删除库存信息失败', error)
          this.$message.error('删除失败')
        }
      }).catch(() => {
        // 取消删除
      })
    },
    async getMaterials() {
      try {
        const response = await materialApi.getMaterialList({ page: 1, limit: 100 })
        if (response.code === 200) {
          this.materials = response.data
        } else {
          this.$message.error('获取物料列表失败')
        }
      } catch (error) {
        console.error('获取物料列表失败', error)
        this.$message.error('获取物料列表失败')
      }
    },
    async getWarehouses() {
      try {
        const response = await warehouseApi.getWarehouseList({ page: 1, limit: 100 })
        if (response.code === 200) {
          this.warehouses = response.data
        } else {
          this.$message.error('获取仓库列表失败')
        }
      } catch (error) {
        console.error('获取仓库列表失败', error)
        this.$message.error('获取仓库列表失败')
      }
    },
    async getLocations() {
      // 暂时使用模拟数据，等待后端实现货位相关 API
      this.locations = [
        { id: 1, locationName: 'A区01号' },
        { id: 2, locationName: 'A区02号' },
        { id: 3, locationName: 'B区01号' },
        { id: 4, locationName: 'B区02号' }
      ]
    }
  },
  async mounted() {
    await this.getInventoryList()
    await this.getMaterials()
    await this.getWarehouses()
    await this.getLocations()
  }
}
</script>

<style scoped>
.inventory-info-container {
  padding: 20px;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.search-form {
  margin-bottom: 20px;
}

.pagination-container {
  margin-top: 20px;
  display: flex;
  justify-content: flex-end;
}

.dialog-footer {
  display: flex;
  justify-content: flex-end;
}
</style>