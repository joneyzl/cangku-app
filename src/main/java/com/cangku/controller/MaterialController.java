package com.cangku.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.cangku.entity.Material;
import com.cangku.service.MaterialService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/material")
public class MaterialController {
    
    @Autowired
    private MaterialService materialService;
    
    @GetMapping("/list")
    public Map<String, Object> getMaterialList(@RequestParam(defaultValue = "1") Integer page, 
                                             @RequestParam(defaultValue = "10") Integer limit, 
                                             @RequestParam(required = false) String materialName) {
        Map<String, Object> result = new HashMap<>();
        IPage<Material> materialPage = new Page<>(page, limit);
        // 这里可以根据需要添加查询条件
        materialService.page(materialPage);
        result.put("code", 200);
        result.put("data", materialPage.getRecords());
        result.put("total", materialPage.getTotal());
        return result;
    }
    
    @PostMapping("/add")
    public Map<String, Object> addMaterial(@RequestBody Material material) {
        Map<String, Object> result = new HashMap<>();
        boolean success = materialService.save(material);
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
    public Map<String, Object> updateMaterial(@RequestBody Material material) {
        Map<String, Object> result = new HashMap<>();
        boolean success = materialService.updateById(material);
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
    public Map<String, Object> deleteMaterial(@PathVariable Long id) {
        Map<String, Object> result = new HashMap<>();
        boolean success = materialService.removeById(id);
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