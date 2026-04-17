package com.xianyu.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.xianyu.entity.Commodity;

import java.util.List;

public interface CommodityService extends IService<Commodity> {

    IPage<Commodity> getCommodityList(Integer pageNum, Integer pageSize);

    IPage<Commodity> searchCommodity(Integer pageNum, Integer pageSize, String keyword);

    IPage<Commodity> getByLanMuId(Integer pageNum, Integer pageSize, Integer lanMuId);

    IPage<Commodity> getByUserId(Integer pageNum, Integer pageSize, Integer userId);

    List<Commodity> getRecentCommodity(Integer limit);
}
