# 仓库管理系统技术架构

## 项目简介

仓库管理系统是一个基于前后端分离架构的企业级仓库管理解决方案，主要用于管理企业的物料、仓库、生产订单、入库单、出库单等业务流程。

## 技术栈

### 前端技术栈
- **框架**: Vue 3
- **构建工具**: Vite
- **UI 组件库**: Element Plus
- **HTTP 客户端**: Axios
- **路由管理**: Vue Router
- **状态管理**: Vuex
- **图标库**: Element Plus Icons

### 后端技术栈
- **框架**: Spring Boot 2.7.15
- **ORM 框架**: MyBatis-Plus 3.5.3.2
- **数据库**: MySQL 8.0
- **安全框架**: Spring Security
- **工具库**: 
  - Lombok 1.18.30
  - Fastjson 1.2.83
  - Commons Lang3 3.12.0

## 项目结构

### 前端项目结构
```
├── public/                # 静态资源
├── src/                   # 源代码
│   ├── api/               # API 接口配置
│   ├── assets/            # 静态资源
│   ├── components/        # 公共组件
│   ├── router/            # 路由配置
│   ├── store/             # Vuex 状态管理
│   ├── utils/             # 工具函数
│   ├── views/             # 页面组件
│   │   ├── system/        # 系统管理模块
│   │   ├── data/          # 数据管理模块
│   │   ├── purchase/      # 采购管理模块
│   │   ├── quality/       # 质检管理模块
│   │   ├── production/    # 生产管理模块
│   │   ├── inventory/     # 库存管理模块
│   │   ├── transfer/      # 调拨管理模块
│   │   └── statistics/    # 统计管理模块
│   ├── App.vue            # 根组件
│   └── main.js            # 入口文件
├── .env                   # 环境变量配置
├── .env.development       # 开发环境配置
├── .env.production        # 生产环境配置
├── index.html             # HTML 模板
├── package.json           # 项目依赖
├── vite.config.js         # Vite 配置
└── README.md              # 项目说明
```

### 后端项目结构
```
├── src/                   # 源代码
│   ├── main/              # 主代码
│   │   ├── java/com/cangku/  # Java 代码
│   │   │   ├── controller/  # 控制器
│   │   │   ├── entity/      # 实体类
│   │   │   ├── mapper/      # Mapper 接口
│   │   │   ├── service/     # 服务层
│   │   │   ├── service/impl/ # 服务实现
│   │   │   └── Application.java # 应用入口
│   │   └── resources/      # 资源文件
│   │       ├── db/         # 数据库初始化脚本
│   │       ├── static/      # 静态资源
│   │       ├── templates/   # 模板文件
│   │       └── application.yml # 应用配置
│   └── test/              # 测试代码
├── pom.xml                # Maven 配置
└── README.md              # 项目说明
```

## 功能模块

### 系统管理
- 用户管理
- 角色管理
- 菜单管理
- 部门管理
- 岗位管理
- 字典管理
- 参数设置
- 通知公告
- 日志管理

### 数据管理
- 物料管理
- 物料 BOM 管理
- 物料组管理
- 物料分类管理
- 供应商管理
- 仓库管理
- 货位管理
- 车间管理

### 采购管理
- 物料标签管理
- 入库单管理
- 入库退货管理

### 质检管理
- 质检单管理

### 生产管理
- 生产订单管理
- 出库单管理
- 出库退货管理

### 库存管理
- 库存信息管理
- 库存汇总管理

### 调拨管理
- 调拨单管理

### 统计管理
- 入库统计
- 出库统计
- 出入库汇总

## 数据库设计

### 核心表结构
- **用户表** (`ck_user`): 存储用户信息
- **角色表** (`ck_role`): 存储角色信息
- **权限表** (`ck_permission`): 存储权限信息
- **用户-角色关联表** (`ck_user_role`): 存储用户与角色的关联关系
- **角色-权限关联表** (`ck_role_permission`): 存储角色与权限的关联关系
- **物料表** (`ck_material`): 存储物料信息
- **物料分类表** (`ck_material_category`): 存储物料分类信息
- **物料组表** (`ck_material_group`): 存储物料组信息
- **仓库表** (`ck_warehouse`): 存储仓库信息
- **货位表** (`ck_location`): 存储货位信息
- **车间表** (`ck_workshop`): 存储车间信息
- **生产订单表** (`ck_production_order`): 存储生产订单信息
- **生产订单详情表** (`ck_production_order_detail`): 存储生产订单详情信息
- **入库单表** (`ck_inbound_order`): 存储入库单信息
- **入库单详情表** (`ck_inbound_order_detail`): 存储入库单详情信息
- **出库单表** (`ck_outbound_order`): 存储出库单信息
- **出库单详情表** (`ck_outbound_order_detail`): 存储出库单详情信息
- **库存信息表** (`ck_inventory`): 存储库存信息
- **调拨单表** (`ck_transfer_order`): 存储调拨单信息
- **调拨单详情表** (`ck_transfer_order_detail`): 存储调拨单详情信息

## 开发环境搭建

### 前端环境搭建
1. 安装 Node.js 14.0 及以上版本
2. 克隆项目代码
3. 进入前端项目目录
4. 安装依赖：`npm install`
5. 启动开发服务器：`npm run dev`
6. 访问 http://localhost:3001

### 后端环境搭建
1. 安装 JDK 1.8 及以上版本
2. 安装 Maven 3.6.0 及以上版本
3. 安装 MySQL 8.0 及以上版本
4. 克隆项目代码
5. 进入后端项目目录
6. 修改 `application.yml` 中的数据库配置
7. 启动后端服务：`mvn spring-boot:run`
8. 访问 http://localhost:8080

## 部署说明

### 前端部署
1. 构建生产版本：`npm run build`
2. 将 `dist` 目录下的文件部署到 Web 服务器（如 Nginx、Apache 等）

### 后端部署
1. 构建生产版本：`mvn clean package`
2. 将 `target` 目录下的 `cangku-app-1.0.0.jar` 文件部署到服务器
3. 启动后端服务：`java -jar cangku-app-1.0.0.jar`

## 注意事项

1. 本系统使用 Spring Security 进行权限控制，默认管理员账号为 `admin`，密码为 `123456`
2. 数据库初始化脚本会自动创建数据库和表结构，并插入初始数据
3. 前端使用 Vite 进行构建，开发环境下默认端口为 3001
4. 后端使用 Spring Boot 进行开发，默认端口为 8080
5. 前端通过代理配置将 API 请求转发到后端服务

## 技术特点

1. **前后端分离架构**：前端使用 Vue 3 + Vite，后端使用 Spring Boot，通过 RESTful API 进行通信
2. **权限管理**：基于角色的权限控制，细粒度的权限管理
3. **模块化设计**：清晰的模块划分，便于维护和扩展
4. **数据校验**：前端和后端双重数据校验，确保数据完整性
5. **响应式设计**：适配不同屏幕尺寸的设备
6. **代码规范**：遵循统一的代码规范，提高代码可读性和可维护性

## 联系方式

如果有任何问题或建议，欢迎联系我们：

- 邮箱：admin@example.com
- 电话：13800138000
