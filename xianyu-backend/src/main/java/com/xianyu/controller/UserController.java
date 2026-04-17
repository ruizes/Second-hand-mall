package com.xianyu.controller;

import com.xianyu.common.Result;
import com.xianyu.context.UserContext;
import com.xianyu.entity.User;
import com.xianyu.service.UserService;
import com.xianyu.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/login")
    public Result<Map<String, Object>> login(@RequestBody User user) {
        User loginUser = userService.login(user.getUsername(), user.getPassword());
        if (loginUser == null) {
            return Result.error("用户名或密码错误");
        }

        String token = jwtUtil.generateToken(
                loginUser.getId(),
                loginUser.getUsername(),
                loginUser.getAdmin()
        );

        Map<String, Object> result = new HashMap<>();
        result.put("token", token);
        result.put("user", loginUser);

        return Result.success("登录成功", result);
    }

    @PostMapping("/register")
    public Result<User> register(@RequestBody User user) {
        User existUser = userService.getByUsername(user.getUsername());
        if (existUser != null) {
            return Result.error("用户名已存在");
        }

        User savedUser = userService.register(user);
        return Result.success("注册成功", savedUser);
    }

    @GetMapping("/info")
    public Result<User> getUserInfo() {
        Integer userId = UserContext.getUserId();
        if (userId == null) {
            return Result.error(401, "未登录");
        }

        User user = userService.getById(userId);
        if (user == null) {
            return Result.error("用户不存在");
        }

        user.setPassword(null);
        return Result.success(user);
    }

    @PostMapping("/logout")
    public Result<String> logout() {
        return Result.success("退出登录成功");
    }

    @PutMapping("/update")
    public Result<User> update(@RequestBody User user) {
        Integer userId = UserContext.getUserId();
        if (userId == null) {
            return Result.error(401, "未登录");
        }

        user.setId(userId);
        user.setPassword(null);
        user.setUsername(null);
        user.setAdmin(null);

        userService.updateById(user);
        User updatedUser = userService.getById(userId);
        updatedUser.setPassword(null);
        return Result.success("更新成功", updatedUser);
    }
}
