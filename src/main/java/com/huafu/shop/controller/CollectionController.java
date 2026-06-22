package com.huafu.shop.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.huafu.shop.common.Result;
import com.huafu.shop.entity.UserCollection;
import com.huafu.shop.service.CollectionService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user/collection")
public class CollectionController {

    @Autowired
    private CollectionService collectionService;

    @GetMapping("/page")
    public Result<?> page(@RequestParam(defaultValue = "1") Integer current,
                          @RequestParam(defaultValue = "10") Integer size,
                          HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("userId");
        IPage<UserCollection> page = collectionService.pageByUserId(new Page<>(current, size), userId);
        return Result.success(page);
    }

    @GetMapping("/check/{productId}")
    public Result<?> check(@PathVariable Long productId, HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("userId");
        return Result.success(collectionService.isCollected(userId, productId));
    }

    @PostMapping("/toggle/{productId}")
    public Result<?> toggle(@PathVariable Long productId, HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("userId");
        collectionService.toggleCollection(userId, productId);
        return Result.success("操作成功");
    }
}
