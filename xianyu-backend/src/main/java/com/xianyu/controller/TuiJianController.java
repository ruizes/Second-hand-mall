package com.xianyu.controller;

import com.xianyu.common.Result;
import com.xianyu.entity.TuiJian;
import com.xianyu.service.TuiJianService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tuijian")
public class TuiJianController {

    @Autowired
    private TuiJianService tuiJianService;

    @GetMapping("/list")
    public Result<List<TuiJian>> list() {
        List<TuiJian> tuiJians = tuiJianService.list();
        return Result.success(tuiJians);
    }

    @GetMapping("/recent")
    public Result<List<TuiJian>> getRecentTuiJian(
            @RequestParam(defaultValue = "12") Integer limit) {
        List<TuiJian> tuiJians = tuiJianService.getRecentTuiJian(limit);
        return Result.success(tuiJians);
    }

    @GetMapping("/detail/{id}")
    public Result<TuiJian> detail(@PathVariable Integer id) {
        TuiJian tuiJian = tuiJianService.getById(id);
        if (tuiJian == null) {
            return Result.error("推荐不存在");
        }
        return Result.success(tuiJian);
    }
}
