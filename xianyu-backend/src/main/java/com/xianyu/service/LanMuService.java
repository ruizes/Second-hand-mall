package com.xianyu.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.xianyu.entity.LanMu;

import java.util.List;

public interface LanMuService extends IService<LanMu> {

    List<LanMu> getParentLanMu();

    List<LanMu> getChildrenByParentId(Integer parentId);

    List<LanMu> getLanMuTree();
}
