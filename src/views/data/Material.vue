<template>
  <div class="material-container">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>物料管理</span>
          <el-button type="primary" @click="handleAdd">添加物料</el-button>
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
      <el-table :data="materialList" style="width: 100%">
        <el-table-column prop="id" label="ID" width="80"></el-table-column>
        <el-table-column prop="materialCode" label="物料编码"></el-table-column>
        <el-table-column prop="materialName" label="物料名称"></el-table-column>
        <el-table-column prop="categoryName" label="物料分类"></el-table-column>
        <el-table-column prop="groupName" label="物料组"></el-table-column>
        <el-table-column prop="specification" label="规格"></el-table-column>
        <el-table-column prop="unit" label="单位"></el-table-column>
        <el-table-column prop="price" label="单价"></el-table-column>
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
    
    <!-- 添加/编辑物料对话框 -->
    <el-dialog :title="dialogTitle" v-model="dialogVisible" width="500px">
      <el-form :model="materialForm" :rules="rules" ref="materialFormRef">
        <el-form-item prop="materialCode">
          <el-input v-model="materialForm.materialCode" placeholder="请输入物料编码"></el-input>
        </el-form-item>
        <el-form-item prop="materialName">
          <el-input v-model="materialForm.materialName" placeholder="请输入物料名称"></el-input>
        </el-form-item>
        <el-form-item prop="categoryId">
          <el-select v-model="materialForm.categoryId" placeholder="请选择物料分类">
            <el-option v-for="category in categories" :key="category.id" :label="category.categoryName" :value="category.id"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item prop="groupId">
          <el-select v-model="materialForm.groupId" placeholder="请选择物料组">
            <el-option v-for="group in groups" :key="group.id" :label="group.groupName" :value="group.id"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item prop="specification">
          <el-input v-model="materialForm.specification" placeholder="请输入规格"></el-input>
        </el-form-item>
        <el-form-item prop="unit">
          <el-input v-model="materialForm.unit" placeholder="请输入单位"></el-input>
        </el-form-item>
        <el-form-item prop="price">
          <el-input v-model.number="materialForm.price" type="number" placeholder="请输入单价"></el-input>
        </el-form-item>
        <el-form-item prop="minStock">
          <el-input v-model.number="materialForm.minStock" type="number" placeholder="请输入最小库存"></el-input>
        </el-form-item>
        <el-form-item prop="maxStock">
          <el-input v-model.number="materialForm.maxStock" type="number" placeholder="请输入最大库存"></el-input>
        </el-form-item>
        <el-form-item prop="status">
          <el-switch v-model="materialForm.status" active-value="1" inactive-value="0"></el-switch>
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
import { materialApi } from '../../api'

