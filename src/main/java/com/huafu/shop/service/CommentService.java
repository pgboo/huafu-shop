package com.huafu.shop.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.huafu.shop.entity.Comment;

public interface CommentService extends IService<Comment> {
    IPage<Comment> pageByProductId(IPage<Comment> page, Long productId);
    IPage<Comment> pageQueryAdmin(IPage<Comment> page, Long productId, Integer status);
    void addComment(Long userId, Long productId, Long orderId, String content, Integer rating);
}
