<template>
  <div class="role-management-container">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>角色管理</span>
          <el-button type="primary" @click="handleAdd">添加角色</el-button>
        </div>
      </template>
      <el-form :inline="true" :model="searchForm" class="search-form">
        <el-form-item label="角色名称">
          <el-input v-model="searchForm.roleName" placeholder="请输入角色名称"></el-input>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="handleSearch">查询</el-button>
          <el-button @click="resetForm">重置</el-button>
        </el-form-item>
      </el-form>
      <el-table :data="roleList" style="width: 100%">
        <el-table-column prop="id" label="ID" width="80"></el-table-column>
        <el-table-column prop="roleName" label="角色名称"></el-table-column>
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
    
    <!-- 添加/编辑角色对话框 -->
    <el-dialog :title="dialogTitle" v-model="dialogVisible" width="500px">
      <el-form :model="roleForm" :rules="rules" ref="roleFormRef">
        <el-form-item prop="roleName">
          <el-input v-model="roleForm.roleName" placeholder="请输入角色名称"></el-input>
        </el-form-item>
        <el-form-item prop="roleCode">
          <el-input v-model="roleForm.roleCode" placeholder="请输入角色代码"></el-input>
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
import { roleApi } from '../../api'

export default {
  name: 'RoleManagement',
  data() {
    return {
      searchForm: {
        roleName: ''
      },
      roleList: [],
      page: 1,
      limit: 10,
      total: 0,
      dialogVisible: false,
      dialogTitle: '添加角色',
      roleForm: {
        id: '',
        roleName: '',
        roleCode: ''
      },
      rules: {
        roleName: [
          { required: true, message: '请输入角色名称', trigger: 'blur' }
        ],
        roleCode: [
          { required: true, message: '请输入角色代码', trigger: 'blur' }
        ]
      }
    }
  },
  methods: {
    async getRoleList() {
      try {
        const response = await roleApi.getRoleList({
          page: this.page,
          limit: this.limit,
          roleName: this.searchForm.roleName
        })
        if (response.code === 200) {
          this.roleList = response.data
          this.total = response.total
        } else {
          this.$message.error(response.message || '获取角色列表失败')
        }
      } catch (error) {
        console.error('获取角色列表失败', error)
        this.$message.error('获取角色列表失败')
      }
    },
    handleSearch() {
      this.page = 1
      this.getRoleList()
    },
    resetForm() {
      this.searchForm = {
        roleName: ''
      }
      this.page = 1
      this.getRoleList()
    },
    handleSizeChange(size) {
      this.limit = size
      this.getRoleList()
    },
    handleCurrentChange(current) {
      this.page = current
      this.getRoleList()
    },
    handleAdd() {
      this.dialogTitle = '添加角色'
      this.roleForm = {
        id: '',
        roleName: '',
        roleCode: ''
      }
      this.dialogVisible = true
    },
    handleEdit(row) {
      this.dialogTitle = '编辑角色'
      this.roleForm = { ...row }
      this.dialogVisible = true
    },
    async handleSubmit() {
      const { validate } = this.$refs.roleFormRef
      validate(async (valid) => {
        if (valid) {
          try {
            let response
            if (this.roleForm.id) {
              // 更新角色
              response = await roleApi.updateRole(this.roleForm)
            } else {
              // 添加角色
              response = await roleApi.addRole(this.roleForm)
            }
            if (response.code === 200) {
              this.$message.success(response.message || '保存成功')
              this.dialogVisible = false
              this.getRoleList()
            } else {
              this.$message.error(response.message || '保存失败')
            }
          } catch (error) {
            console.error('保存角色失败', error)
            this.$message.error('保存失败')
          }
        }
      })
    },
    async handleDelete(id) {
      this.$confirm('确定要删除该角色吗？', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(async () => {
        try {
          const response = await roleApi.deleteRole(id)
          if (response.code === 200) {
            this.$message.success('删除成功')
            this.getRoleList()
          } else {
            this.$message.error(response.message || '删除失败')
          }
        } catch (error) {
          console.error('删除角色失败', error)
          this.$message.error('删除失败')
        }
      }).catch(() => {
        // 取消删除
      })
    },

  },
  mounted() {
    this.getRoleList()
  }
}
</script>

<style scoped>
.role-management-container {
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