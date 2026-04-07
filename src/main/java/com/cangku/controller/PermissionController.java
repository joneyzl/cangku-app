package com.cangku.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/permission")
public class PermissionController {
    
    @GetMapping("/menu")
    public Map<String, Object> getMenuList() {
        Map<String, Object> result = new HashMap<>();
        
        // 模拟菜单数据
        List<Map<String, Object>> menuList = new ArrayList<>();
        
        // 系统管理菜单
        Map<String, Object> systemMenu = new HashMap<>();
        systemMenu.put("id", 1);
        systemMenu.put("permissionName", "系统管理");
        systemMenu.put("permissionCode", "system");
        systemMenu.put("parentId", 0);
        systemMenu.put("type", 1);
        systemMenu.put("url", "/system");
        systemMenu.put("icon", "el-icon-setting");
        systemMenu.put("sort", 1);
        menuList.add(systemMenu);
        
        // 用户管理菜单
        Map<String, Object> userMenu = new HashMap<>();
        userMenu.put("id", 2);
        userMenu.put("permissionName", "用户管理");
        userMenu.put("permissionCode", "user");
        userMenu.put("parentId", 1);
        userMenu.put("type", 2);
        userMenu.put("url", "/system/user");
        userMenu.put("icon", "");
        userMenu.put("sort", 1);
        menuList.add(userMenu);
        
        // 角色管理菜单
        Map<String, Object> roleMenu = new HashMap<>();
        roleMenu.put("id", 3);
        roleMenu.put("permissionName", "角色管理");
        roleMenu.put("permissionCode", "role");
        roleMenu.put("parentId", 1);
        roleMenu.put("type", 2);
        roleMenu.put("url", "/system/role");
        roleMenu.put("icon", "");
        roleMenu.put("sort", 2);
        menuList.add(roleMenu);
        
        // 菜单管理菜单
        Map<String, Object> menuMenu = new HashMap<>();
        menuMenu.put("id", 4);
        menuMenu.put("permissionName", "菜单管理");
        menuMenu.put("permissionCode", "menu");
        menuMenu.put("parentId", 1);
        menuMenu.put("type", 2);
        menuMenu.put("url", "/system/menu");
        menuMenu.put("icon", "");
        menuMenu.put("sort", 3);
        menuList.add(menuMenu);
        
        // 数据管理菜单
        Map<String, Object> dataMenu = new HashMap<>();
        dataMenu.put("id", 11);
        dataMenu.put("permissionName", "数据管理");
        dataMenu.put("permissionCode", "data");
        dataMenu.put("parentId", 0);
        dataMenu.put("type", 1);
        dataMenu.put("url", "/data");
        dataMenu.put("icon", "el-icon-data-line");
        dataMenu.put("sort", 2);
        menuList.add(dataMenu);
        
        // 物料管理菜单
        Map<String, Object> materialMenu = new HashMap<>();
        materialMenu.put("id", 12);
        materialMenu.put("permissionName", "物料管理");
        materialMenu.put("permissionCode", "material");
        materialMenu.put("parentId", 11);
        materialMenu.put("type", 2);
        materialMenu.put("url", "/data/material");
        materialMenu.put("icon", "");
        materialMenu.put("sort", 1);
        menuList.add(materialMenu);
        
        // 仓库管理菜单
        Map<String, Object> warehouseMenu = new HashMap<>();
        warehouseMenu.put("id", 16);
        warehouseMenu.put("permissionName", "仓库管理");
        warehouseMenu.put("permissionCode", "warehouse");
        warehouseMenu.put("parentId", 11);
        warehouseMenu.put("type", 2);
        warehouseMenu.put("url", "/data/warehouse");
        warehouseMenu.put("icon", "");
        warehouseMenu.put("sort", 6);
        menuList.add(warehouseMenu);
        
        // 采购管理菜单
        Map<String, Object> purchaseMenu = new HashMap<>();
        purchaseMenu.put("id", 19);
        purchaseMenu.put("permissionName", "采购管理");
        purchaseMenu.put("permissionCode", "purchase");
        purchaseMenu.put("parentId", 0);
        purchaseMenu.put("type", 1);
        purchaseMenu.put("url", "/purchase");
        purchaseMenu.put("icon", "el-icon-shopping-cart-full");
        purchaseMenu.put("sort", 3);
        menuList.add(purchaseMenu);
        
        // 入库单管理菜单
        Map<String, Object> inboundOrderMenu = new HashMap<>();
        inboundOrderMenu.put("id", 21);
        inboundOrderMenu.put("permissionName", "入库单管理");
        inboundOrderMenu.put("permissionCode", "inbound_order");
        inboundOrderMenu.put("parentId", 19);
        inboundOrderMenu.put("type", 2);
        inboundOrderMenu.put("url", "/purchase/inbound_order");
        inboundOrderMenu.put("icon", "");
        inboundOrderMenu.put("sort", 2);
        menuList.add(inboundOrderMenu);
        
        // 质检管理菜单
        Map<String, Object> qualityMenu = new HashMap<>();
        qualityMenu.put("id", 23);
        qualityMenu.put("permissionName", "质检管理");
        qualityMenu.put("permissionCode", "quality");
        qualityMenu.put("parentId", 0);
        qualityMenu.put("type", 1);
        qualityMenu.put("url", "/quality");
        qualityMenu.put("icon", "el-icon-check");
        qualityMenu.put("sort", 4);
        menuList.add(qualityMenu);
        
        // 质检单管理菜单
        Map<String, Object> qualityInspectionMenu = new HashMap<>();
        qualityInspectionMenu.put("id", 24);
        qualityInspectionMenu.put("permissionName", "质检单管理");
        qualityInspectionMenu.put("permissionCode", "quality_inspection");
        qualityInspectionMenu.put("parentId", 23);
        qualityInspectionMenu.put("type", 2);
        qualityInspectionMenu.put("url", "/quality/inspection");
        qualityInspectionMenu.put("icon", "");
        qualityInspectionMenu.put("sort", 1);
        menuList.add(qualityInspectionMenu);
        
        // 生产管理菜单
        Map<String, Object> productionMenu = new HashMap<>();
        productionMenu.put("id", 25);
        productionMenu.put("permissionName", "生产管理");
        productionMenu.put("permissionCode", "production");
        productionMenu.put("parentId", 0);
        productionMenu.put("type", 1);
        productionMenu.put("url", "/production");
        productionMenu.put("icon", "el-icon-s-operation");
        productionMenu.put("sort", 5);
        menuList.add(productionMenu);
        
        // 生产订单管理菜单
        Map<String, Object> productionOrderMenu = new HashMap<>();
        productionOrderMenu.put("id", 26);
        productionOrderMenu.put("permissionName", "生产订单管理");
        productionOrderMenu.put("permissionCode", "production_order");
        productionOrderMenu.put("parentId", 25);
        productionOrderMenu.put("type", 2);
        productionOrderMenu.put("url", "/production/order");
        productionOrderMenu.put("icon", "");
        productionOrderMenu.put("sort", 1);
        menuList.add(productionOrderMenu);
        
        // 库存管理菜单
        Map<String, Object> inventoryMenu = new HashMap<>();
        inventoryMenu.put("id", 32);
        inventoryMenu.put("permissionName", "库存管理");
        inventoryMenu.put("permissionCode", "inventory");
        inventoryMenu.put("parentId", 0);
        inventoryMenu.put("type", 1);
        inventoryMenu.put("url", "/inventory");
        inventoryMenu.put("icon", "el-icon-s-finance");
        inventoryMenu.put("sort", 7);
        menuList.add(inventoryMenu);
        
        // 库存信息管理菜单
        Map<String, Object> inventoryInfoMenu = new HashMap<>();
        inventoryInfoMenu.put("id", 33);
        inventoryInfoMenu.put("permissionName", "库存信息管理");
        inventoryInfoMenu.put("permissionCode", "inventory_info");
        inventoryInfoMenu.put("parentId", 32);
        inventoryInfoMenu.put("type", 2);
        inventoryInfoMenu.put("url", "/inventory/info");
        inventoryInfoMenu.put("icon", "");
        inventoryInfoMenu.put("sort", 1);
        menuList.add(inventoryInfoMenu);
        
        // 调拨管理菜单
        Map<String, Object> transferMenu = new HashMap<>();
        transferMenu.put("id", 35);
        transferMenu.put("permissionName", "调拨管理");
        transferMenu.put("permissionCode", "transfer");
        transferMenu.put("parentId", 0);
        transferMenu.put("type", 1);
        transferMenu.put("url", "/transfer");
        transferMenu.put("icon", "el-icon-s-flag");
        transferMenu.put("sort", 8);
        menuList.add(transferMenu);
        
        // 调拨单管理菜单
        Map<String, Object> transferOrderMenu = new HashMap<>();
        transferOrderMenu.put("id", 36);
        transferOrderMenu.put("permissionName", "调拨单管理");
        transferOrderMenu.put("permissionCode", "transfer_order");
        transferOrderMenu.put("parentId", 35);
        transferOrderMenu.put("type", 2);
        transferOrderMenu.put("url", "/transfer/order");
        transferOrderMenu.put("icon", "");
        transferOrderMenu.put("sort", 1);
        menuList.add(transferOrderMenu);
        
        // 统计管理菜单
        Map<String, Object> statisticsMenu = new HashMap<>();
        statisticsMenu.put("id", 37);
        statisticsMenu.put("permissionName", "统计管理");
        statisticsMenu.put("permissionCode", "statistics");
        statisticsMenu.put("parentId", 0);
        statisticsMenu.put("type", 1);
        statisticsMenu.put("url", "/statistics");
        statisticsMenu.put("icon", "el-icon-data-analysis");
        statisticsMenu.put("sort", 9);
        menuList.add(statisticsMenu);
        
        // 入库统计菜单
        Map<String, Object> inboundStatisticsMenu = new HashMap<>();
        inboundStatisticsMenu.put("id", 38);
        inboundStatisticsMenu.put("permissionName", "入库统计");
        inboundStatisticsMenu.put("permissionCode", "inbound_statistics");
        inboundStatisticsMenu.put("parentId", 37);
        inboundStatisticsMenu.put("type", 2);
        inboundStatisticsMenu.put("url", "/statistics/inbound");
        inboundStatisticsMenu.put("icon", "");
        inboundStatisticsMenu.put("sort", 1);
        menuList.add(inboundStatisticsMenu);
        
        result.put("code", 200);
        result.put("message", "获取菜单成功");
        result.put("data", menuList);
        
        return result;
    }
    
