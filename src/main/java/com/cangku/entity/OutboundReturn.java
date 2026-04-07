package com.cangku.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
@TableName("ck_outbound_return")
public class OutboundReturn {
    private Long id;
    private String returnNo;
    private Long originalOrderId;
    private Long warehouseId;
    private Long workshopId;
    private Double totalAmount;
    private Integer status;
    private Date createTime;
    private Date updateTime;
    
    // 关联属性
    private String originalOrderNo;
    private String warehouseName;
    private String workshopName;
    private List<OutboundReturnDetail> details;
}