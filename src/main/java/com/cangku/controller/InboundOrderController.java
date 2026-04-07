package com.cangku.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.cangku.entity.InboundOrder;
import com.cangku.service.InboundOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/purchase/inbound_order")
public class InboundOrderController {
    
    @Autowired
    private InboundOrderService inboundOrderService;
    
    @GetMapping("/list")
    public Map<String, Object> getInboundOrderList(@RequestParam(defaultValue = "1") Integer page, 
                                                @RequestParam(defaultValue = "10") Integer limit, 
                                                @RequestParam(required = false) String orderNo) {
        Map<String, Object> result = new HashMap<>();
        IPage<InboundOrder> inboundOrderPage = new Page<>(page, limit);
        // 这里可以根据需要添加查询条件
        inboundOrderService.page(inboundOrderPage);
        result.put("code", 200);
        result.put("data", inboundOrderPage.getRecords());
        result.put("total", inboundOrderPage.getTotal());
        return result;
    }
    
    @PostMapping("/add")
    public Map<String, Object> addInboundOrder(@RequestBody InboundOrder order) {
        Map<String, Object> result = new HashMap<>();
        boolean success = inboundOrderService.saveOrder(order);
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
    public Map<String, Object> updateInboundOrder(@RequestBody InboundOrder order) {
        Map<String, Object> result = new HashMap<>();
        boolean success = inboundOrderService.updateById(order);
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
    public Map<String, Object> deleteInboundOrder(@PathVariable Long id) {
        Map<String, Object> result = new HashMap<>();
        boolean success = inboundOrderService.removeById(id);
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