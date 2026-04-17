package com.xianyu.controller.admin;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.xianyu.common.Result;
import com.xianyu.common.ResultPage;
import com.xianyu.context.UserContext;
import com.xianyu.entity.Orders;
import com.xianyu.service.OrdersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/order")
public class AdminOrdersController {

    @Autowired
    private OrdersService ordersService;

    private boolean isAdmin() {
        return UserContext.getIsAdmin() != null && UserContext.getIsAdmin();
    }

    @GetMapping("/list")
    public Result<ResultPage<Orders>> list(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) String orderId,
            @RequestParam(required = false) Integer zhuangtai) {
        if (!isAdmin()) {
            return Result.error(403, "无权限");
        }

        Page<Orders> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<Orders> wrapper = new LambdaQueryWrapper<>();
        if (orderId != null && !orderId.isEmpty()) {
            wrapper.like(Orders::getOrderId, orderId);
        }
        if (zhuangtai != null) {
            wrapper.eq(Orders::getZhuangtai, zhuangtai);
        }
        wrapper.orderByDesc(Orders::getCreateTime);

        IPage<Orders> resultPage = ordersService.page(page, wrapper);
        ResultPage<Orders> result = new ResultPage<>(
                resultPage.getRecords(),
                resultPage.getTotal(),
                resultPage.getSize(),
                resultPage.getCurrent(),
                resultPage.getPages()
        );
        return Result.success(result);
    }

    @GetMapping("/detail/{id}")
    public Result<Orders> detail(@PathVariable Integer id) {
        if (!isAdmin()) {
            return Result.error(403, "无权限");
        }

        Orders order = ordersService.getById(id);
        if (order == null) {
            return Result.error("订单不存在");
        }
        return Result.success(order);
    }

    @PutMapping("/update/{id}")
    public Result<Orders> update(@PathVariable Integer id, @RequestBody Orders order) {
        if (!isAdmin()) {
            return Result.error(403, "无权限");
        }

        Orders existOrder = ordersService.getById(id);
        if (existOrder == null) {
            return Result.error("订单不存在");
        }

        order.setId(id);
        ordersService.updateById(order);
        return Result.success("更新成功", ordersService.getById(id));
    }

    @DeleteMapping("/delete/{id}")
    public Result<String> delete(@PathVariable Integer id) {
        if (!isAdmin()) {
            return Result.error(403, "无权限");
        }

        ordersService.removeById(id);
        return Result.success("删除成功");
    }
}
