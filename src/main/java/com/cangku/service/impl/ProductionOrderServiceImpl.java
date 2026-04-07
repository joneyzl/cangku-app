package com.cangku.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cangku.entity.ProductionOrder;
import com.cangku.entity.ProductionOrderDetail;
import com.cangku.mapper.ProductionOrderMapper;
import com.cangku.mapper.ProductionOrderDetailMapper;
import com.cangku.service.ProductionOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ProductionOrderServiceImpl extends ServiceImpl<ProductionOrderMapper, ProductionOrder> implements ProductionOrderService {
    
    @Autowired
    private ProductionOrderDetailMapper productionOrderDetailMapper;
    
    @Override
    @Transactional
    public boolean saveOrder(ProductionOrder order) {
        // 生成订单号
        String orderNo = "SC" + System.currentTimeMillis();
        order.setOrderNo(orderNo);
        
        // 保存生产订单
        boolean success = this.save(order);
        if (success) {
            // 保存生产订单详情
            List<ProductionOrderDetail> details = order.getDetails();
            if (details != null && !details.isEmpty()) {
                for (ProductionOrderDetail detail : details) {
                    detail.setOrderId(order.getId());
                    productionOrderDetailMapper.insert(detail);
                }
            }
        }
        return success;
    }
}