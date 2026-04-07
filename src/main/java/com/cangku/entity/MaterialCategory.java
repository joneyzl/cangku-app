package com.cangku.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
@TableName("ck_material_category")
public class MaterialCategory {
    private Long id;
    private String categoryName;
    private Long parentId;
    private Integer sort;
    private Date createTime;
    private Date updateTime;
    
    // 关联属性
    private List<MaterialCategory> children;
}