<template>
  <div class="transfer-order-container">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>调拨单管理</span>
          <el-button type="primary" @click="handleAdd">添加调拨单</el-button>
        </div>
      </template>
      <el-form :inline="true" :model="searchForm" class="search-form">
        <el-form-item label="调拨单号">
          <el-input v-model="searchForm.transferNo" placeholder="请输入调拨单号"></el-input>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="handleSearch">查询</el-button>
          <el-button @click="resetForm">重置</el-button>
        </el-form-item>
      </el-form>
      <el-table :data="transferOrderList" style="width: 100%">
        <el-table-column prop="id" label="ID" width="80"></el-table-column>
        <el-table-column prop="transferNo" label="调拨单号"></el-table-column>
        <el-table-column prop="transferReason" label="调拨原因"></el-table-column>
        <el-table-column prop="sourceWarehouseName" label="发起仓库"></el-table-column>
        <el-table-column prop="targetWarehouseName" label="目标仓库"></el-table-column>
        <el-table-column prop="totalAmount" label="总金额"></el-table-column>
        <el-table-column prop="transferStatus" label="调拨状态" width="100">
          <template #default="scope">
            <el-tag :type="scope.row.transferStatus === 1 ? 'success' : scope.row.transferStatus === 2 ? 'warning' : 'danger'">
              {{ scope.row.transferStatus === 1 ? '已完成' : scope.row.transferStatus === 2 ? '进行中' : '未开始' }}
            </el-tag>
          </template>
        </el-table-column>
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
    
    <!-- 添加/编辑调拨单对话框 -->
    <el-dialog :title="dialogTitle" v-model="dialogVisible" width="800px">
      <el-form :model="transferOrderForm" :rules="rules" ref="transferOrderFormRef">
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item prop="transferNo">
              <el-input v-model="transferOrderForm.transferNo" placeholder="请输入调拨单号"></el-input>
            </el-form-item>
            <el-form-item prop="transferReason">
              <el-input v-model="transferOrderForm.transferReason" placeholder="请输入调拨原因"></el-input>
            </el-form-item>
            <el-form-item prop="sourceWarehouseId">
              <el-select v-model="transferOrderForm.sourceWarehouseId" placeholder="请选择发起仓库">
                <el-option v-for="warehouse in warehouses" :key="warehouse.id" :label="warehouse.warehouseName" :value="warehouse.id"></el-option>
              </el-select>
            </el-form-item>
            <el-form-item prop="targetWarehouseId">
              <el-select v-model="transferOrderForm.targetWarehouseId" placeholder="请选择目标仓库">
                <el-option v-for="warehouse in warehouses" :key="warehouse.id" :label="warehouse.warehouseName" :value="warehouse.id"></el-option>
              </el-select>
            </el-form-item>
            <el-form-item prop="transferStatus">
              <el-select v-model="transferOrderForm.transferStatus" placeholder="请选择调拨状态">
                <el-option label="未开始" value="0"></el-option>
                <el-option label="进行中" value="1"></el-option>
                <el-option label="已完成" value="2"></el-option>
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        
        <!-- 调拨单详情 -->
        <el-form-item label="调拨单详情">
          <el-table :data="transferOrderForm.details" style="width: 100%" border>
            <el-table-column label="物料" width="200">
              <template #default="scope">
                <el-select v-model="scope.row.materialId" placeholder="请选择物料" @change="handleMaterialChange(scope.row)">
                  <el-option v-for="material in materials" :key="material.id" :label="material.materialName" :value="material.id"></el-option>
                </el-select>
              </template>
            </el-table-column>
            <el-table-column label="规格" width="150">
              <template #default="scope">
                <el-input v-model="scope.row.specification" placeholder="规格" disabled></el-input>
              </template>
            </el-table-column>
            <el-table-column label="单位" width="80">
              <template #default="scope">
                <el-input v-model="scope.row.unit" placeholder="单位" disabled></el-input>
              </template>
            </el-table-column>
            <el-table-column label="数量" width="100">
              <template #default="scope">
                <el-input v-model.number="scope.row.quantity" type="number" placeholder="数量" @change="handleQuantityChange(scope.row)"></el-input>
              </template>
            </el-table-column>
            <el-table-column label="单价" width="100">
              <template #default="scope">
                <el-input v-model.number="scope.row.price" type="number" placeholder="单价" @change="handlePriceChange(scope.row)"></el-input>
              </template>
            </el-table-column>
            <el-table-column label="金额" width="100">
              <template #default="scope">
                <el-input v-model="scope.row.amount" placeholder="金额" disabled></el-input>
              </template>
            </el-table-column>
            <el-table-column label="操作" width="80">
              <template #default="scope">
                <el-button type="danger" size="small" @click="handleRemoveDetail(scope.$index)">删除</el-button>
              </template>
            </el-table-column>
          </el-table>
          <el-button type="primary" @click="handleAddDetail">添加明细</el-button>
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
import { transferOrderApi, materialApi, warehouseApi } from '../../api'

