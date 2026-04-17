package com.xianyu.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.xianyu.entity.Message;

import java.util.List;

public interface MessageService extends IService<Message> {

    List<Message> getByCommodityId(Integer commodityId);
}
