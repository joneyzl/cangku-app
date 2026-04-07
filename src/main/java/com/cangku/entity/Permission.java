package com.cangku.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
@TableName("ck_permission")
public class Permission {
    private Long id;
    private String permissionName;
    private String permissionCode;
    private Long parentId;
    private Integer type;
    private String url;
    private String icon;
    private Integer sort;
    private Date createTime;
    private Date updateTime;
    
    // 关联属性
    private List<Permission> children;
}