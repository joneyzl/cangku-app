package com.cangku.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
@TableName("ck_outbound_order")
public class OutboundOrder {
    private Long id;
    private String orderNo;
    private Integer orderType;
    private Long warehouseId;
    private Long workshopId;
    private Double totalAmount;
    private Integer status;
    private Date createTime;
    private Date updateTime;
    
    // 关联属性
    @TableField(exist = false)
    private String warehouseName;
    @TableField(exist = false)
    private String workshopName;
    @TableField(exist = false)
    private List<OutboundOrderDetail> details;
}