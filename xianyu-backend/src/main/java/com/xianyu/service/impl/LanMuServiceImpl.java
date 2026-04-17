package com.xianyu.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xianyu.entity.LanMu;
import com.xianyu.mapper.LanMuMapper;
import com.xianyu.service.LanMuService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class LanMuServiceImpl extends ServiceImpl<LanMuMapper, LanMu> implements LanMuService {

    @Override
    public List<LanMu> getParentLanMu() {
        LambdaQueryWrapper<LanMu> wrapper = new LambdaQueryWrapper<>();
        wrapper.isNull(LanMu::getLanMuId)
                .orderByDesc(LanMu::getDate);
        return this.list(wrapper);
    }

    @Override
    public List<LanMu> getChildrenByParentId(Integer parentId) {
        LambdaQueryWrapper<LanMu> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(LanMu::getLanMuId, parentId)
                .orderByDesc(LanMu::getDate);
        return this.list(wrapper);
    }

    @Override
    public List<LanMu> getLanMuTree() {
        List<LanMu> allLanMu = this.list();
        Map<Integer, List<LanMu>> childrenMap = allLanMu.stream()
                .filter(lm -> lm.getLanMuId() != null)
                .collect(Collectors.groupingBy(LanMu::getLanMuId));
        
        return allLanMu.stream()
                .filter(lm -> lm.getLanMuId() == null)
                .collect(Collectors.toList());
    }
}
