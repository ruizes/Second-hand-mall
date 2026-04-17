package com.xianyu.controller.admin;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.xianyu.common.Result;
import com.xianyu.common.ResultPage;
import com.xianyu.context.UserContext;
import com.xianyu.entity.User;
import com.xianyu.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Date;

@RestController
@RequestMapping("/admin/user")
public class AdminUserController {

    @Autowired
    private UserService userService;

    private boolean isAdmin() {
        return UserContext.getIsAdmin() != null && UserContext.getIsAdmin();
    }

    @GetMapping("/list")
    public Result<ResultPage<User>> list(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) String username) {
        if (!isAdmin()) {
            return Result.error(403, "无权限");
        }

        Page<User> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        if (username != null && !username.isEmpty()) {
            wrapper.like(User::getUsername, username);
        }
        wrapper.orderByDesc(User::getCreateTime);

        IPage<User> resultPage = userService.page(page, wrapper);
        ResultPage<User> result = new ResultPage<>(
                resultPage.getRecords(),
                resultPage.getTotal(),
                resultPage.getSize(),
                resultPage.getCurrent(),
                resultPage.getPages()
        );
        return Result.success(result);
    }

    @GetMapping("/detail/{id}")
    public Result<User> detail(@PathVariable Integer id) {
        if (!isAdmin()) {
            return Result.error(403, "无权限");
        }

        User user = userService.getById(id);
        if (user == null) {
            return Result.error("用户不存在");
        }
        user.setPassword(null);
        return Result.success(user);
    }

    @PostMapping("/add")
    public Result<User> add(@RequestBody User user) {
        if (!isAdmin()) {
            return Result.error(403, "无权限");
        }

        User existUser = userService.getByUsername(user.getUsername());
        if (existUser != null) {
            return Result.error("用户名已存在");
        }

        user.setCreateTime(new Date());
        if (user.getAdmin() == null) {
            user.setAdmin(false);
        }
        userService.save(user);
        user.setPassword(null);
        return Result.success("添加成功", user);
    }

    @PutMapping("/update/{id}")
    public Result<User> update(@PathVariable Integer id, @RequestBody User user) {
        if (!isAdmin()) {
            return Result.error(403, "无权限");
        }

        User existUser = userService.getById(id);
        if (existUser == null) {
            return Result.error("用户不存在");
        }

        user.setId(id);
        if (user.getPassword() == null || user.getPassword().isEmpty()) {
            user.setPassword(existUser.getPassword());
        }
        userService.updateById(user);

        User updatedUser = userService.getById(id);
        updatedUser.setPassword(null);
        return Result.success("更新成功", updatedUser);
    }

    @DeleteMapping("/delete/{id}")
    public Result<String> delete(@PathVariable Integer id) {
        if (!isAdmin()) {
            return Result.error(403, "无权限");
        }

        if (id.equals(UserContext.getUserId())) {
            return Result.error("不能删除自己");
        }

        userService.removeById(id);
        return Result.success("删除成功");
    }
}
