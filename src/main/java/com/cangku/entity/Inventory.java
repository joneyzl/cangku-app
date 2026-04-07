package com.cangku.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

@Data
@TableName("ck_inventory")
public class Inventory {
    private Long id;
    private Long materialId;
    private Long warehouseId;
    private Long locationId;
    private Double quantity;
    private Date createTime;
    private Date updateTime;
    
    // 关联属性
    private String materialName;
    private String specification;
    private String unit;
    private String warehouseName;
    private String locationName;
}