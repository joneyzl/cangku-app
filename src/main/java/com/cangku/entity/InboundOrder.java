package com.cangku.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
@TableName("ck_inbound_order")
public class InboundOrder {
    private Long id;
    private String orderNo;
    private Integer orderType;
    private Long supplierId;
    private Long warehouseId;
    private Double totalAmount;
    private Integer status;
    private Date createTime;
    private Date updateTime;
    
    // 关联属性
    @TableField(exist = false)
    private String supplierName;
    @TableField(exist = false)
    private String warehouseName;
    @TableField(exist = false)
    private List<InboundOrderDetail> details;
}