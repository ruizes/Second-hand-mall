package com.xianyu.controller;

import com.xianyu.common.Result;
import com.xianyu.entity.LanMu;
import com.xianyu.service.LanMuService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/lanmu")
public class LanMuController {

    @Autowired
    private LanMuService lanMuService;

    @GetMapping("/list")
    public Result<List<LanMu>> list() {
        List<LanMu> lanMus = lanMuService.list();
        return Result.success(lanMus);
    }

    @GetMapping("/parent")
    public Result<List<LanMu>> getParentLanMu() {
        List<LanMu> lanMus = lanMuService.getParentLanMu();
        return Result.success(lanMus);
    }

    @GetMapping("/children/{parentId}")
    public Result<List<LanMu>> getChildrenByParentId(@PathVariable Integer parentId) {
        List<LanMu> lanMus = lanMuService.getChildrenByParentId(parentId);
        return Result.success(lanMus);
    }

    @GetMapping("/tree")
    public Result<List<LanMu>> getLanMuTree() {
        List<LanMu> lanMus = lanMuService.getLanMuTree();
        return Result.success(lanMus);
    }

    @GetMapping("/detail/{id}")
    public Result<LanMu> detail(@PathVariable Integer id) {
        LanMu lanMu = lanMuService.getById(id);
        if (lanMu == null) {
            return Result.error("栏目不存在");
        }
        return Result.success(lanMu);
    }
}
