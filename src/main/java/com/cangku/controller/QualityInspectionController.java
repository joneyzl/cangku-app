package com.cangku.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.cangku.entity.QualityInspection;
import com.cangku.service.QualityInspectionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/quality/inspection")
public class QualityInspectionController {
    
    @Autowired
    private QualityInspectionService qualityInspectionService;
    
    @GetMapping("/list")
    public Map<String, Object> getQualityInspectionList(@RequestParam(defaultValue = "1") Integer page, 
                                                     @RequestParam(defaultValue = "10") Integer limit, 
                                                     @RequestParam(required = false) String inspectionNo) {
        Map<String, Object> result = new HashMap<>();
        IPage<QualityInspection> qualityInspectionPage = new Page<>(page, limit);
        // 这里可以根据需要添加查询条件
        qualityInspectionService.page(qualityInspectionPage);
        result.put("code", 200);
        result.put("data", qualityInspectionPage.getRecords());
        result.put("total", qualityInspectionPage.getTotal());
        return result;
    }
    
    @PostMapping("/add")
    public Map<String, Object> addQualityInspection(@RequestBody QualityInspection inspection) {
        Map<String, Object> result = new HashMap<>();
        boolean success = qualityInspectionService.save(inspection);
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
    public Map<String, Object> updateQualityInspection(@RequestBody QualityInspection inspection) {
        Map<String, Object> result = new HashMap<>();
        boolean success = qualityInspectionService.updateById(inspection);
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
    public Map<String, Object> deleteQualityInspection(@PathVariable Long id) {
        Map<String, Object> result = new HashMap<>();
        boolean success = qualityInspectionService.removeById(id);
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