package com.cangku.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

@Data
@TableName("ck_location")
public class Location {
    private Long id;
    private Long warehouseId;
    private String locationCode;
    private String locationName;
    private Integer status;
    private Date createTime;
    private Date updateTime;
    
    // 关联属性
    private String warehouseName;
}