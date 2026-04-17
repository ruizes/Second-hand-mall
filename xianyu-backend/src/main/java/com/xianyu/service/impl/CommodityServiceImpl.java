package com.xianyu.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xianyu.entity.Commodity;
import com.xianyu.entity.LanMu;
import com.xianyu.mapper.CommodityMapper;
import com.xianyu.mapper.LanMuMapper;
import com.xianyu.service.CommodityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CommodityServiceImpl extends ServiceImpl<CommodityMapper, Commodity> implements CommodityService {

    @Autowired
    private LanMuMapper lanMuMapper;

    @Override
    public IPage<Commodity> getCommodityList(Integer pageNum, Integer pageSize) {
        Page<Commodity> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<Commodity> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Commodity::getState, true)
                .orderByDesc(Commodity::getDate);
        return this.page(page, wrapper);
    }

    @Override
    public IPage<Commodity> searchCommodity(Integer pageNum, Integer pageSize, String keyword) {
        Page<Commodity> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<Commodity> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Commodity::getState, true)
                .like(Commodity::getName, keyword)
                .orderByDesc(Commodity::getDate);
        return this.page(page, wrapper);
    }

    @Override
    public IPage<Commodity> getByLanMuId(Integer pageNum, Integer pageSize, Integer lanMuId) {
        Page<Commodity> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<Commodity> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Commodity::getState, true)
                .and(w -> w.eq(Commodity::getLanMuId, lanMuId)
                        .or()
                        .inSql(Commodity::getLanMuId, 
                                "SELECT id FROM lanmu WHERE lanMuId = " + lanMuId))
                .orderByDesc(Commodity::getDate);
        return this.page(page, wrapper);
    }

    @Override
    public IPage<Commodity> getByUserId(Integer pageNum, Integer pageSize, Integer userId) {
        Page<Commodity> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<Commodity> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Commodity::getUserId, userId)
                .orderByDesc(Commodity::getDate);
        return this.page(page, wrapper);
    }

    @Override
    public List<Commodity> getRecentCommodity(Integer limit) {
        LambdaQueryWrapper<Commodity> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Commodity::getState, true)
                .orderByDesc(Commodity::getDate)
                .last("LIMIT " + limit);
        return this.list(wrapper);
    }
}
