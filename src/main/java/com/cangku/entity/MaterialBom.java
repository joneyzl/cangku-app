package com.cangku.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

@Data
@TableName("ck_material_bom")
public class MaterialBom {
    private Long id;
    private Long parentMaterialId;
    private Long childMaterialId;
    private Double quantity;
    private Date createTime;
    private Date updateTime;
    
    // 关联属性
    private String parentMaterialName;
    private String childMaterialName;
}