package com.cangku.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cangku.entity.ProductionOrder;

public interface ProductionOrderService extends IService<ProductionOrder> {
    boolean saveOrder(ProductionOrder order);
}