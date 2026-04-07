package com.cangku.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

@Data
@TableName("ck_material_group")
public class MaterialGroup {
    private Long id;
    private String groupName;
    private String description;
    private Date createTime;
    private Date updateTime;
}