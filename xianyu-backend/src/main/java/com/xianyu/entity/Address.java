package com.xianyu.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;

@Data
@TableName("address")
public class Address implements Serializable {

    @TableId(type = IdType.AUTO)
    private Integer id;

    private String shName;

    private String diqu;

    private String addressName;

    private String guHua;

    private String phone;

    private String email;

    private Integer userId;
}
