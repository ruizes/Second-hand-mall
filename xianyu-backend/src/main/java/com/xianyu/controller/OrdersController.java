package com.xianyu.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.xianyu.common.Result;
import com.xianyu.common.ResultPage;
import com.xianyu.context.UserContext;
import com.xianyu.entity.Orders;
import com.xianyu.service.OrdersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/order")
public class OrdersController {

    @Autowired
    private OrdersService ordersService;

    @GetMapping("/my")
    public Result<ResultPage<Orders>> myOrders(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize) {
        Integer userId = UserContext.getUserId();
        if (userId == null) {
            return Result.error(401, "未登录");
        }

        IPage<Orders> page = ordersService.getByBuyerId(pageNum, pageSize, userId);
        ResultPage<Orders> resultPage = new ResultPage<>(
                page.getRecords(),
                page.getTotal(),
                page.getSize(),
                page.getCurrent(),
                page.getPages()
        );
        return Result.success(resultPage);
    }

    @GetMapping("/my/sold")
    public Result<ResultPage<Orders>> mySoldOrders(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize) {
        Integer userId = UserContext.getUserId();
        if (userId == null) {
            return Result.error(401, "未登录");
        }

        IPage<Orders> page = ordersService.getBySellerId(pageNum, pageSize, userId);
        ResultPage<Orders> resultPage = new ResultPage<>(
                page.getRecords(),
                page.getTotal(),
                page.getSize(),
                page.getCurrent(),
                page.getPages()
        );
        return Result.success(resultPage);
    }

    @GetMapping("/detail/{id}")
    public Result<Orders> detail(@PathVariable Integer id) {
        Integer userId = UserContext.getUserId();
        if (userId == null) {
            return Result.error(401, "未登录");
        }

        Orders order = ordersService.getById(id);
        if (order == null) {
            return Result.error("订单不存在");
        }

        if (!order.getUserId().equals(userId) && !UserContext.getIsAdmin()) {
            return Result.error("无权查看此订单");
        }

        return Result.success(order);
    }

    @PostMapping("/create")
    public Result<Orders> create(@RequestBody Orders order) {
        Integer userId = UserContext.getUserId();
        if (userId == null) {
            return Result.error(401, "未登录");
        }

        order.setUserId(userId);
        Orders createdOrder = ordersService.createOrder(order);
        return Result.success("下单成功", createdOrder);
    }

    @PutMapping("/pay/{id}")
    public Result<Orders> pay(@PathVariable Integer id) {
        Integer userId = UserContext.getUserId();
        if (userId == null) {
            return Result.error(401, "未登录");
        }

        Orders order = ordersService.getById(id);
        if (order == null) {
            return Result.error("订单不存在");
        }

        if (!order.getUserId().equals(userId)) {
            return Result.error("无权操作此订单");
        }

        if (order.getZhuangtai() != 1) {
            return Result.error("订单状态不允许支付");
        }

        order.setZhuangtai(2);
        ordersService.updateById(order);
        return Result.success("支付成功", order);
    }

    @PutMapping("/ship/{id}")
    public Result<Orders> ship(@PathVariable Integer id, @RequestBody Orders updateOrder) {
        Integer userId = UserContext.getUserId();
        if (userId == null) {
            return Result.error(401, "未登录");
        }

        Orders order = ordersService.getById(id);
        if (order == null) {
            return Result.error("订单不存在");
        }

        if (order.getZhuangtai() != 2) {
            return Result.error("订单状态不允许发货");
        }

        order.setKuaidi(updateOrder.getKuaidi());
        order.setKuaididanhao(updateOrder.getKuaididanhao());
        order.setZhuangtai(3);
        ordersService.updateById(order);
        return Result.success("发货成功", order);
    }

    @PutMapping("/receive/{id}")
    public Result<Orders> receive(@PathVariable Integer id) {
        Integer userId = UserContext.getUserId();
        if (userId == null) {
            return Result.error(401, "未登录");
        }

        Orders order = ordersService.getById(id);
        if (order == null) {
            return Result.error("订单不存在");
        }

        if (!order.getUserId().equals(userId)) {
            return Result.error("无权操作此订单");
        }

        if (order.getZhuangtai() != 3) {
            return Result.error("订单状态不允许确认收货");
        }

        order.setZhuangtai(4);
        ordersService.updateById(order);
        return Result.success("确认收货成功", order);
    }

    @GetMapping("/recent")
    public Result<List<Orders>> getRecentOrders(
            @RequestParam(defaultValue = "3") Integer limit) {
        List<Orders> orders = ordersService.getRecentOrders(limit);
        return Result.success(orders);
    }
}
