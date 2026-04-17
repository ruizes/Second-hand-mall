package com.xianyu.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.xianyu.entity.Orders;

import java.util.List;

public interface OrdersService extends IService<Orders> {

    IPage<Orders> getByBuyerId(Integer pageNum, Integer pageSize, Integer userId);

    IPage<Orders> getBySellerId(Integer pageNum, Integer pageSize, Integer userId);

    String generateOrderId();

    Orders createOrder(Orders order);

    List<Orders> getRecentOrders(Integer limit);
}
