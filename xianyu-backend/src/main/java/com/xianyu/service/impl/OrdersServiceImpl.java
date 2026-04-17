package com.xianyu.service.impl;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.RandomUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xianyu.entity.Commodity;
import com.xianyu.entity.Orders;
import com.xianyu.mapper.CommodityMapper;
import com.xianyu.mapper.OrdersMapper;
import com.xianyu.service.OrdersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;

@Service
public class OrdersServiceImpl extends ServiceImpl<OrdersMapper, Orders> implements OrdersService {

    @Autowired
    private CommodityMapper commodityMapper;

    @Override
    public IPage<Orders> getByBuyerId(Integer pageNum, Integer pageSize, Integer userId) {
        Page<Orders> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<Orders> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Orders::getUserId, userId)
                .orderByDesc(Orders::getCreateTime);
        return this.page(page, wrapper);
    }

    @Override
    public IPage<Orders> getBySellerId(Integer pageNum, Integer pageSize, Integer userId) {
        Page<Orders> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<Orders> wrapper = new LambdaQueryWrapper<>();
        wrapper.inSql(Orders::getCommodityId, 
                "SELECT id FROM commodity WHERE userId = " + userId)
                .orderByDesc(Orders::getCreateTime);
        return this.page(page, wrapper);
    }

    @Override
    public String generateOrderId() {
        String datePart = DateUtil.format(new Date(), "yyyyMMddHHmmss");
        String randomPart = RandomUtil.randomNumbers(4);
        return "XY" + datePart + randomPart;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Orders createOrder(Orders order) {
        order.setOrderId(generateOrderId());
        order.setCreateTime(new Date());
        order.setZhuangtai(1);
        this.save(order);
        
        Commodity commodity = commodityMapper.selectById(order.getCommodityId());
        if (commodity != null) {
            commodity.setState(false);
            commodityMapper.updateById(commodity);
        }
        return order;
    }

    @Override
    public List<Orders> getRecentOrders(Integer limit) {
        LambdaQueryWrapper<Orders> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByDesc(Orders::getCreateTime)
                .last("LIMIT " + limit);
        return this.list(wrapper);
    }
}
