package com.cangku.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
@TableName("ck_transfer_order")
public class TransferOrder {
    private Long id;
    private String transferNo;
    private String transferReason;
    private Long sourceWarehouseId;
    private Long targetWarehouseId;
    private Double totalAmount;
    private Integer transferStatus;
    private Date createTime;
    private Date updateTime;
    
    // 关联属性
    private String sourceWarehouseName;
    private String targetWarehouseName;
    private List<TransferOrderDetail> details;
}