export default {
  name: 'TransferOrder',
  data() {
    return {
      searchForm: {
        transferNo: ''
      },
      transferOrderList: [],
      page: 1,
      limit: 10,
      total: 0,
      dialogVisible: false,
      dialogTitle: '添加调拨单',
      transferOrderForm: {
        id: '',
        transferNo: '',
        transferReason: '',
        sourceWarehouseId: '',
        targetWarehouseId: '',
        totalAmount: 0,
        transferStatus: 0,
        details: []
      },
      rules: {
        transferNo: [
          { required: true, message: '请输入调拨单号', trigger: 'blur' }
        ],
        sourceWarehouseId: [
          { required: true, message: '请选择发起仓库', trigger: 'blur' }
        ],
        targetWarehouseId: [
          { required: true, message: '请选择目标仓库', trigger: 'blur' }
        ]
      },
      materials: [],
      warehouses: []
    }
  },
  methods: {
    async getTransferOrderList() {
      try {
        const response = await transferOrderApi.getTransferOrderList({
          page: this.page,
          limit: this.limit,
          transferNo: this.searchForm.transferNo
        })
        if (response.code === 200) {
          this.transferOrderList = response.data
          this.total = response.total
        } else {
          this.$message.error('获取调拨单列表失败')
        }
      } catch (error) {
        console.error('获取调拨单列表失败', error)
        this.$message.error('获取调拨单列表失败')
      }
    },
    handleSearch() {
      this.page = 1
      this.getTransferOrderList()
    },
    resetForm() {
      this.searchForm = {
        transferNo: ''
      }
      this.page = 1
      this.getTransferOrderList()
    },
    handleSizeChange(size) {
      this.limit = size
      this.getTransferOrderList()
    },
    handleCurrentChange(current) {
      this.page = current
      this.getTransferOrderList()
    },
    handleAdd() {
      this.dialogTitle = '添加调拨单'
      this.transferOrderForm = {
        id: '',
        transferNo: '',
        transferReason: '',
        sourceWarehouseId: '',
        targetWarehouseId: '',
        totalAmount: 0,
        transferStatus: 0,
        details: []
      }
      this.dialogVisible = true
    },
    handleEdit(row) {
      this.dialogTitle = '编辑调拨单'
      this.transferOrderForm = { ...row, details: row.details || [] }
      this.dialogVisible = true
    },
    handleAddDetail() {
      this.transferOrderForm.details.push({
        materialId: '',
        materialName: '',
        specification: '',
        unit: '',
        quantity: 0,
        price: 0,
        amount: 0
      })
    },
    handleRemoveDetail(index) {
      this.transferOrderForm.details.splice(index, 1)
      this.calculateTotalAmount()
    },
    handleMaterialChange(row) {
      const material = this.materials.find(m => m.id === row.materialId)
      if (material) {
        row.materialName = material.materialName
        row.specification = material.specification
        row.unit = material.unit
        row.price = material.price
        row.amount = row.quantity * row.price
        this.calculateTotalAmount()
      }
    },
    handleQuantityChange(row) {
      row.amount = row.quantity * row.price
      this.calculateTotalAmount()
    },
    handlePriceChange(row) {
      row.amount = row.quantity * row.price
      this.calculateTotalAmount()
    },
    calculateTotalAmount() {
      this.transferOrderForm.totalAmount = this.transferOrderForm.details.reduce((total, detail) => {
        return total + (detail.amount || 0)
      }, 0)
    },
    async handleSubmit() {
      const { validate } = this.$refs.transferOrderFormRef
      validate(async (valid) => {
        if (valid) {
          try {
            let response
            if (this.transferOrderForm.id) {
              // 更新调拨单
              response = await transferOrderApi.updateTransferOrder(this.transferOrderForm)
            } else {
              // 添加调拨单
              response = await transferOrderApi.addTransferOrder(this.transferOrderForm)
            }
            if (response.code === 200) {
              this.$message.success(response.message || '保存成功')
              this.dialogVisible = false
              this.getTransferOrderList()
            } else {
              this.$message.error(response.message || '保存失败')
            }
          } catch (error) {
            console.error('保存调拨单失败', error)
            this.$message.error('保存失败')
          }
        }
      })
    },
    async handleDelete(id) {
      this.$confirm('确定要删除该调拨单吗？', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(async () => {
        try {
          const response = await transferOrderApi.deleteTransferOrder(id)
          if (response.code === 200) {
            this.$message.success('删除成功')
            this.getTransferOrderList()
          } else {
            this.$message.error(response.message || '删除失败')
          }
        } catch (error) {
          console.error('删除调拨单失败', error)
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
    }
  },
  mounted() {
    this.getTransferOrderList()
    this.getMaterials()
    this.getWarehouses()
  }
}
</script>

<style scoped>
.transfer-order-container {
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