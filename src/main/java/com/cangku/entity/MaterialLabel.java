package com.cangku.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

@Data
@TableName("ck_material_label")
public class MaterialLabel {
    private Long id;
    private Long materialId;
    private String labelName;
    private Date createTime;
    private Date updateTime;
    
    // 关联属性
    private String materialName;
}