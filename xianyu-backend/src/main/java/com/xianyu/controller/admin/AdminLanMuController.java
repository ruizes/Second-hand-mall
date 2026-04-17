package com.xianyu.controller.admin;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.xianyu.common.Result;
import com.xianyu.context.UserContext;
import com.xianyu.entity.LanMu;
import com.xianyu.service.LanMuService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/admin/lanmu")
public class AdminLanMuController {

    @Autowired
    private LanMuService lanMuService;

    private boolean isAdmin() {
        return UserContext.getIsAdmin() != null && UserContext.getIsAdmin();
    }

    @GetMapping("/list")
    public Result<List<LanMu>> list() {
        if (!isAdmin()) {
            return Result.error(403, "无权限");
        }

        List<LanMu> lanMus = lanMuService.list();
        return Result.success(lanMus);
    }

    @GetMapping("/detail/{id}")
    public Result<LanMu> detail(@PathVariable Integer id) {
        if (!isAdmin()) {
            return Result.error(403, "无权限");
        }

        LanMu lanMu = lanMuService.getById(id);
        if (lanMu == null) {
            return Result.error("栏目不存在");
        }
        return Result.success(lanMu);
    }

    @PostMapping("/add")
    public Result<LanMu> add(@RequestBody LanMu lanMu) {
        if (!isAdmin()) {
            return Result.error(403, "无权限");
        }

        lanMu.setDate(new Date());
        lanMu.setAdminName(UserContext.getUsername());
        lanMuService.save(lanMu);
        return Result.success("添加成功", lanMu);
    }

    @PutMapping("/update/{id}")
    public Result<LanMu> update(@PathVariable Integer id, @RequestBody LanMu lanMu) {
        if (!isAdmin()) {
            return Result.error(403, "无权限");
        }

        LanMu existLanMu = lanMuService.getById(id);
        if (existLanMu == null) {
            return Result.error("栏目不存在");
        }

        lanMu.setId(id);
        lanMuService.updateById(lanMu);
        return Result.success("更新成功", lanMuService.getById(id));
    }

    @DeleteMapping("/delete/{id}")
    public Result<String> delete(@PathVariable Integer id) {
        if (!isAdmin()) {
            return Result.error(403, "无权限");
        }

        LambdaQueryWrapper<LanMu> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(LanMu::getLanMuId, id);
        List<LanMu> children = lanMuService.list(wrapper);
        if (!children.isEmpty()) {
            return Result.error("请先删除子栏目");
        }

        lanMuService.removeById(id);
        return Result.success("删除成功");
    }
}
