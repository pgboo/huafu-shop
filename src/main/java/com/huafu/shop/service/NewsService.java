package com.huafu.shop.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.huafu.shop.entity.News;

public interface NewsService extends IService<News> {
    IPage<News> pageActive(IPage<News> page);
    News getDetailById(Long id);
}
