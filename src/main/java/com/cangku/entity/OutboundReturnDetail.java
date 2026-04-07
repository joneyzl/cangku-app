package com.cangku.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("ck_outbound_return_detail")
public class OutboundReturnDetail {
    private Long id;
    private Long returnId;
    private Long materialId;
    private Double quantity;
    private Double price;
    private Double amount;
    
    // 关联属性
    private String materialName;
    private String specification;
    private String unit;
}