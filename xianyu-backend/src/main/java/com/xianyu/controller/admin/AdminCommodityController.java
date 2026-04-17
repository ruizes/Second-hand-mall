package com.xianyu.controller.admin;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.xianyu.common.Result;
import com.xianyu.common.ResultPage;
import com.xianyu.context.UserContext;
import com.xianyu.entity.Commodity;
import com.xianyu.service.CommodityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/commodity")
public class AdminCommodityController {

    @Autowired
    private CommodityService commodityService;

    private boolean isAdmin() {
        return UserContext.getIsAdmin() != null && UserContext.getIsAdmin();
    }

    @GetMapping("/list")
    public Result<ResultPage<Commodity>> list(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) String name,
            @RequestParam(required = false) Boolean state) {
        if (!isAdmin()) {
            return Result.error(403, "无权限");
        }

        Page<Commodity> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<Commodity> wrapper = new LambdaQueryWrapper<>();
        if (name != null && !name.isEmpty()) {
            wrapper.like(Commodity::getName, name);
        }
        if (state != null) {
            wrapper.eq(Commodity::getState, state);
        }
        wrapper.orderByDesc(Commodity::getDate);

        IPage<Commodity> resultPage = commodityService.page(page, wrapper);
        ResultPage<Commodity> result = new ResultPage<>(
                resultPage.getRecords(),
                resultPage.getTotal(),
                resultPage.getSize(),
                resultPage.getCurrent(),
                resultPage.getPages()
        );
        return Result.success(result);
    }

    @GetMapping("/detail/{id}")
    public Result<Commodity> detail(@PathVariable Integer id) {
        if (!isAdmin()) {
            return Result.error(403, "无权限");
        }

        Commodity commodity = commodityService.getById(id);
        if (commodity == null) {
            return Result.error("商品不存在");
        }
        return Result.success(commodity);
    }

    @PutMapping("/update/{id}")
    public Result<Commodity> update(@PathVariable Integer id, @RequestBody Commodity commodity) {
        if (!isAdmin()) {
            return Result.error(403, "无权限");
        }

        Commodity existCommodity = commodityService.getById(id);
        if (existCommodity == null) {
            return Result.error("商品不存在");
        }

        commodity.setId(id);
        commodityService.updateById(commodity);
        return Result.success("更新成功", commodityService.getById(id));
    }

    @PutMapping("/state/{id}")
    public Result<Commodity> updateState(@PathVariable Integer id, @RequestParam Boolean state) {
        if (!isAdmin()) {
            return Result.error(403, "无权限");
        }

        Commodity commodity = commodityService.getById(id);
        if (commodity == null) {
            return Result.error("商品不存在");
        }

        commodity.setState(state);
        commodityService.updateById(commodity);
        return Result.success("更新成功", commodity);
    }

    @DeleteMapping("/delete/{id}")
    public Result<String> delete(@PathVariable Integer id) {
        if (!isAdmin()) {
            return Result.error(403, "无权限");
        }

        commodityService.removeById(id);
        return Result.success("删除成功");
    }
}