export default {
  name: 'Material',
  data() {
    return {
      searchForm: {
        materialName: ''
      },
      materialList: [],
      page: 1,
      limit: 10,
      total: 0,
      dialogVisible: false,
      dialogTitle: '添加物料',
      materialForm: {
        id: '',
        materialCode: '',
        materialName: '',
        categoryId: '',
        groupId: '',
        specification: '',
        unit: '',
        price: 0,
        minStock: 0,
        maxStock: 0,
        status: 1
      },
      rules: {
        materialCode: [
          { required: true, message: '请输入物料编码', trigger: 'blur' }
        ],
        materialName: [
          { required: true, message: '请输入物料名称', trigger: 'blur' }
        ],
        unit: [
          { required: true, message: '请输入单位', trigger: 'blur' }
        ]
      },
      categories: [],
      groups: []
    }
  },
  methods: {
    async getMaterialList() {
      try {
        const response = await materialApi.getMaterialList({ page: this.page, limit: this.limit, materialName: this.searchForm.materialName })
        if (response.code === 200) {
          this.materialList = response.data
          this.total = response.total
        }
      } catch (error) {
        console.error('获取物料列表失败', error)
        this.$message.error('获取物料列表失败')
        // 使用模拟数据作为 fallback
        this.useMockMaterialData()
      }
    },
    useMockMaterialData() {
      // 使用模拟数据作为 fallback
      this.materialList = [
        {
          id: 1,
          materialCode: 'MAT001',
          materialName: '原材料A',
          categoryName: '原材料',
          groupName: '电子组',
          specification: '10mm',
          unit: '个',
          price: 10.00,
          status: 1
        },
        {
          id: 2,
          materialCode: 'MAT002',
          materialName: '半成品B',
          categoryName: '半成品',
          groupName: '机械组',
          specification: '20mm',
          unit: '个',
          price: 20.00,
          status: 1
        },
        {
          id: 3,
          materialCode: 'MAT003',
          materialName: '成品C',
          categoryName: '成品',
          groupName: '包装组',
          specification: '30mm',
          unit: '个',
          price: 30.00,
          status: 1
        }
      ]
      this.total = this.materialList.length
    },
    handleSearch() {
      this.page = 1
      this.getMaterialList()
    },
    resetForm() {
      this.searchForm = {
        materialName: ''
      }
      this.page = 1
      this.getMaterialList()
    },
    handleSizeChange(size) {
      this.limit = size
      this.getMaterialList()
    },
    handleCurrentChange(current) {
      this.page = current
      this.getMaterialList()
    },
    handleAdd() {
      this.dialogTitle = '添加物料'
      this.materialForm = {
        id: '',
        materialCode: '',
        materialName: '',
        categoryId: '',
        groupId: '',
        specification: '',
        unit: '',
        price: 0,
        minStock: 0,
        maxStock: 0,
        status: 1
      }
      this.dialogVisible = true
    },
    handleEdit(row) {
      this.dialogTitle = '编辑物料'
      this.materialForm = { ...row }
      this.dialogVisible = true
    },
    async handleSubmit() {
      const { validate } = this.$refs.materialFormRef
      validate(async (valid) => {
        if (valid) {
          try {
            let response
            if (this.materialForm.id) {
              response = await materialApi.updateMaterial(this.materialForm)
            } else {
              response = await materialApi.addMaterial(this.materialForm)
            }
            if (response.code === 200) {
              this.$message.success(response.message)
              this.dialogVisible = false
              this.getMaterialList()
            } else {
              this.$message.error(response.message)
            }
          } catch (error) {
            console.error('保存物料失败', error)
            this.$message.error('保存失败')
          }
        }
      })
    },
    async handleDelete(id) {
      this.$confirm('确定要删除该物料吗？', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(async () => {
        try {
          const response = await materialApi.deleteMaterial(id)
          if (response.code === 200) {
            this.$message.success(response.message)
            this.getMaterialList()
          } else {
            this.$message.error(response.message)
          }
        } catch (error) {
          console.error('删除物料失败', error)
          this.$message.error('删除失败')
        }
      }).catch(() => {
        // 取消删除
      })
    },
    async getCategories() {
      try {
        // 这里应该调用后端API获取物料分类
        // 暂时使用模拟数据
        this.categories = [
          { id: 1, categoryName: '原材料' },
          { id: 2, categoryName: '半成品' },
          { id: 3, categoryName: '成品' }
        ]
      } catch (error) {
        console.error('获取物料分类失败', error)
        // 使用模拟数据作为fallback
        this.categories = [
          { id: 1, categoryName: '原材料' },
          { id: 2, categoryName: '半成品' },
          { id: 3, categoryName: '成品' }
        ]
      }
    },
    async getGroups() {
      try {
        // 这里应该调用后端API获取物料组
        // 暂时使用模拟数据
        this.groups = [
          { id: 1, groupName: '电子组' },
          { id: 2, groupName: '机械组' },
          { id: 3, groupName: '包装组' }
        ]
      } catch (error) {
        console.error('获取物料组失败', error)
        // 使用模拟数据作为fallback
        this.groups = [
          { id: 1, groupName: '电子组' },
          { id: 2, groupName: '机械组' },
          { id: 3, groupName: '包装组' }
        ]
      }
    }
  },
  mounted() {
    this.getMaterialList()
    this.getCategories()
    this.getGroups()
  }
}
</script>

<style scoped>
.material-container {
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