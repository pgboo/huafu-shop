package com.huafu.shop.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.huafu.shop.common.Result;
import com.huafu.shop.entity.Comment;
import com.huafu.shop.service.CommentService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/user/comment")
public class CommentController {

    @Autowired
    private CommentService commentService;

    @GetMapping("/product/{productId}")
    public Result<?> listByProduct(@PathVariable Long productId,
                                   @RequestParam(defaultValue = "1") Integer current,
                                   @RequestParam(defaultValue = "10") Integer size) {
        IPage<Comment> page = commentService.pageByProductId(new Page<>(current, size), productId);
        return Result.success(page);
    }

    @PostMapping("/add")
    public Result<?> add(@RequestBody Map<String, Object> params, HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("userId");
        Long productId = Long.valueOf(params.get("productId").toString());
        Long orderId = params.get("orderId") != null ? Long.valueOf(params.get("orderId").toString()) : null;
        String content = (String) params.get("content");
        Integer rating = params.get("rating") != null ? (Integer) params.get("rating") : 5;
        commentService.addComment(userId, productId, orderId, content, rating);
        return Result.success("评价成功");
    }
}
