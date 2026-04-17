package com.xianyu.controller.admin;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.xianyu.common.Result;
import com.xianyu.common.ResultPage;
import com.xianyu.context.UserContext;
import com.xianyu.entity.TuiJian;
import com.xianyu.service.TuiJianService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Date;

@RestController
@RequestMapping("/admin/tuijian")
public class AdminTuiJianController {

    @Autowired
    private TuiJianService tuiJianService;

    private boolean isAdmin() {
        return UserContext.getIsAdmin() != null && UserContext.getIsAdmin();
    }

    @GetMapping("/list")
    public Result<ResultPage<TuiJian>> list(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize) {
        if (!isAdmin()) {
            return Result.error(403, "无权限");
        }

        Page<TuiJian> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<TuiJian> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByDesc(TuiJian::getDate);

        IPage<TuiJian> resultPage = tuiJianService.page(page, wrapper);
        ResultPage<TuiJian> result = new ResultPage<>(
                resultPage.getRecords(),
                resultPage.getTotal(),
                resultPage.getSize(),
                resultPage.getCurrent(),
                resultPage.getPages()
        );
        return Result.success(result);
    }

    @GetMapping("/detail/{id}")
    public Result<TuiJian> detail(@PathVariable Integer id) {
        if (!isAdmin()) {
            return Result.error(403, "无权限");
        }

        TuiJian tuiJian = tuiJianService.getById(id);
        if (tuiJian == null) {
            return Result.error("推荐不存在");
        }
        return Result.success(tuiJian);
    }

    @PostMapping("/add")
    public Result<TuiJian> add(@RequestBody TuiJian tuiJian) {
        if (!isAdmin()) {
            return Result.error(403, "无权限");
        }

        tuiJian.setDate(new Date());
        tuiJian.setAdminname(UserContext.getUsername());
        tuiJianService.save(tuiJian);
        return Result.success("添加成功", tuiJian);
    }

    @PutMapping("/update/{id}")
    public Result<TuiJian> update(@PathVariable Integer id, @RequestBody TuiJian tuiJian) {
        if (!isAdmin()) {
            return Result.error(403, "无权限");
        }

        TuiJian existTuiJian = tuiJianService.getById(id);
        if (existTuiJian == null) {
            return Result.error("推荐不存在");
        }

        tuiJian.setId(id);
        tuiJianService.updateById(tuiJian);
        return Result.success("更新成功", tuiJianService.getById(id));
    }

    @DeleteMapping("/delete/{id}")
    public Result<String> delete(@PathVariable Integer id) {
        if (!isAdmin()) {
            return Result.error(403, "无权限");
        }

        tuiJianService.removeById(id);
        return Result.success("删除成功");
    }
}
