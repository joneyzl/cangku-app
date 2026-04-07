package com.cangku.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
@TableName("ck_user")
public class User {
    private Long id;
    private String username;
    private String password;
    private String name;
    private String phone;
    private String email;
    private Long departmentId;
    private Long positionId;
    private Integer status;
    private Date createTime;
    private Date updateTime;
    
    // 关联属性
    private List<Role> roles;
}