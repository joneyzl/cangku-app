package com.cangku.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

@Data
@TableName("ck_quality_inspection")
public class QualityInspection {
    private Long id;
    private String inspectionNo;
    private Integer inspectionType;
    private Long orderId;
    private Long materialId;
    private Double quantity;
    private String inspector;
    private Integer inspectionStatus;
    private String result;
    private Date createTime;
    private Date updateTime;
    
    // 关联属性
    private String materialName;
    private String specification;
    private String unit;
    private String orderNo;
}