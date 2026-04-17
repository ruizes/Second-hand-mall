package com.xianyu.controller;

import com.xianyu.common.Result;
import com.xianyu.context.UserContext;
import com.xianyu.entity.Message;
import com.xianyu.service.MessageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/message")
public class MessageController {

    @Autowired
    private MessageService messageService;

    @GetMapping("/commodity/{commodityId}")
    public Result<List<Message>> getByCommodityId(@PathVariable Integer commodityId) {
        List<Message> messages = messageService.getByCommodityId(commodityId);
        return Result.success(messages);
    }

    @PostMapping("/add")
    public Result<Message> add(@RequestBody Message message) {
        Integer userId = UserContext.getUserId();
        if (userId == null) {
            return Result.error(401, "未登录");
        }

        message.setUserId(userId);
        message.setDate(new Date());
        messageService.save(message);
        return Result.success("留言成功", message);
    }

    @DeleteMapping("/delete/{id}")
    public Result<String> delete(@PathVariable Integer id) {
        Integer userId = UserContext.getUserId();
        if (userId == null) {
            return Result.error(401, "未登录");
        }

        Message message = messageService.getById(id);
        if (message == null) {
            return Result.error("留言不存在");
        }

        if (!message.getUserId().equals(userId) && !UserContext.getIsAdmin()) {
            return Result.error("无权删除此留言");
        }

        messageService.removeById(id);
        return Result.success("删除成功");
    }
}
