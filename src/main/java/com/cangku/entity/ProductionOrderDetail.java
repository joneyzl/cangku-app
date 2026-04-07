package com.cangku.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("ck_production_order_detail")
public class ProductionOrderDetail {
    private Long id;
    private Long orderId;
    private Long materialId;
    private Double quantity;
    private Double price;
    private Double amount;
    
    // 关联属性
    @TableField(exist = false)
    private String materialName;
    @TableField(exist = false)
    private String specification;
    @TableField(exist = false)
    private String unit;
}