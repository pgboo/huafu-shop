package com.huafu.shop.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.huafu.shop.entity.Category;

import java.util.List;

public interface CategoryService extends IService<Category> {
    List<Category> listAll();
}
