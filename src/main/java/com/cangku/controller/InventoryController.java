package com.cangku.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.cangku.entity.Inventory;
import com.cangku.service.InventoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/inventory/info")
public class InventoryController {
    
    @Autowired
    private InventoryService inventoryService;
    
    @GetMapping("/list")
    public Map<String, Object> getInventoryList(@RequestParam(defaultValue = "1") Integer page, 
                                              @RequestParam(defaultValue = "10") Integer limit, 
                                              @RequestParam(required = false) String materialName) {
        Map<String, Object> result = new HashMap<>();
        IPage<Inventory> inventoryPage = new Page<>(page, limit);
        // 这里可以根据需要添加查询条件
        inventoryService.page(inventoryPage);
        result.put("code", 200);
        result.put("data", inventoryPage.getRecords());
        result.put("total", inventoryPage.getTotal());
        return result;
    }
    
    @PostMapping("/add")
    public Map<String, Object> addInventory(@RequestBody Inventory inventory) {
        Map<String, Object> result = new HashMap<>();
        boolean success = inventoryService.save(inventory);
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
    public Map<String, Object> updateInventory(@RequestBody Inventory inventory) {
        Map<String, Object> result = new HashMap<>();
        boolean success = inventoryService.updateById(inventory);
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
    public Map<String, Object> deleteInventory(@PathVariable Long id) {
        Map<String, Object> result = new HashMap<>();
        boolean success = inventoryService.removeById(id);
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