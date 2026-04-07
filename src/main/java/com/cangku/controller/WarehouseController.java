package com.cangku.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.cangku.entity.Warehouse;
import com.cangku.service.WarehouseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/warehouse")
public class WarehouseController {
    
    @Autowired
    private WarehouseService warehouseService;
    
    @GetMapping("/list")
    public Map<String, Object> getWarehouseList(@RequestParam(defaultValue = "1") Integer page, 
                                               @RequestParam(defaultValue = "10") Integer limit, 
                                               @RequestParam(required = false) String warehouseName) {
        Map<String, Object> result = new HashMap<>();
        IPage<Warehouse> warehousePage = new Page<>(page, limit);
        // 这里可以根据需要添加查询条件
        warehouseService.page(warehousePage);
        result.put("code", 200);
        result.put("data", warehousePage.getRecords());
        result.put("total", warehousePage.getTotal());
        return result;
    }
    
    @PostMapping("/add")
    public Map<String, Object> addWarehouse(@RequestBody Warehouse warehouse) {
        Map<String, Object> result = new HashMap<>();
        boolean success = warehouseService.save(warehouse);
        if (success) {
            result.put("code", 200);
            result.put("message", "添加成功");
        } else {
            result.put("code", 500);
            result.put("message", "添加失败");
        }
        return result;
    }
    
    @PutMapping("/update")
    public Map<String, Object> updateWarehouse(@RequestBody Warehouse warehouse) {
        Map<String, Object> result = new HashMap<>();
        boolean success = warehouseService.updateById(warehouse);
        if (success) {
            result.put("code", 200);
            result.put("message", "更新成功");
        } else {
            result.put("code", 500);
            result.put("message", "更新失败");
        }
        return result;
    }
    
    @DeleteMapping("/delete/{id}")
    public Map<String, Object> deleteWarehouse(@PathVariable Long id) {
        Map<String, Object> result = new HashMap<>();
        boolean success = warehouseService.removeById(id);
        if (success) {
            result.put("code", 200);
            result.put("message", "删除成功");
        } else {
            result.put("code", 500);
            result.put("message", "删除失败");
        }
        return result;
    }
}