package com.huafu.shop.controller.admin;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.huafu.shop.common.Result;
import com.huafu.shop.entity.CustomerService;
import com.huafu.shop.service.CustomerServiceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin/service")
public class AdminCustomerServiceController {

    @Autowired
    private CustomerServiceService customerServiceService;

    @GetMapping("/users")
    public Result<?> users(@RequestParam(defaultValue = "1") Integer current,
                           @RequestParam(defaultValue = "10") Integer size) {
        IPage<CustomerService> page = customerServiceService.pageUsers(new Page<>(current, size));
        return Result.success(page);
    }

    @GetMapping("/list/{userId}")
    public Result<?> listByUser(@PathVariable Long userId) {
        List<CustomerService> list = customerServiceService.listByUserId(userId);
        return Result.success(list);
    }

    @PostMapping("/reply")
    public Result<?> reply(@RequestBody Map<String, Object> params) {
        Long userId = Long.valueOf(params.get("userId").toString());
        String content = (String) params.get("content");
        customerServiceService.sendFromAdmin(userId, content);
        return Result.success("回复成功");
    }
}
