package com.xianyu.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

@Data
@TableName("commodity")
public class Commodity implements Serializable {

    @TableId(type = IdType.AUTO)
    private Integer id;

    private String name;

    private String imgUrl;

    private String canshuUrl;

    private Float yuanjia;

    private Float xianjia;

    private Float yunfei;

    private String miaoshu;

    private String address;

    private String zhenshiname;

    private Boolean oldOrNew;

    private Date date;

    private String phone;

    private Integer lanMuId;

    private Integer userId;

    private Boolean state;
}
