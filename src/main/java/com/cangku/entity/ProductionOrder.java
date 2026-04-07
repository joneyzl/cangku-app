package com.cangku.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
@TableName("ck_production_order")
public class ProductionOrder {
    private Long id;
    private String orderNo;
    private Long workshopId;
    private Double totalAmount;
    private Integer status;
    private Date createTime;
    private Date updateTime;
    
    // 关联属性
    @TableField(exist = false)
    private String workshopName;
    @TableField(exist = false)
    private List<ProductionOrderDetail> details;
}