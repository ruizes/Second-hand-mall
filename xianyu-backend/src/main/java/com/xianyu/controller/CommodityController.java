package com.xianyu.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.xianyu.common.Result;
import com.xianyu.common.ResultPage;
import com.xianyu.context.UserContext;
import com.xianyu.entity.Commodity;
import com.xianyu.service.CommodityService;
import com.xianyu.util.FileUploadUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/commodity")
public class CommodityController {

    @Autowired
    private CommodityService commodityService;

    @Autowired
    private FileUploadUtil fileUploadUtil;

    @GetMapping("/list")
    public Result<ResultPage<Commodity>> list(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize) {
        IPage<Commodity> page = commodityService.getCommodityList(pageNum, pageSize);
        ResultPage<Commodity> resultPage = new ResultPage<>(
                page.getRecords(),
                page.getTotal(),
                page.getSize(),
                page.getCurrent(),
                page.getPages()
        );
        return Result.success(resultPage);
    }

    @GetMapping("/search")
    public Result<ResultPage<Commodity>> search(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam String keyword) {
        IPage<Commodity> page = commodityService.searchCommodity(pageNum, pageSize, keyword);
        ResultPage<Commodity> resultPage = new ResultPage<>(
                page.getRecords(),
                page.getTotal(),
                page.getSize(),
                page.getCurrent(),
                page.getPages()
        );
        return Result.success(resultPage);
    }

    @GetMapping("/lanmu/{lanMuId}")
    public Result<ResultPage<Commodity>> getByLanMuId(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @PathVariable Integer lanMuId) {
        IPage<Commodity> page = commodityService.getByLanMuId(pageNum, pageSize, lanMuId);
        ResultPage<Commodity> resultPage = new ResultPage<>(
                page.getRecords(),
                page.getTotal(),
                page.getSize(),
                page.getCurrent(),
                page.getPages()
        );
        return Result.success(resultPage);
    }

    @GetMapping("/detail/{id}")
    public Result<Commodity> detail(@PathVariable Integer id) {
        Commodity commodity = commodityService.getById(id);
        if (commodity == null) {
            return Result.error("商品不存在");
        }
        return Result.success(commodity);
    }

    @GetMapping("/my")
    public Result<ResultPage<Commodity>> myCommodity(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize) {
        Integer userId = UserContext.getUserId();
        if (userId == null) {
            return Result.error(401, "未登录");
        }

        IPage<Commodity> page = commodityService.getByUserId(pageNum, pageSize, userId);
        ResultPage<Commodity> resultPage = new ResultPage<>(
                page.getRecords(),
                page.getTotal(),
                page.getSize(),
                page.getCurrent(),
                page.getPages()
        );
        return Result.success(resultPage);
    }

    @PostMapping("/publish")
    public Result<Commodity> publish(@RequestBody Commodity commodity) {
        Integer userId = UserContext.getUserId();
        if (userId == null) {
            return Result.error(401, "未登录");
        }

        commodity.setUserId(userId);
        commodity.setDate(new Date());
        commodity.setState(true);
        commodityService.save(commodity);

        return Result.success("发布成功", commodity);
    }

    @PostMapping("/upload")
    public Result<String> uploadImage(@RequestParam("file") MultipartFile file) {
        try {
            String url = fileUploadUtil.uploadFile(file);
            if (url == null) {
                return Result.error("上传失败");
            }
            return Result.success("上传成功", url);
        } catch (IOException e) {
            return Result.error("上传失败：" + e.getMessage());
        }
    }

    @PostMapping("/upload/multiple")
    public Result<List<String>> uploadImages(@RequestParam("files") MultipartFile[] files) {
        try {
            List<String> urls = fileUploadUtil.uploadFiles(files);
            return Result.success("上传成功", urls);
        } catch (IOException e) {
            return Result.error("上传失败：" + e.getMessage());
        }
    }

    @PutMapping("/update/{id}")
    public Result<Commodity> update(@PathVariable Integer id, @RequestBody Commodity commodity) {
        Integer userId = UserContext.getUserId();
        if (userId == null) {
            return Result.error(401, "未登录");
        }

        Commodity existCommodity = commodityService.getById(id);
        if (existCommodity == null) {
            return Result.error("商品不存在");
        }

        if (!existCommodity.getUserId().equals(userId) && !UserContext.getIsAdmin()) {
            return Result.error("无权修改此商品");
        }

        commodity.setId(id);
        commodityService.updateById(commodity);
        return Result.success("更新成功", commodityService.getById(id));
    }

    @DeleteMapping("/delete/{id}")
    public Result<String> delete(@PathVariable Integer id) {
        Integer userId = UserContext.getUserId();
        if (userId == null) {
            return Result.error(401, "未登录");
        }

        Commodity existCommodity = commodityService.getById(id);
        if (existCommodity == null) {
            return Result.error("商品不存在");
        }

        if (!existCommodity.getUserId().equals(userId) && !UserContext.getIsAdmin()) {
            return Result.error("无权删除此商品");
        }

        commodityService.removeById(id);
        return Result.success("删除成功");
    }

    @GetMapping("/recent")
    public Result<List<Commodity>> getRecentCommodity(
            @RequestParam(defaultValue = "6") Integer limit) {
        List<Commodity> commodities = commodityService.getRecentCommodity(limit);
        return Result.success(commodities);
    }
}
