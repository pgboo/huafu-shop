package com.huafu.shop.controller.admin;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.huafu.shop.common.Result;
import com.huafu.shop.entity.Comment;
import com.huafu.shop.service.CommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/comment")
public class AdminCommentController {

    @Autowired
    private CommentService commentService;

    @GetMapping("/page")
    public Result<?> page(@RequestParam(defaultValue = "1") Integer current,
                          @RequestParam(defaultValue = "10") Integer size,
                          @RequestParam(required = false) Long productId,
                          @RequestParam(required = false) Integer status) {
        IPage<Comment> page = commentService.pageQueryAdmin(new Page<>(current, size), productId, status);
        return Result.success(page);
    }

    @GetMapping("/{id}")
    public Result<?> detail(@PathVariable Long id) {
        return Result.success(commentService.getById(id));
    }

    @PutMapping("/audit/{id}")
    public Result<?> audit(@PathVariable Long id, @RequestParam Integer status) {
        Comment comment = commentService.getById(id);
        if (comment == null) throw new RuntimeException("评价不存在");
        comment.setStatus(status);
        commentService.updateById(comment);
        return Result.success("审核成功");
    }

    @PutMapping("/reply/{id}")
    public Result<?> reply(@PathVariable Long id, @RequestBody java.util.Map<String, String> params) {
        Comment comment = commentService.getById(id);
        if (comment == null) throw new RuntimeException("评价不存在");
        comment.setReply(params.get("reply"));
        commentService.updateById(comment);
        return Result.success("回复成功");
    }

    @DeleteMapping("/delete/{id}")
    public Result<?> delete(@PathVariable Long id) {
        commentService.removeById(id);
        return Result.success("删除成功");
    }
}
