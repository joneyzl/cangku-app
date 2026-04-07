package com.cangku.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

@Data
@TableName("ck_material")
public class Material {
    private Long id;
    private String materialCode;
    private String materialName;
    private Long categoryId;
    private Long groupId;
    private String specification;
    private String unit;
    private Double price;
    private Integer minStock;
    private Integer maxStock;
    private Integer status;
    private Date createTime;
    private Date updateTime;
    
    // 关联属性
    @TableField(exist = false)
    private String categoryName;
    @TableField(exist = false)
    private String groupName;
}