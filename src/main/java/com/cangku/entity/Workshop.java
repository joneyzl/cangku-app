package com.cangku.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

@Data
@TableName("ck_workshop")
public class Workshop {
    private Long id;
    private String workshopName;
    private String manager;
    private String phone;
    private Integer status;
    private Date createTime;
    private Date updateTime;
}