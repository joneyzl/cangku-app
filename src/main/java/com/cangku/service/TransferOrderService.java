package com.cangku.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cangku.entity.TransferOrder;

public interface TransferOrderService extends IService<TransferOrder> {
    boolean saveOrder(TransferOrder order);
}