package com.huafu.shop.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.huafu.shop.entity.Product;

public interface ProductService extends IService<Product> {
    IPage<Product> pageQuery(IPage<Product> page, String name, Long categoryId, Integer status);
    Product getDetailById(Long id);
}
