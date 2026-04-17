package com.xianyu.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xianyu.entity.TuiJian;
import com.xianyu.mapper.TuiJianMapper;
import com.xianyu.service.TuiJianService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TuiJianServiceImpl extends ServiceImpl<TuiJianMapper, TuiJian> implements TuiJianService {

    @Override
    public List<TuiJian> getRecentTuiJian(Integer limit) {
        LambdaQueryWrapper<TuiJian> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByDesc(TuiJian::getDate)
                .last("LIMIT " + limit);
        return this.list(wrapper);
    }
}