    @GetMapping("/list")
    public Map<String, Object> getPermissionList() {
        Map<String, Object> result = new HashMap<>();
        
        // 模拟权限数据
        List<Map<String, Object>> permissionList = new ArrayList<>();
        
        // 系统管理权限
        Map<String, Object> systemPermission = new HashMap<>();
        systemPermission.put("id", 1);
        systemPermission.put("permissionName", "系统管理");
        systemPermission.put("permissionCode", "system");
        systemPermission.put("parentId", 0);
        systemPermission.put("type", 1);
        systemPermission.put("url", "/system");
        systemPermission.put("icon", "el-icon-setting");
        systemPermission.put("sort", 1);
        permissionList.add(systemPermission);
        
        // 用户管理权限
        Map<String, Object> userPermission = new HashMap<>();
        userPermission.put("id", 2);
        userPermission.put("permissionName", "用户管理");
        userPermission.put("permissionCode", "user");
        userPermission.put("parentId", 1);
        userPermission.put("type", 2);
        userPermission.put("url", "/system/user");
        userPermission.put("icon", "");
        userPermission.put("sort", 1);
        permissionList.add(userPermission);
        
        // 角色管理权限
        Map<String, Object> rolePermission = new HashMap<>();
        rolePermission.put("id", 3);
        rolePermission.put("permissionName", "角色管理");
        rolePermission.put("permissionCode", "role");
        rolePermission.put("parentId", 1);
        rolePermission.put("type", 2);
        rolePermission.put("url", "/system/role");
        rolePermission.put("icon", "");
        rolePermission.put("sort", 2);
        permissionList.add(rolePermission);
        
        // 菜单管理权限
        Map<String, Object> menuPermission = new HashMap<>();
        menuPermission.put("id", 4);
        menuPermission.put("permissionName", "菜单管理");
        menuPermission.put("permissionCode", "menu");
        menuPermission.put("parentId", 1);
        menuPermission.put("type", 2);
        menuPermission.put("url", "/system/menu");
        menuPermission.put("icon", "");
        menuPermission.put("sort", 3);
        permissionList.add(menuPermission);
        
        result.put("code", 200);
        result.put("message", "获取权限列表成功");
        result.put("data", permissionList);
        
        return result;
    }
}