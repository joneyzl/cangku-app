package com.cangku.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.cangku.entity.ProductionOrder;
import com.cangku.service.ProductionOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/production/order")
public class ProductionOrderController {
    
    @Autowired
    private ProductionOrderService productionOrderService;
    
    @GetMapping("/list")
    public Map<String, Object> getProductionOrderList(@RequestParam(defaultValue = "1") Integer page, 
                                                   @RequestParam(defaultValue = "10") Integer limit, 
                                                   @RequestParam(required = false) String orderNo) {
        Map<String, Object> result = new HashMap<>();
        IPage<ProductionOrder> productionOrderPage = new Page<>(page, limit);
        // 这里可以根据需要添加查询条件
        productionOrderService.page(productionOrderPage);
        result.put("code", 200);
        result.put("data", productionOrderPage.getRecords());
        result.put("total", productionOrderPage.getTotal());
        return result;
    }
    
    @PostMapping("/add")
    public Map<String, Object> addProductionOrder(@RequestBody ProductionOrder order) {
        Map<String, Object> result = new HashMap<>();
        boolean success = productionOrderService.saveOrder(order);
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
    public Map<String, Object> updateProductionOrder(@RequestBody ProductionOrder order) {
        Map<String, Object> result = new HashMap<>();
        boolean success = productionOrderService.updateById(order);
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
    public Map<String, Object> deleteProductionOrder(@PathVariable Long id) {
        Map<String, Object> result = new HashMap<>();
        boolean success = productionOrderService.removeById(id);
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