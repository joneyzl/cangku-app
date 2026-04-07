<template>
  <div class="user-management-container">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>用户管理</span>
          <el-button type="primary" @click="handleAdd">添加用户</el-button>
        </div>
      </template>
      <el-form :inline="true" :model="searchForm" class="search-form">
        <el-form-item label="用户名">
          <el-input v-model="searchForm.username" placeholder="请输入用户名"></el-input>
        </el-form-item>
        <el-form-item label="角色">
          <el-select v-model="searchForm.roleId" placeholder="请选择角色">
            <el-option v-for="role in roles" :key="role.id" :label="role.roleName" :value="role.id"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="handleSearch">查询</el-button>
          <el-button @click="resetForm">重置</el-button>
        </el-form-item>
      </el-form>
      <el-table :data="userList" style="width: 100%">
        <el-table-column prop="id" label="ID" width="80"></el-table-column>
        <el-table-column prop="username" label="用户名"></el-table-column>
        <el-table-column prop="realName" label="真实姓名"></el-table-column>
        <el-table-column prop="email" label="邮箱"></el-table-column>
        <el-table-column prop="phone" label="电话"></el-table-column>
        <el-table-column prop="roleName" label="角色"></el-table-column>
        <el-table-column prop="status" label="状态" width="80">
          <template #default="scope">
            <el-tag :type="scope.row.status === 1 ? 'success' : 'danger'">
              {{ scope.row.status === 1 ? '启用' : '禁用' }}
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
    
    <!-- 添加/编辑用户对话框 -->
    <el-dialog :title="dialogTitle" v-model="dialogVisible" width="600px">
      <el-form :model="userForm" :rules="rules" ref="userFormRef">
        <el-form-item prop="username">
          <el-input v-model="userForm.username" placeholder="请输入用户名"></el-input>
        </el-form-item>
        <el-form-item prop="password" v-if="!userForm.id">
          <el-input v-model="userForm.password" type="password" placeholder="请输入密码"></el-input>
        </el-form-item>
        <el-form-item prop="realName">
          <el-input v-model="userForm.realName" placeholder="请输入真实姓名"></el-input>
        </el-form-item>
        <el-form-item prop="email">
          <el-input v-model="userForm.email" placeholder="请输入邮箱"></el-input>
        </el-form-item>
        <el-form-item prop="phone">
          <el-input v-model="userForm.phone" placeholder="请输入电话"></el-input>
        </el-form-item>
        <el-form-item prop="roleId">
          <el-select v-model="userForm.roleId" placeholder="请选择角色">
            <el-option v-for="role in roles" :key="role.id" :label="role.roleName" :value="role.id"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item prop="status">
          <el-switch v-model="userForm.status" active-value="1" inactive-value="0"></el-switch>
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
import { userApi } from '../../api'

export default {
  name: 'UserManagement',
  data() {
    return {
      searchForm: {
        username: '',
        roleId: ''
      },
      userList: [],
      page: 1,
      limit: 10,
      total: 0,
      dialogVisible: false,
      dialogTitle: '添加用户',
      userForm: {
        id: '',
        username: '',
        password: '',
        realName: '',
        email: '',
        phone: '',
        roleId: '',
        status: 1
      },
      rules: {
        username: [
          { required: true, message: '请输入用户名', trigger: 'blur' }
        ],
        password: [
          { required: true, message: '请输入密码', trigger: 'blur' }
        ],
        realName: [
          { required: true, message: '请输入真实姓名', trigger: 'blur' }
        ],
        roleId: [
          { required: true, message: '请选择角色', trigger: 'blur' }
        ]
      },
      roles: []
    }
  },
  methods: {
    async getUserList() {
      try {
        const response = await userApi.getUserList({
          page: this.page,
          limit: this.limit,
          username: this.searchForm.username,
          roleId: this.searchForm.roleId
        })
        if (response.code === 200) {
          this.userList = response.data
          this.total = response.total
        } else {
          this.$message.error(response.message || '获取用户列表失败')
        }
      } catch (error) {
        console.error('获取用户列表失败', error)
        this.$message.error('获取用户列表失败')
        // 使用模拟数据作为 fallback
        this.useMockUserData()
      }
    },
    handleSearch() {
      this.page = 1
      this.getUserList()
    },
    resetForm() {
      this.searchForm = {
        username: '',
        roleId: ''
      }
      this.page = 1
      this.getUserList()
    },
    handleSizeChange(size) {
      this.limit = size
      this.getUserList()
    },
    handleCurrentChange(current) {
      this.page = current
      this.getUserList()
    },
    handleAdd() {
      this.dialogTitle = '添加用户'
      this.userForm = {
        id: '',
        username: '',
        password: '',
        realName: '',
        email: '',
        phone: '',
        roleId: '',
        status: 1
      }
      this.dialogVisible = true
    },
    handleEdit(row) {
      this.dialogTitle = '编辑用户'
      this.userForm = { ...row }
      this.dialogVisible = true
    },
    async handleSubmit() {
      const { validate } = this.$refs.userFormRef
      validate(async (valid) => {
        if (valid) {
          try {
            let response
            if (this.userForm.id) {
              // 更新用户
              response = await userApi.updateUser(this.userForm)
            } else {
              // 添加用户
              response = await userApi.addUser(this.userForm)
            }
            if (response.code === 200) {
              this.$message.success(response.message || '保存成功')
              this.dialogVisible = false
              this.getUserList()
            } else {
              this.$message.error(response.message || '保存失败')
            }
          } catch (error) {
            console.error('保存用户失败', error)
            this.$message.error('保存失败')
          }
        }
      })
    },
    async handleDelete(id) {
      this.$confirm('确定要删除该用户吗？', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(async () => {
        try {
          const response = await userApi.deleteUser(id)
          if (response.code === 200) {
            this.$message.success(response.message || '删除成功')
            this.getUserList()
          } else {
            this.$message.error(response.message || '删除失败')
          }
        } catch (error) {
          console.error('删除用户失败', error)
          this.$message.error('删除失败')
        }
      }).catch(() => {
        // 取消删除
      })
    },
    async getRoles() {
      try {
        const response = await userApi.getRoles()
        if (response.code === 200) {
          this.roles = response.data
        } else {
          this.$message.error(response.message || '获取角色列表失败')
        }
      } catch (error) {
        console.error('获取角色列表失败', error)
        this.$message.error('获取角色列表失败')
        // 使用模拟数据作为 fallback
        this.useMockRoleData()
      }
    },
    useMockUserData() {
      // 模拟用户数据
      this.userList = [
        {
          id: 1,
          username: 'admin',
          realName: '管理员',
          email: 'admin@example.com',
          phone: '13800138000',
          roleId: 1,
          roleName: '管理员',
          status: 1,
          createTime: '2023-04-01 10:00:00'
        },
        {
          id: 2,
          username: 'user',
          realName: '普通用户',
          email: 'user@example.com',
          phone: '13900139000',
          roleId: 2,
          roleName: '用户',
          status: 1,
          createTime: '2023-04-01 11:00:00'
        }
      ]
      this.total = this.userList.length
    },
    useMockRoleData() {
      // 模拟角色数据
      this.roles = [
        {
          id: 1,
          roleName: '管理员'
        },
        {
          id: 2,
          roleName: '用户'
        }
      ]
    }
  },
  mounted() {
    this.getUserList()
    this.getRoles()
  }
}
</script>

<style scoped>
.user-management-container {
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