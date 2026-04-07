<template>
  <div class="inbound-order-container">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>入库单管理</span>
          <el-button type="primary" @click="handleAdd">添加入库单</el-button>
        </div>
      </template>
      <el-form :inline="true" :model="searchForm" class="search-form">
        <el-form-item label="入库单号">
          <el-input v-model="searchForm.orderNo" placeholder="请输入入库单号"></el-input>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="handleSearch">查询</el-button>
          <el-button @click="resetForm">重置</el-button>
        </el-form-item>
      </el-form>
      <el-table :data="inboundOrderList" style="width: 100%">
        <el-table-column prop="id" label="ID" width="80"></el-table-column>
        <el-table-column prop="orderNo" label="入库单号"></el-table-column>
        <el-table-column prop="orderType" label="订单类型" width="100">
          <template #default="scope">
            <el-tag>{{ scope.row.orderType === 1 ? '采购入库' : '调拨入库' }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="supplierName" label="供应商"></el-table-column>
        <el-table-column prop="warehouseName" label="仓库"></el-table-column>
        <el-table-column prop="totalAmount" label="总金额"></el-table-column>
        <el-table-column prop="status" label="状态" width="80">
          <template #default="scope">
            <el-tag :type="scope.row.status === 1 ? 'success' : 'danger'">
              {{ scope.row.status === 1 ? '已入库' : '未入库' }}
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
    
    <!-- 添加/编辑入库单对话框 -->
    <el-dialog :title="dialogTitle" v-model="dialogVisible" width="800px">
      <el-form :model="inboundOrderForm" :rules="rules" ref="inboundOrderFormRef">
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item prop="orderNo">
              <el-input v-model="inboundOrderForm.orderNo" placeholder="请输入入库单号"></el-input>
            </el-form-item>
            <el-form-item prop="orderType">
              <el-select v-model="inboundOrderForm.orderType" placeholder="请选择订单类型">
                <el-option label="采购入库" value="1"></el-option>
                <el-option label="调拨入库" value="2"></el-option>
              </el-select>
            </el-form-item>
            <el-form-item prop="supplierId">
              <el-select v-model="inboundOrderForm.supplierId" placeholder="请选择供应商">
                <el-option v-for="supplier in suppliers" :key="supplier.id" :label="supplier.supplierName" :value="supplier.id"></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item prop="warehouseId">
              <el-select v-model="inboundOrderForm.warehouseId" placeholder="请选择仓库">
                <el-option v-for="warehouse in warehouses" :key="warehouse.id" :label="warehouse.warehouseName" :value="warehouse.id"></el-option>
              </el-select>
            </el-form-item>
            <el-form-item prop="status">
              <el-switch v-model="inboundOrderForm.status" active-value="1" inactive-value="0"></el-switch>
            </el-form-item>
          </el-col>
        </el-row>
        
        <!-- 入库单详情 -->
        <el-form-item label="入库单详情">
          <el-table :data="inboundOrderForm.details" style="width: 100%" border>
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
import { materialApi, warehouseApi, inboundOrderApi } from '../../api'

export default {
  name: 'InboundOrder',
  data() {
    return {
      searchForm: {
        orderNo: ''
      },
      inboundOrderList: [],
      page: 1,
      limit: 10,
      total: 0,
      dialogVisible: false,
      dialogTitle: '添加入库单',
      inboundOrderForm: {
        id: '',
        orderNo: '',
        orderType: 1,
        supplierId: '',
        warehouseId: '',
        totalAmount: 0,
        status: 1,
        details: []
      },
      rules: {
        orderNo: [
          { required: true, message: '请输入入库单号', trigger: 'blur' }
        ],
        orderType: [
          { required: true, message: '请选择订单类型', trigger: 'blur' }
        ],
        warehouseId: [
          { required: true, message: '请选择仓库', trigger: 'blur' }
        ]
      },
      materials: [],
      suppliers: [],
      warehouses: []
    }
  },
  methods: {
    async getInboundOrderList() {
      try {
        const response = await inboundOrderApi.getInboundOrderList({
          page: this.page,
          limit: this.limit,
          orderNo: this.searchForm.orderNo
        })
        if (response.code === 200) {
          this.inboundOrderList = response.data
          this.total = response.total
        } else {
          this.$message.error('获取入库单列表失败')
        }
      } catch (error) {
        console.error('获取入库单列表失败', error)
        this.$message.error('获取入库单列表失败')
      }
    },
    handleSearch() {
      this.page = 1
      this.getInboundOrderList()
    },
    resetForm() {
      this.searchForm = {
        orderNo: ''
      }
      this.page = 1
      this.getInboundOrderList()
    },
    handleSizeChange(size) {
      this.limit = size
      this.getInboundOrderList()
    },
    handleCurrentChange(current) {
      this.page = current
      this.getInboundOrderList()
    },
    handleAdd() {
      this.dialogTitle = '添加入库单'
      this.inboundOrderForm = {
        id: '',
        orderNo: '',
        orderType: 1,
        supplierId: '',
        warehouseId: '',
        totalAmount: 0,
        status: 1,
        details: []
      }
      this.dialogVisible = true
    },
    handleEdit(row) {
      this.dialogTitle = '编辑入库单'
      this.inboundOrderForm = { ...row }
      this.dialogVisible = true
    },
    handleAddDetail() {
      this.inboundOrderForm.details.push({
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
      this.inboundOrderForm.details.splice(index, 1)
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
      this.inboundOrderForm.totalAmount = this.inboundOrderForm.details.reduce((total, detail) => {
        return total + (detail.amount || 0)
      }, 0)
    },
    async handleSubmit() {
      const { validate } = this.$refs.inboundOrderFormRef
      validate(async (valid) => {
        if (valid) {
          try {
            let response
            if (this.inboundOrderForm.id) {
              // 更新入库单
              response = await inboundOrderApi.updateInboundOrder(this.inboundOrderForm)
            } else {
              // 添加入库单
              response = await inboundOrderApi.addInboundOrder(this.inboundOrderForm)
            }
            if (response.code === 200) {
              this.$message.success(response.message || '保存成功')
              this.dialogVisible = false
              this.getInboundOrderList()
            } else {
              this.$message.error(response.message || '保存失败')
            }
          } catch (error) {
            console.error('保存入库单失败', error)
            this.$message.error('保存失败')
          }
        }
      })
    },
    async handleDelete(id) {
      this.$confirm('确定要删除该入库单吗？', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(async () => {
        try {
          const response = await inboundOrderApi.deleteInboundOrder(id)
          if (response.code === 200) {
            this.$message.success(response.message || '删除成功')
            this.getInboundOrderList()
          } else {
            this.$message.error(response.message || '删除失败')
          }
        } catch (error) {
          console.error('删除入库单失败', error)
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
    async getSuppliers() {
      // 暂时使用模拟数据，等待后端实现供应商相关 API
      this.suppliers = [
        { id: 1, supplierName: '供应商A' },
        { id: 2, supplierName: '供应商B' }
      ]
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
  async mounted() {
    await this.getInboundOrderList()
    await this.getMaterials()
    await this.getSuppliers()
    await this.getWarehouses()
  }
}
</script>

<style scoped>
.inbound-order-container {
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