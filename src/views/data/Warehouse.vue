<template>
  <div class="warehouse-container">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>仓库管理</span>
          <el-button type="primary" @click="handleAdd">添加仓库</el-button>
        </div>
      </template>
      <el-form :inline="true" :model="searchForm" class="search-form">
        <el-form-item label="仓库名称">
          <el-input v-model="searchForm.warehouseName" placeholder="请输入仓库名称"></el-input>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="handleSearch">查询</el-button>
          <el-button @click="resetForm">重置</el-button>
        </el-form-item>
      </el-form>
      <el-table :data="warehouseList" style="width: 100%">
        <el-table-column prop="id" label="ID" width="80"></el-table-column>
        <el-table-column prop="warehouseName" label="仓库名称"></el-table-column>
        <el-table-column prop="address" label="地址"></el-table-column>
        <el-table-column prop="manager" label="负责人"></el-table-column>
        <el-table-column prop="phone" label="联系电话"></el-table-column>
        <el-table-column prop="status" label="状态" width="80">
          <template #default="scope">
            <el-tag :type="scope.row.status === 1 ? 'success' : 'danger'">
              {{ scope.row.status === 1 ? '启用' : '禁用' }}
            </el-tag>
          </template>
        </el-table-column>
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
    
    <!-- 添加/编辑仓库对话框 -->
    <el-dialog :title="dialogTitle" v-model="dialogVisible" width="500px">
      <el-form :model="warehouseForm" :rules="rules" ref="warehouseFormRef">
        <el-form-item prop="warehouseName">
          <el-input v-model="warehouseForm.warehouseName" placeholder="请输入仓库名称"></el-input>
        </el-form-item>
        <el-form-item prop="address">
          <el-input v-model="warehouseForm.address" placeholder="请输入地址"></el-input>
        </el-form-item>
        <el-form-item prop="manager">
          <el-input v-model="warehouseForm.manager" placeholder="请输入负责人"></el-input>
        </el-form-item>
        <el-form-item prop="phone">
          <el-input v-model="warehouseForm.phone" placeholder="请输入联系电话"></el-input>
        </el-form-item>
        <el-form-item prop="status">
          <el-switch v-model="warehouseForm.status" active-value="1" inactive-value="0"></el-switch>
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
import { warehouseApi } from '../../api'

export default {
  name: 'Warehouse',
  data() {
    return {
      searchForm: {
        warehouseName: ''
      },
      warehouseList: [],
      page: 1,
      limit: 10,
      total: 0,
      dialogVisible: false,
      dialogTitle: '添加仓库',
      warehouseForm: {
        id: '',
        warehouseName: '',
        address: '',
        manager: '',
        phone: '',
        status: 1
      },
      rules: {
        warehouseName: [
          { required: true, message: '请输入仓库名称', trigger: 'blur' }
        ],
        address: [
          { required: true, message: '请输入地址', trigger: 'blur' }
        ],
        manager: [
          { required: true, message: '请输入负责人', trigger: 'blur' }
        ],
        phone: [
          { required: true, message: '请输入联系电话', trigger: 'blur' }
        ]
      }
    }
  },
  methods: {
    async getWarehouseList() {
      try {
        const response = await warehouseApi.getWarehouseList({ page: this.page, limit: this.limit, warehouseName: this.searchForm.warehouseName })
        if (response.code === 200) {
          this.warehouseList = response.data
          this.total = response.total
        }
      } catch (error) {
        console.error('获取仓库列表失败', error)
      }
    },
    handleSearch() {
      this.page = 1
      this.getWarehouseList()
    },
    resetForm() {
      this.searchForm = {
        warehouseName: ''
      }
      this.page = 1
      this.getWarehouseList()
    },
    handleSizeChange(size) {
      this.limit = size
      this.getWarehouseList()
    },
    handleCurrentChange(current) {
      this.page = current
      this.getWarehouseList()
    },
    handleAdd() {
      this.dialogTitle = '添加仓库'
      this.warehouseForm = {
        id: '',
        warehouseName: '',
        address: '',
        manager: '',
        phone: '',
        status: 1
      }
      this.dialogVisible = true
    },
    handleEdit(row) {
      this.dialogTitle = '编辑仓库'
      this.warehouseForm = { ...row }
      this.dialogVisible = true
    },
    async handleSubmit() {
      const { validate } = this.$refs.warehouseFormRef
      validate(async (valid) => {
        if (valid) {
          try {
            let response
            if (this.warehouseForm.id) {
              response = await warehouseApi.updateWarehouse(this.warehouseForm)
            } else {
              response = await warehouseApi.addWarehouse(this.warehouseForm)
            }
            if (response.code === 200) {
              this.$message.success(response.message)
              this.dialogVisible = false
              this.getWarehouseList()
            } else {
              this.$message.error(response.message)
            }
          } catch (error) {
            console.error('保存仓库失败', error)
            this.$message.error('保存失败')
          }
        }
      })
    },
    async handleDelete(id) {
      this.$confirm('确定要删除该仓库吗？', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(async () => {
        try {
          const response = await warehouseApi.deleteWarehouse(id)
          if (response.code === 200) {
            this.$message.success(response.message)
            this.getWarehouseList()
          } else {
            this.$message.error(response.message)
          }
        } catch (error) {
          console.error('删除仓库失败', error)
          this.$message.error('删除失败')
        }
      }).catch(() => {
        // 取消删除
      })
    }
  },
  mounted() {
    this.getWarehouseList()
  }
}
</script>

<style scoped>
.warehouse-container {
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