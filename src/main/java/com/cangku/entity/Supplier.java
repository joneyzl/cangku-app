package com.cangku.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

@Data
@TableName("ck_supplier")
public class Supplier {
    private Long id;
    private String supplierName;
    private String contactPerson;
    private String phone;
    private String address;
    private Integer status;
    private Date createTime;
    private Date updateTime;
}