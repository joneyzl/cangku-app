package com.cangku.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.cangku.entity.TransferOrder;
import com.cangku.service.TransferOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/transfer/order")
public class TransferOrderController {
    
    @Autowired
    private TransferOrderService transferOrderService;
    
    @GetMapping("/list")
    public Map<String, Object> getTransferOrderList(@RequestParam(defaultValue = "1") Integer page, 
                                                 @RequestParam(defaultValue = "10") Integer limit, 
                                                 @RequestParam(required = false) String transferNo) {
        Map<String, Object> result = new HashMap<>();
        IPage<TransferOrder> transferOrderPage = new Page<>(page, limit);
        // 这里可以根据需要添加查询条件
        transferOrderService.page(transferOrderPage);
        result.put("code", 200);
        result.put("data", transferOrderPage.getRecords());
        result.put("total", transferOrderPage.getTotal());
        return result;
    }
    
    @PostMapping("/add")
    public Map<String, Object> addTransferOrder(@RequestBody TransferOrder order) {
        Map<String, Object> result = new HashMap<>();
        boolean success = transferOrderService.saveOrder(order);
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
    public Map<String, Object> updateTransferOrder(@RequestBody TransferOrder order) {
        Map<String, Object> result = new HashMap<>();
        boolean success = transferOrderService.updateById(order);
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
    public Map<String, Object> deleteTransferOrder(@PathVariable Long id) {
        Map<String, Object> result = new HashMap<>();
        boolean success = transferOrderService.removeById(id);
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