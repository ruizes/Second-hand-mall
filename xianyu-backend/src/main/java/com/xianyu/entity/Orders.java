package com.xianyu.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

@Data
@TableName("orders")
public class Orders implements Serializable {

    @TableId(type = IdType.AUTO)
    private Integer id;

    private String orderId;

    private Float merMoney;

    private Integer zhuangtai;

    private String zhifu;

    private String peisong;

    private String beizhu;

    private String kuaidi;

    private String kuaididanhao;

    private Date createTime;

    private Integer userId;

    private Integer commodityId;

    private Integer addressId;
}
