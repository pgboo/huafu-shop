package com.huafu.shop.controller;

import com.huafu.shop.common.Result;
import com.huafu.shop.service.CustomerServiceService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/user/service")
public class CustomerController {

    @Autowired
    private CustomerServiceService customerServiceService;

    @GetMapping("/list")
    public Result<?> list(HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("userId");
        return Result.success(customerServiceService.listByUserId(userId));
    }

    @PostMapping("/send")
    public Result<?> send(@RequestBody Map<String, String> params, HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("userId");
        customerServiceService.sendFromUser(userId, params.get("content"));
        return Result.success("发送成功");
    }

    @GetMapping("/unread")
    public Result<?> unread(HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("userId");
        customerServiceService.markRead(userId, 1);
        return Result.success("已读");
    }
}
