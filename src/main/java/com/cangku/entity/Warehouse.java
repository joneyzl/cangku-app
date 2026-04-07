package com.cangku.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

@Data
@TableName("ck_warehouse")
public class Warehouse {
    private Long id;
    private String warehouseName;
    private String address;
    private String manager;
    private String phone;
    private Integer status;
    private Date createTime;
    private Date updateTime;
}