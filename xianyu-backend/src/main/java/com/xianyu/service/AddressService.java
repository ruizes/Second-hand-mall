package com.xianyu.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.xianyu.entity.Address;

import java.util.List;

public interface AddressService extends IService<Address> {

    List<Address> getByUserId(Integer userId);
}
