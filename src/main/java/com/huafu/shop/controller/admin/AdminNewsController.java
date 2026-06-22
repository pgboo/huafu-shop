package com.huafu.shop.controller.admin;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.huafu.shop.common.Result;
import com.huafu.shop.entity.News;
import com.huafu.shop.service.NewsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/news")
public class AdminNewsController {

    @Autowired
    private NewsService newsService;

    @GetMapping("/page")
    public Result<?> page(@RequestParam(defaultValue = "1") Integer current,
                          @RequestParam(defaultValue = "10") Integer size,
                          @RequestParam(required = false) String title) {
        LambdaQueryWrapper<News> wrapper = new LambdaQueryWrapper<>();
        if (title != null && !title.isEmpty()) {
            wrapper.like(News::getTitle, title);
        }
        wrapper.orderByDesc(News::getCreateTime);
        IPage<News> page = newsService.page(new Page<>(current, size), wrapper);
        return Result.success(page);
    }

    @GetMapping("/{id}")
    public Result<?> detail(@PathVariable Long id) {
        return Result.success(newsService.getById(id));
    }

    @PostMapping("/add")
    public Result<?> add(@RequestBody News news) {
        news.setStatus(1);
        news.setViewCount(0);
        newsService.save(news);
        return Result.success("添加成功");
    }

    @PutMapping("/update")
    public Result<?> update(@RequestBody News news) {
        newsService.updateById(news);
        return Result.success("修改成功");
    }

    @DeleteMapping("/delete/{id}")
    public Result<?> delete(@PathVariable Long id) {
        newsService.removeById(id);
        return Result.success("删除成功");
    }
}
