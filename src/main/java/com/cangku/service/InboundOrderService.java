package com.cangku.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cangku.entity.InboundOrder;

public interface InboundOrderService extends IService<InboundOrder> {
    boolean saveOrder(InboundOrder order);
}