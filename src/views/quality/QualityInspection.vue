<template>
  <div class="quality-inspection-container">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>质检单管理</span>
          <el-button type="primary" @click="handleAdd">添加质检单</el-button>
        </div>
      </template>
      <el-form :inline="true" :model="searchForm" class="search-form">
        <el-form-item label="质检单号">
          <el-input v-model="searchForm.inspectionNo" placeholder="请输入质检单号"></el-input>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="handleSearch">查询</el-button>
          <el-button @click="resetForm">重置</el-button>
        </el-form-item>
      </el-form>
      <el-table :data="qualityInspectionList" style="width: 100%">
        <el-table-column prop="id" label="ID" width="80"></el-table-column>
        <el-table-column prop="inspectionNo" label="质检单号"></el-table-column>
        <el-table-column prop="inspectionType" label="质检类型" width="100">
          <template #default="scope">
            <el-tag>{{ scope.row.inspectionType === 1 ? '入库质检' : '出库质检' }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="materialName" label="物料名称"></el-table-column>
        <el-table-column prop="quantity" label="数量"></el-table-column>
        <el-table-column prop="inspector" label="检验员"></el-table-column>
        <el-table-column prop="inspectionStatus" label="检验状态" width="100">
          <template #default="scope">
            <el-tag :type="scope.row.inspectionStatus === 1 ? 'success' : scope.row.inspectionStatus === 2 ? 'danger' : 'warning'">
              {{ scope.row.inspectionStatus === 1 ? '合格' : scope.row.inspectionStatus === 2 ? '不合格' : '待检验' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="result" label="检验结果"></el-table-column>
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
    
    <!-- 添加/编辑质检单对话框 -->
    <el-dialog :title="dialogTitle" v-model="dialogVisible" width="600px">
      <el-form :model="qualityInspectionForm" :rules="rules" ref="qualityInspectionFormRef">
        <el-form-item prop="inspectionNo">
          <el-input v-model="qualityInspectionForm.inspectionNo" placeholder="请输入质检单号"></el-input>
        </el-form-item>
        <el-form-item prop="inspectionType">
          <el-select v-model="qualityInspectionForm.inspectionType" placeholder="请选择质检类型">
            <el-option label="入库质检" value="1"></el-option>
            <el-option label="出库质检" value="2"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item prop="materialId">
          <el-select v-model="qualityInspectionForm.materialId" placeholder="请选择物料" @change="handleMaterialChange">
            <el-option v-for="material in materials" :key="material.id" :label="material.materialName" :value="material.id"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item prop="quantity">
          <el-input v-model.number="qualityInspectionForm.quantity" type="number" placeholder="请输入数量"></el-input>
        </el-form-item>
        <el-form-item prop="inspector">
          <el-input v-model="qualityInspectionForm.inspector" placeholder="请输入检验员"></el-input>
        </el-form-item>
        <el-form-item prop="inspectionStatus">
          <el-select v-model="qualityInspectionForm.inspectionStatus" placeholder="请选择检验状态">
            <el-option label="待检验" value="0"></el-option>
            <el-option label="合格" value="1"></el-option>
            <el-option label="不合格" value="2"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item prop="result">
          <el-input v-model="qualityInspectionForm.result" type="textarea" placeholder="请输入检验结果"></el-input>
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
import { materialApi, qualityInspectionApi } from '../../api'

export default {
  name: 'QualityInspection',
  data() {
    return {
      searchForm: {
        inspectionNo: ''
      },
      qualityInspectionList: [],
      page: 1,
      limit: 10,
      total: 0,
      dialogVisible: false,
      dialogTitle: '添加质检单',
      qualityInspectionForm: {
        id: '',
        inspectionNo: '',
        inspectionType: 1,
        materialId: '',
        quantity: 0,
        inspector: '',
        inspectionStatus: 0,
        result: ''
      },
      rules: {
        inspectionNo: [
          { required: true, message: '请输入质检单号', trigger: 'blur' }
        ],
        inspectionType: [
          { required: true, message: '请选择质检类型', trigger: 'blur' }
        ],
        materialId: [
          { required: true, message: '请选择物料', trigger: 'blur' }
        ],
        quantity: [
          { required: true, message: '请输入数量', trigger: 'blur' }
        ],
        inspector: [
          { required: true, message: '请输入检验员', trigger: 'blur' }
        ],
        inspectionStatus: [
          { required: true, message: '请选择检验状态', trigger: 'blur' }
        ]
      },
      materials: []
    }
  },
  methods: {
    async getQualityInspectionList() {
      try {
        const response = await qualityInspectionApi.getQualityInspectionList({
          page: this.page,
          limit: this.limit,
          inspectionNo: this.searchForm.inspectionNo
        })
        if (response.code === 200) {
          this.qualityInspectionList = response.data
          this.total = response.total
        } else {
          this.$message.error('获取质检单列表失败')
        }
      } catch (error) {
        console.error('获取质检单列表失败', error)
        this.$message.error('获取质检单列表失败')
      }
    },
    handleSearch() {
      this.page = 1
      this.getQualityInspectionList()
    },
    resetForm() {
      this.searchForm = {
        inspectionNo: ''
      }
      this.page = 1
      this.getQualityInspectionList()
    },
    handleSizeChange(size) {
      this.limit = size
      this.getQualityInspectionList()
    },
    handleCurrentChange(current) {
      this.page = current
      this.getQualityInspectionList()
    },
    handleAdd() {
      this.dialogTitle = '添加质检单'
      this.qualityInspectionForm = {
        id: '',
        inspectionNo: '',
        inspectionType: 1,
        materialId: '',
        quantity: 0,
        inspector: '',
        inspectionStatus: 0,
        result: ''
      }
      this.dialogVisible = true
    },
    handleEdit(row) {
      this.dialogTitle = '编辑质检单'
      this.qualityInspectionForm = { ...row }
      this.dialogVisible = true
    },
    handleMaterialChange() {
      const material = this.materials.find(m => m.id === this.qualityInspectionForm.materialId)
      if (material) {
        this.qualityInspectionForm.materialName = material.materialName
      }
    },
    async handleSubmit() {
      const { validate } = this.$refs.qualityInspectionFormRef
      validate(async (valid) => {
        if (valid) {
          try {
            let response
            if (this.qualityInspectionForm.id) {
              // 更新质检单
              response = await qualityInspectionApi.updateQualityInspection(this.qualityInspectionForm)
            } else {
              // 添加质检单
              response = await qualityInspectionApi.addQualityInspection(this.qualityInspectionForm)
            }
            if (response.code === 200) {
              this.$message.success(response.message || '保存成功')
              this.dialogVisible = false
              this.getQualityInspectionList()
            } else {
              this.$message.error(response.message || '保存失败')
            }
          } catch (error) {
            console.error('保存质检单失败', error)
            this.$message.error('保存失败')
          }
        }
      })
    },
    async handleDelete(id) {
      this.$confirm('确定要删除该质检单吗？', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(async () => {
        try {
          const response = await qualityInspectionApi.deleteQualityInspection(id)
          if (response.code === 200) {
            this.$message.success(response.message || '删除成功')
            this.getQualityInspectionList()
          } else {
            this.$message.error(response.message || '删除失败')
          }
        } catch (error) {
          console.error('删除质检单失败', error)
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
    }
  },
  async mounted() {
    await this.getQualityInspectionList()
    await this.getMaterials()
  }
}
</script>

<style scoped>
.quality-inspection-container {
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