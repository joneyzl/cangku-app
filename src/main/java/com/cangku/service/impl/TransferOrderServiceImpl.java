package com.cangku.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cangku.entity.TransferOrder;
import com.cangku.entity.TransferOrderDetail;
import com.cangku.mapper.TransferOrderMapper;
import com.cangku.mapper.TransferOrderDetailMapper;
import com.cangku.service.TransferOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class TransferOrderServiceImpl extends ServiceImpl<TransferOrderMapper, TransferOrder> implements TransferOrderService {
    
    @Autowired
    private TransferOrderDetailMapper transferOrderDetailMapper;
    
    @Override
    @Transactional
    public boolean saveOrder(TransferOrder order) {
        // 保存调拨单
        boolean success = this.save(order);
        if (success) {
            // 保存调拨单详情
            List<TransferOrderDetail> details = order.getDetails();
            if (details != null && !details.isEmpty()) {
                for (TransferOrderDetail detail : details) {
                    detail.setTransferId(order.getId());
                    transferOrderDetailMapper.insert(detail);
                }
            }
        }
        return success;
    }
}