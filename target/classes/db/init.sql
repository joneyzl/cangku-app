-- 创建数据库
CREATE DATABASE IF NOT EXISTS cangku DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE cangku;

-- 用户表
CREATE TABLE IF NOT EXISTS ck_user (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL,
    name VARCHAR(50) NOT NULL,
    phone VARCHAR(20),
    email VARCHAR(50),
    department_id BIGINT,
    position_id BIGINT,
    status INT DEFAULT 1,
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- 角色表
CREATE TABLE IF NOT EXISTS ck_role (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    role_name VARCHAR(50) NOT NULL UNIQUE,
    role_code VARCHAR(50) NOT NULL UNIQUE,
    description VARCHAR(200),
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- 权限表
CREATE TABLE IF NOT EXISTS ck_permission (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    permission_name VARCHAR(50) NOT NULL UNIQUE,
    permission_code VARCHAR(50) NOT NULL UNIQUE,
    parent_id BIGINT,
    type INT DEFAULT 1,
    url VARCHAR(200),
    icon VARCHAR(50),
    sort INT DEFAULT 0,
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- 用户-角色关联表
CREATE TABLE IF NOT EXISTS ck_user_role (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    user_id BIGINT NOT NULL,
    role_id BIGINT NOT NULL,
    FOREIGN KEY (user_id) REFERENCES ck_user(id) ON DELETE CASCADE,
    FOREIGN KEY (role_id) REFERENCES ck_role(id) ON DELETE CASCADE
);

-- 角色-权限关联表
CREATE TABLE IF NOT EXISTS ck_role_permission (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    role_id BIGINT NOT NULL,
    permission_id BIGINT NOT NULL,
    FOREIGN KEY (role_id) REFERENCES ck_role(id) ON DELETE CASCADE,
    FOREIGN KEY (permission_id) REFERENCES ck_permission(id) ON DELETE CASCADE
);

-- 物料分类表
CREATE TABLE IF NOT EXISTS ck_material_category (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    category_name VARCHAR(50) NOT NULL UNIQUE,
    parent_id BIGINT,
    sort INT DEFAULT 0,
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- 物料组表
CREATE TABLE IF NOT EXISTS ck_material_group (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    group_name VARCHAR(50) NOT NULL UNIQUE,
    description VARCHAR(200),
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- 物料表
CREATE TABLE IF NOT EXISTS ck_material (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    material_code VARCHAR(50) NOT NULL UNIQUE,
    material_name VARCHAR(100) NOT NULL,
    category_id BIGINT,
    group_id BIGINT,
    specification VARCHAR(200),
    unit VARCHAR(20) NOT NULL,
    price DECIMAL(10,2) DEFAULT 0,
    min_stock INT DEFAULT 0,
    max_stock INT DEFAULT 0,
    status INT DEFAULT 1,
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (category_id) REFERENCES ck_material_category(id),
    FOREIGN KEY (group_id) REFERENCES ck_material_group(id)
);

-- 物料BOM表
CREATE TABLE IF NOT EXISTS ck_material_bom (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    parent_material_id BIGINT NOT NULL,
    child_material_id BIGINT NOT NULL,
    quantity DECIMAL(10,2) NOT NULL,
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (parent_material_id) REFERENCES ck_material(id),
    FOREIGN KEY (child_material_id) REFERENCES ck_material(id)
);

-- 供应商表
CREATE TABLE IF NOT EXISTS ck_supplier (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    supplier_name VARCHAR(100) NOT NULL UNIQUE,
    contact_person VARCHAR(50),
    phone VARCHAR(20),
    address VARCHAR(200),
    status INT DEFAULT 1,
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- 仓库表
CREATE TABLE IF NOT EXISTS ck_warehouse (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    warehouse_name VARCHAR(100) NOT NULL UNIQUE,
    address VARCHAR(200),
    manager VARCHAR(50),
    phone VARCHAR(20),
    status INT DEFAULT 1,
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- 货位表
CREATE TABLE IF NOT EXISTS ck_location (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    warehouse_id BIGINT NOT NULL,
    location_code VARCHAR(50) NOT NULL,
    location_name VARCHAR(100) NOT NULL,
    status INT DEFAULT 1,
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (warehouse_id) REFERENCES ck_warehouse(id)
);

-- 车间表
CREATE TABLE IF NOT EXISTS ck_workshop (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    workshop_name VARCHAR(100) NOT NULL UNIQUE,
    manager VARCHAR(50),
    phone VARCHAR(20),
    status INT DEFAULT 1,
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- 物料标签表
CREATE TABLE IF NOT EXISTS ck_material_label (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    material_id BIGINT NOT NULL,
    label_name VARCHAR(50) NOT NULL,
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (material_id) REFERENCES ck_material(id)
);

-- 入库单表
CREATE TABLE IF NOT EXISTS ck_inbound_order (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    order_no VARCHAR(50) NOT NULL UNIQUE,
    order_type INT NOT NULL,
    supplier_id BIGINT,
    warehouse_id BIGINT NOT NULL,
    total_amount DECIMAL(10,2) DEFAULT 0,
    status INT DEFAULT 1,
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (supplier_id) REFERENCES ck_supplier(id),
    FOREIGN KEY (warehouse_id) REFERENCES ck_warehouse(id)
);

-- 入库单详情表
CREATE TABLE IF NOT EXISTS ck_inbound_order_detail (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    order_id BIGINT NOT NULL,
    material_id BIGINT NOT NULL,
    quantity DECIMAL(10,2) NOT NULL,
    price DECIMAL(10,2) NOT NULL,
    amount DECIMAL(10,2) NOT NULL,
    FOREIGN KEY (order_id) REFERENCES ck_inbound_order(id),
    FOREIGN KEY (material_id) REFERENCES ck_material(id)
);

-- 入库退货表
CREATE TABLE IF NOT EXISTS ck_inbound_return (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    return_no VARCHAR(50) NOT NULL UNIQUE,
    original_order_id BIGINT NOT NULL,
    supplier_id BIGINT,
    warehouse_id BIGINT NOT NULL,
    total_amount DECIMAL(10,2) DEFAULT 0,
    status INT DEFAULT 1,
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (original_order_id) REFERENCES ck_inbound_order(id),
    FOREIGN KEY (supplier_id) REFERENCES ck_supplier(id),
    FOREIGN KEY (warehouse_id) REFERENCES ck_warehouse(id)
);

-- 入库退货详情表
CREATE TABLE IF NOT EXISTS ck_inbound_return_detail (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    return_id BIGINT NOT NULL,
    material_id BIGINT NOT NULL,
    quantity DECIMAL(10,2) NOT NULL,
    price DECIMAL(10,2) NOT NULL,
    amount DECIMAL(10,2) NOT NULL,
    FOREIGN KEY (return_id) REFERENCES ck_inbound_return(id),
    FOREIGN KEY (material_id) REFERENCES ck_material(id)
);

-- 质检单表
CREATE TABLE IF NOT EXISTS ck_quality_inspection (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    inspection_no VARCHAR(50) NOT NULL UNIQUE,
    inspection_type INT NOT NULL,
    order_id BIGINT,
    material_id BIGINT NOT NULL,
    quantity DECIMAL(10,2) NOT NULL,
    inspector VARCHAR(50) NOT NULL,
    inspection_status INT DEFAULT 1,
    result VARCHAR(200),
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (material_id) REFERENCES ck_material(id)
);

-- 生产订单表
CREATE TABLE IF NOT EXISTS ck_production_order (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    order_no VARCHAR(50) NOT NULL UNIQUE,
    workshop_id BIGINT NOT NULL,
    total_amount DECIMAL(10,2) DEFAULT 0,
    status INT DEFAULT 1,
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (workshop_id) REFERENCES ck_workshop(id)
);

-- 生产订单详情表
CREATE TABLE IF NOT EXISTS ck_production_order_detail (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    order_id BIGINT NOT NULL,
    material_id BIGINT NOT NULL,
    quantity DECIMAL(10,2) NOT NULL,
    price DECIMAL(10,2) NOT NULL,
    amount DECIMAL(10,2) NOT NULL,
    FOREIGN KEY (order_id) REFERENCES ck_production_order(id),
    FOREIGN KEY (material_id) REFERENCES ck_material(id)
);

-- 出库单表
CREATE TABLE IF NOT EXISTS ck_outbound_order (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    order_no VARCHAR(50) NOT NULL UNIQUE,
    order_type INT NOT NULL,
    warehouse_id BIGINT NOT NULL,
    workshop_id BIGINT,
    total_amount DECIMAL(10,2) DEFAULT 0,
    status INT DEFAULT 1,
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (warehouse_id) REFERENCES ck_warehouse(id),
    FOREIGN KEY (workshop_id) REFERENCES ck_workshop(id)
);

-- 出库单详情表
CREATE TABLE IF NOT EXISTS ck_outbound_order_detail (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    order_id BIGINT NOT NULL,
    material_id BIGINT NOT NULL,
    quantity DECIMAL(10,2) NOT NULL,
    price DECIMAL(10,2) NOT NULL,
    amount DECIMAL(10,2) NOT NULL,
    FOREIGN KEY (order_id) REFERENCES ck_outbound_order(id),
    FOREIGN KEY (material_id) REFERENCES ck_material(id)
);

-- 出库退货表
CREATE TABLE IF NOT EXISTS ck_outbound_return (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    return_no VARCHAR(50) NOT NULL UNIQUE,
    original_order_id BIGINT NOT NULL,
    warehouse_id BIGINT NOT NULL,
    workshop_id BIGINT,
    total_amount DECIMAL(10,2) DEFAULT 0,
    status INT DEFAULT 1,
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (original_order_id) REFERENCES ck_outbound_order(id),
    FOREIGN KEY (warehouse_id) REFERENCES ck_warehouse(id),
    FOREIGN KEY (workshop_id) REFERENCES ck_workshop(id)
);

-- 出库退货详情表
CREATE TABLE IF NOT EXISTS ck_outbound_return_detail (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    return_id BIGINT NOT NULL,
    material_id BIGINT NOT NULL,
    quantity DECIMAL(10,2) NOT NULL,
    price DECIMAL(10,2) NOT NULL,
    amount DECIMAL(10,2) NOT NULL,
    FOREIGN KEY (return_id) REFERENCES ck_outbound_return(id),
    FOREIGN KEY (material_id) REFERENCES ck_material(id)
);

-- 库存信息表
CREATE TABLE IF NOT EXISTS ck_inventory (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    material_id BIGINT NOT NULL,
    warehouse_id BIGINT NOT NULL,
    location_id BIGINT,
    quantity DECIMAL(10,2) DEFAULT 0,
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (material_id) REFERENCES ck_material(id),
    FOREIGN KEY (warehouse_id) REFERENCES ck_warehouse(id),
    FOREIGN KEY (location_id) REFERENCES ck_location(id)
);

-- 调拨单表
CREATE TABLE IF NOT EXISTS ck_transfer_order (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    transfer_no VARCHAR(50) NOT NULL UNIQUE,
    transfer_reason VARCHAR(200),
    source_warehouse_id BIGINT NOT NULL,
    target_warehouse_id BIGINT NOT NULL,
    total_amount DECIMAL(10,2) DEFAULT 0,
    transfer_status INT DEFAULT 1,
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (source_warehouse_id) REFERENCES ck_warehouse(id),
    FOREIGN KEY (target_warehouse_id) REFERENCES ck_warehouse(id)
);

-- 调拨单详情表
CREATE TABLE IF NOT EXISTS ck_transfer_order_detail (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    transfer_id BIGINT NOT NULL,
    material_id BIGINT NOT NULL,
    quantity DECIMAL(10,2) NOT NULL,
    price DECIMAL(10,2) NOT NULL,
    amount DECIMAL(10,2) NOT NULL,
    FOREIGN KEY (transfer_id) REFERENCES ck_transfer_order(id),
    FOREIGN KEY (material_id) REFERENCES ck_material(id)
);

-- 部门表
CREATE TABLE IF NOT EXISTS ck_department (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    department_name VARCHAR(100) NOT NULL UNIQUE,
    parent_id BIGINT,
    sort INT DEFAULT 0,
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- 岗位表
CREATE TABLE IF NOT EXISTS ck_position (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    position_name VARCHAR(100) NOT NULL UNIQUE,
    department_id BIGINT,
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (department_id) REFERENCES ck_department(id)
);

-- 字典表
CREATE TABLE IF NOT EXISTS ck_dict (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    dict_type VARCHAR(50) NOT NULL,
    dict_code VARCHAR(50) NOT NULL,
    dict_name VARCHAR(100) NOT NULL,
    sort INT DEFAULT 0,
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- 参数设置表
CREATE TABLE IF NOT EXISTS ck_parameter (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    param_key VARCHAR(50) NOT NULL UNIQUE,
    param_value VARCHAR(200) NOT NULL,
    description VARCHAR(200),
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- 通知公告表
CREATE TABLE IF NOT EXISTS ck_notice (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    title VARCHAR(100) NOT NULL,
    content TEXT NOT NULL,
    publish_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- 日志表
CREATE TABLE IF NOT EXISTS ck_log (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) NOT NULL,
    operation VARCHAR(200) NOT NULL,
    ip VARCHAR(50),
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP
);

-- 插入初始数据
-- 插入角色
INSERT INTO ck_role (role_name, role_code, description) VALUES
('管理员', 'admin', '系统管理员'),
('普通用户', 'user', '普通用户');

-- 插入权限
INSERT INTO ck_permission (permission_name, permission_code, parent_id, type, url, icon, sort) VALUES
('系统管理', 'system', 0, 1, '/system', 'el-icon-setting', 1),
('用户管理', 'user', 1, 2, '/system/user', '', 1),
('角色管理', 'role', 1, 2, '/system/role', '', 2),
('菜单管理', 'menu', 1, 2, '/system/menu', '', 3),
('部门管理', 'department', 1, 2, '/system/department', '', 4),
('岗位管理', 'position', 1, 2, '/system/position', '', 5),
('字典管理', 'dict', 1, 2, '/system/dict', '', 6),
('参数设置', 'parameter', 1, 2, '/system/parameter', '', 7),
('通知公告', 'notice', 1, 2, '/system/notice', '', 8),
('日志管理', 'log', 1, 2, '/system/log', '', 9),
('数据管理', 'data', 0, 1, '/data', 'el-icon-data-line', 2),
('物料管理', 'material', 11, 2, '/data/material', '', 1),
('物料BOM管理', 'material_bom', 11, 2, '/data/material_bom', '', 2),
('物料组管理', 'material_group', 11, 2, '/data/material_group', '', 3),
('物料分类管理', 'material_category', 11, 2, '/data/material_category', '', 4),
('供应商管理', 'supplier', 11, 2, '/data/supplier', '', 5),
('仓库管理', 'warehouse', 11, 2, '/data/warehouse', '', 6),
('货位管理', 'location', 11, 2, '/data/location', '', 7),
('车间管理', 'workshop', 11, 2, '/data/workshop', '', 8),
('采购管理', 'purchase', 0, 1, '/purchase', 'el-icon-shopping-cart-full', 3),
('物料标签管理', 'material_label', 19, 2, '/purchase/material_label', '', 1),
('入库单管理', 'inbound_order', 19, 2, '/purchase/inbound_order', '', 2),
('入库退货管理', 'inbound_return', 19, 2, '/purchase/inbound_return', '', 3),
('质检管理', 'quality', 0, 1, '/quality', 'el-icon-check', 4),
('质检单管理', 'quality_inspection', 23, 2, '/quality/inspection', '', 1),
('生产管理', 'production', 0, 1, '/production', 'el-icon-s-operation', 5),
('生产订单管理', 'production_order', 25, 2, '/production/order', '', 1),
('出库单管理', 'outbound_order', 25, 2, '/production/outbound_order', '', 2),
('出库退货管理', 'outbound_return', 25, 2, '/production/outbound_return', '', 3),
('通用管理', 'general', 0, 1, '/general', 'el-icon-s-grid', 6),
('通用出库单管理', 'general_outbound_order', 29, 2, '/general/outbound_order', '', 1),
('通用出库退货管理', 'general_outbound_return', 29, 2, '/general/outbound_return', '', 2),
('库存管理', 'inventory', 0, 1, '/inventory', 'el-icon-s-finance', 7),
('库存信息管理', 'inventory_info', 32, 2, '/inventory/info', '', 1),
('库存汇总管理', 'inventory_summary', 32, 2, '/inventory/summary', '', 2),
('调拨管理', 'transfer', 0, 1, '/transfer', 'el-icon-s-flag', 8),
('调拨单管理', 'transfer_order', 35, 2, '/transfer/order', '', 1),
('统计管理', 'statistics', 0, 1, '/statistics', 'el-icon-data-analysis', 9),
('入库统计', 'inbound_statistics', 37, 2, '/statistics/inbound', '', 1),
('出库统计', 'outbound_statistics', 37, 2, '/statistics/outbound', '', 2),
('出入库汇总', 'inout_summary', 37, 2, '/statistics/inout_summary', '', 3);

-- 插入角色-权限关联
INSERT INTO ck_role_permission (role_id, permission_id) VALUES
(1, 1), (1, 2), (1, 3), (1, 4), (1, 5), (1, 6), (1, 7), (1, 8), (1, 9), (1, 10),
(1, 11), (1, 12), (1, 13), (1, 14), (1, 15), (1, 16), (1, 17), (1, 18), (1, 19),
(1, 20), (1, 21), (1, 22), (1, 23), (1, 24), (1, 25), (1, 26), (1, 27), (1, 28),
(1, 29), (1, 30), (1, 31), (1, 32), (1, 33), (1, 34), (1, 35), (1, 36), (1, 37),
(1, 38), (1, 39), (1, 40),
(2, 11), (2, 12), (2, 13), (2, 14), (2, 15), (2, 16), (2, 17), (2, 18), (2, 19),
(2, 20), (2, 21), (2, 22), (2, 23), (2, 24), (2, 25), (2, 26), (2, 27), (2, 28),
(2, 29), (2, 30), (2, 31), (2, 32), (2, 33), (2, 34), (2, 35), (2, 36), (2, 37),
(2, 38), (2, 39), (2, 40);

-- 插入管理员用户
INSERT INTO ck_user (username, password, name, phone, email, status) VALUES
('admin', '$2a$10$1qAz2wSx3eDc4rFv5tGb5e.6Q9R7T8Y7U6I5O4P3L2K1J0H9G8F7E6D5C4B3A2', '管理员', '13800138000', 'admin@example.com', 1);

-- 插入用户-角色关联
INSERT INTO ck_user_role (user_id, role_id) VALUES
(1, 1);

-- 插入物料分类
INSERT INTO ck_material_category (category_name, parent_id, sort) VALUES
('原材料', 0, 1),
('半成品', 0, 2),
('成品', 0, 3),
('电子元件', 1, 1),
('机械部件', 1, 2),
('包装材料', 1, 3);

-- 插入物料组
INSERT INTO ck_material_group (group_name, description) VALUES
('电子组', '电子类物料'),
('机械组', '机械类物料'),
('包装组', '包装类物料');

-- 插入仓库
INSERT INTO ck_warehouse (warehouse_name, address, manager, phone, status) VALUES
('主仓库', '北京市朝阳区', '张三', '13800138001', 1),
('备用仓库', '北京市海淀区', '李四', '13800138002', 1);

-- 插入货位
INSERT INTO ck_location (warehouse_id, location_code, location_name, status) VALUES
(1, 'A01', 'A区01号', 1),
(1, 'A02', 'A区02号', 1),
(2, 'B01', 'B区01号', 1),
(2, 'B02', 'B区02号', 1);

-- 插入车间
INSERT INTO ck_workshop (workshop_name, manager, phone, status) VALUES
('生产车间1', '王五', '13800138003', 1),
('生产车间2', '赵六', '13800138004', 1);

-- 插入供应商
INSERT INTO ck_supplier (supplier_name, contact_person, phone, address, status) VALUES
('供应商A', '钱七', '13800138005', '上海市', 1),
('供应商B', '孙八', '13800138006', '广州市', 1);

-- 插入物料
INSERT INTO ck_material (material_code, material_name, category_id, group_id, specification, unit, price, min_stock, max_stock, status) VALUES
('M001', '电阻', 4, 1, '10Ω', '个', 0.10, 100, 1000, 1),
('M002', '电容', 4, 1, '10μF', '个', 0.20, 100, 1000, 1),
('M003', '螺丝', 5, 2, 'M4', '个', 0.05, 500, 5000, 1),
('M004', '包装盒', 6, 3, '20x20x10cm', '个', 1.00, 50, 500, 1);

-- 插入库存信息
INSERT INTO ck_inventory (material_id, warehouse_id, location_id, quantity) VALUES
(1, 1, 1, 500),
(2, 1, 2, 300),
(3, 2, 3, 1000),
(4, 2, 4, 200);