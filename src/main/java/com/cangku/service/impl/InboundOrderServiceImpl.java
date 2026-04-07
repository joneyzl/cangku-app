package com.cangku.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cangku.entity.InboundOrder;
import com.cangku.entity.InboundOrderDetail;
import com.cangku.mapper.InboundOrderMapper;
import com.cangku.mapper.InboundOrderDetailMapper;
import com.cangku.service.InboundOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class InboundOrderServiceImpl extends ServiceImpl<InboundOrderMapper, InboundOrder> implements InboundOrderService {
    
    @Autowired
    private InboundOrderDetailMapper inboundOrderDetailMapper;
    
    @Override
    @Transactional
    public boolean saveOrder(InboundOrder order) {
        // 生成订单号
        String orderNo = "RK" + System.currentTimeMillis();
        order.setOrderNo(orderNo);
        
        // 保存入库单
        boolean success = this.save(order);
        if (success) {
            // 保存入库单详情
            List<InboundOrderDetail> details = order.getDetails();
            if (details != null && !details.isEmpty()) {
                for (InboundOrderDetail detail : details) {
                    detail.setOrderId(order.getId());
                    inboundOrderDetailMapper.insert(detail);
                }
            }
        }
        return success;
    }
}