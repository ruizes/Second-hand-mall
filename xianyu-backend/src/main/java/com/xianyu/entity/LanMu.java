package com.xianyu.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

@Data
@TableName("lanmu")
public class LanMu implements Serializable {

    @TableId(type = IdType.AUTO)
    private Integer id;

    private String name;

    private String shangJiLanMu;

    private String adminName;

    private Date date;

    private String yijilm;

    private Integer lanMuId;
}
