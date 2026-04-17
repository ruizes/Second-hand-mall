package com.xianyu.controller;

import com.xianyu.common.Result;
import com.xianyu.context.UserContext;
import com.xianyu.entity.Address;
import com.xianyu.service.AddressService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/address")
public class AddressController {

    @Autowired
    private AddressService addressService;

    @GetMapping("/list")
    public Result<List<Address>> list() {
        Integer userId = UserContext.getUserId();
        if (userId == null) {
            return Result.error(401, "未登录");
        }

        List<Address> addresses = addressService.getByUserId(userId);
        return Result.success(addresses);
    }

    @GetMapping("/detail/{id}")
    public Result<Address> detail(@PathVariable Integer id) {
        Integer userId = UserContext.getUserId();
        if (userId == null) {
            return Result.error(401, "未登录");
        }

        Address address = addressService.getById(id);
        if (address == null) {
            return Result.error("地址不存在");
        }

        if (!address.getUserId().equals(userId)) {
            return Result.error("无权查看此地址");
        }

        return Result.success(address);
    }

    @PostMapping("/add")
    public Result<Address> add(@RequestBody Address address) {
        Integer userId = UserContext.getUserId();
        if (userId == null) {
            return Result.error(401, "未登录");
        }

        address.setUserId(userId);
        addressService.save(address);
        return Result.success("添加成功", address);
    }

    @PutMapping("/update/{id}")
    public Result<Address> update(@PathVariable Integer id, @RequestBody Address address) {
        Integer userId = UserContext.getUserId();
        if (userId == null) {
            return Result.error(401, "未登录");
        }

        Address existAddress = addressService.getById(id);
        if (existAddress == null) {
            return Result.error("地址不存在");
        }

        if (!existAddress.getUserId().equals(userId)) {
            return Result.error("无权修改此地址");
        }

        address.setId(id);
        address.setUserId(userId);
        addressService.updateById(address);
        return Result.success("更新成功", addressService.getById(id));
    }

    @DeleteMapping("/delete/{id}")
    public Result<String> delete(@PathVariable Integer id) {
        Integer userId = UserContext.getUserId();
        if (userId == null) {
            return Result.error(401, "未登录");
        }

        Address existAddress = addressService.getById(id);
        if (existAddress == null) {
            return Result.error("地址不存在");
        }

        if (!existAddress.getUserId().equals(userId)) {
            return Result.error("无权删除此地址");
        }

        addressService.removeById(id);
        return Result.success("删除成功");
    }
}
