package com.cangku.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/statistics")
public class StatisticsController {
    
    @GetMapping("/inbound")
    public Map<String, Object> getInboundStatistics(@RequestParam(required = false) String startDate, 
                                                  @RequestParam(required = false) String endDate) {
        Map<String, Object> result = new HashMap<>();
        
        // 模拟入库统计数据
        List<Map<String, Object>> list = new ArrayList<>();
        Map<String, Object> item1 = new HashMap<>();
        item1.put("date", "2023-04-01");
        item1.put("orderNo", "RK20230401001");
        item1.put("materialName", "电阻");
        item1.put("quantity", 100);
        item1.put("amount", 10.00);
        item1.put("warehouseName", "主仓库");
        list.add(item1);
        
        Map<String, Object> item2 = new HashMap<>();
        item2.put("date", "2023-04-02");
        item2.put("orderNo", "RK20230402001");
        item2.put("materialName", "电容");
        item2.put("quantity", 50);
        item2.put("amount", 10.00);
        item2.put("warehouseName", "主仓库");
        list.add(item2);
        
        Map<String, Object> item3 = new HashMap<>();
        item3.put("date", "2023-04-03");
        item3.put("orderNo", "RK20230403001");
        item3.put("materialName", "螺丝");
        item3.put("quantity", 500);
        item3.put("amount", 25.00);
        item3.put("warehouseName", "备用仓库");
        list.add(item3);
        
        Map<String, Object> item4 = new HashMap<>();
        item4.put("date", "2023-04-04");
        item4.put("orderNo", "RK20230404001");
        item4.put("materialName", "包装盒");
        item4.put("quantity", 100);
        item4.put("amount", 100.00);
        item4.put("warehouseName", "备用仓库");
        list.add(item4);
        
        // 模拟图表数据
        Map<String, Object> chart = new HashMap<>();
        Map<String, Object> trend = new HashMap<>();
        trend.put("dates", new String[]{"4月1日", "4月2日", "4月3日", "4月4日", "4月5日", "4月6日", "4月7日"});
        trend.put("quantities", new int[]{100, 50, 500, 100, 200, 300, 400});
        trend.put("amounts", new double[]{10, 10, 25, 100, 50, 75, 120});
        chart.put("trend", trend);
        
        List<Map<String, Object>> material = new ArrayList<>();
        Map<String, Object> material1 = new HashMap<>();
        material1.put("value", 100);
        material1.put("name", "电阻");
        material.add(material1);
        
        Map<String, Object> material2 = new HashMap<>();
        material2.put("value", 50);
        material2.put("name", "电容");
        material.add(material2);
        
        Map<String, Object> material3 = new HashMap<>();
        material3.put("value", 500);
        material3.put("name", "螺丝");
        material.add(material3);
        
        Map<String, Object> material4 = new HashMap<>();
        material4.put("value", 100);
        material4.put("name", "包装盒");
        material.add(material4);
        
        chart.put("material", material);
        
        Map<String, Object> data = new HashMap<>();
        data.put("list", list);
        data.put("chart", chart);
        
        result.put("code", 200);
        result.put("message", "获取入库统计数据成功");
        result.put("data", data);
        
        return result;
    }
    
    @GetMapping("/outbound")
    public Map<String, Object> getOutboundStatistics(@RequestParam(required = false) String startDate, 
                                                   @RequestParam(required = false) String endDate) {
        Map<String, Object> result = new HashMap<>();
        
        // 模拟出库统计数据
        List<Map<String, Object>> list = new ArrayList<>();
        Map<String, Object> item1 = new HashMap<>();
        item1.put("date", "2023-04-01");
        item1.put("orderNo", "CK20230401001");
        item1.put("materialName", "电阻");
        item1.put("quantity", 50);
        item1.put("amount", 5.00);
        item1.put("warehouseName", "主仓库");
        list.add(item1);
        
        Map<String, Object> item2 = new HashMap<>();
        item2.put("date", "2023-04-02");
        item2.put("orderNo", "CK20230402001");
        item2.put("materialName", "电容");
        item2.put("quantity", 30);
        item2.put("amount", 6.00);
        item2.put("warehouseName", "主仓库");
        list.add(item2);
        
        Map<String, Object> item3 = new HashMap<>();
        item3.put("date", "2023-04-03");
        item3.put("orderNo", "CK20230403001");
        item3.put("materialName", "螺丝");
        item3.put("quantity", 200);
        item3.put("amount", 10.00);
        item3.put("warehouseName", "备用仓库");
        list.add(item3);
        
        Map<String, Object> item4 = new HashMap<>();
        item4.put("date", "2023-04-04");
        item4.put("orderNo", "CK20230404001");
        item4.put("materialName", "包装盒");
        item4.put("quantity", 50);
        item4.put("amount", 50.00);
        item4.put("warehouseName", "备用仓库");
        list.add(item4);
        
        // 模拟图表数据
        Map<String, Object> chart = new HashMap<>();
        Map<String, Object> trend = new HashMap<>();
        trend.put("dates", new String[]{"4月1日", "4月2日", "4月3日", "4月4日", "4月5日", "4月6日", "4月7日"});
        trend.put("quantities", new int[]{50, 30, 200, 50, 100, 150, 200});
        trend.put("amounts", new double[]{5, 6, 10, 50, 25, 37.5, 60});
        chart.put("trend", trend);
        
        List<Map<String, Object>> material = new ArrayList<>();
        Map<String, Object> material1 = new HashMap<>();
        material1.put("value", 50);
        material1.put("name", "电阻");
        material.add(material1);
        
        Map<String, Object> material2 = new HashMap<>();
        material2.put("value", 30);
        material2.put("name", "电容");
        material.add(material2);
        
        Map<String, Object> material3 = new HashMap<>();
        material3.put("value", 200);
        material3.put("name", "螺丝");
        material.add(material3);
        
        Map<String, Object> material4 = new HashMap<>();
        material4.put("value", 50);
        material4.put("name", "包装盒");
        material.add(material4);
        
        chart.put("material", material);
        
        Map<String, Object> data = new HashMap<>();
        data.put("list", list);
        data.put("chart", chart);
        
        result.put("code", 200);
        result.put("message", "获取出库统计数据成功");
        result.put("data", data);
        
        return result;
    }
}