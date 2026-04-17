package com.xianyu.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.xianyu.entity.TuiJian;

import java.util.List;

public interface TuiJianService extends IService<TuiJian> {

    List<TuiJian> getRecentTuiJian(Integer limit);
}
