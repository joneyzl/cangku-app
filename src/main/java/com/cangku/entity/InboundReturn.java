package com.cangku.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
@TableName("ck_inbound_return")
public class InboundReturn {
    private Long id;
    private String returnNo;
    private Long originalOrderId;
    private Long supplierId;
    private Long warehouseId;
    private Double totalAmount;
    private Integer status;
    private Date createTime;
    private Date updateTime;
    
    // 关联属性
    private String originalOrderNo;
    private String supplierName;
    private String warehouseName;
    private List<InboundReturnDetail> details;
}