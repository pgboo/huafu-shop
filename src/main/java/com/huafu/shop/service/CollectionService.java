package com.huafu.shop.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.huafu.shop.entity.UserCollection;

public interface CollectionService extends IService<UserCollection> {
    IPage<UserCollection> pageByUserId(IPage<UserCollection> page, Long userId);
    boolean isCollected(Long userId, Long productId);
    void toggleCollection(Long userId, Long productId);
}
