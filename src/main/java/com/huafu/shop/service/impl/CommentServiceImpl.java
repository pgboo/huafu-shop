package com.huafu.shop.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.huafu.shop.entity.Comment;
import com.huafu.shop.entity.SysUser;
import com.huafu.shop.mapper.CommentMapper;
import com.huafu.shop.mapper.SysUserMapper;
import com.huafu.shop.service.CommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class CommentServiceImpl extends ServiceImpl<CommentMapper, Comment> implements CommentService {

    @Autowired
    private SysUserMapper sysUserMapper;

    @Override
    public IPage<Comment> pageByProductId(IPage<Comment> page, Long productId) {
        LambdaQueryWrapper<Comment> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Comment::getProductId, productId);
        wrapper.eq(Comment::getStatus, 1);
        wrapper.orderByDesc(Comment::getCreateTime);
        IPage<Comment> result = page(page, wrapper);
        fillUsernames(result.getRecords());
        return result;
    }

    @Override
    public IPage<Comment> pageQueryAdmin(IPage<Comment> page, Long productId, Integer status) {
        LambdaQueryWrapper<Comment> wrapper = new LambdaQueryWrapper<>();
        if (productId != null) {
            wrapper.eq(Comment::getProductId, productId);
        }
        if (status != null) {
            wrapper.eq(Comment::getStatus, status);
        }
        wrapper.orderByDesc(Comment::getCreateTime);
        IPage<Comment> result = page(page, wrapper);
        fillUsernames(result.getRecords());
        return result;
    }

    @Override
    public void addComment(Long userId, Long productId, Long orderId, String content, Integer rating) {
        Comment comment = new Comment();
        comment.setUserId(userId);
        comment.setProductId(productId);
        comment.setOrderId(orderId);
        comment.setContent(content);
        comment.setRating(rating);
        comment.setStatus(1);
        save(comment);
    }

    private void fillUsernames(List<Comment> records) {
        List<Long> userIds = records.stream().map(Comment::getUserId).distinct().collect(Collectors.toList());
        if (!userIds.isEmpty()) {
            Map<Long, String> userMap = sysUserMapper.selectBatchIds(userIds).stream()
                    .collect(Collectors.toMap(SysUser::getId, SysUser::getUsername));
            records.forEach(c -> c.setUsername(userMap.get(c.getUserId())));
        }
    }
}
