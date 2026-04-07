package com.cangku.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("ck_transfer_order_detail")
public class TransferOrderDetail {
    private Long id;
    private Long transferId;
    private Long materialId;
    private Double quantity;
    private Double price;
    private Double amount;
    
    // 关联属性
    private String materialName;
    private String specification;
    private String unit;
}