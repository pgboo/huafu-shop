package com.huafu.shop.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.huafu.shop.entity.UserCollection;
import com.huafu.shop.entity.Product;
import com.huafu.shop.mapper.CollectionMapper;
import com.huafu.shop.mapper.ProductMapper;
import com.huafu.shop.service.CollectionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CollectionServiceImpl extends ServiceImpl<CollectionMapper, UserCollection> implements CollectionService {

    @Autowired
    private ProductMapper productMapper;

    @Override
    public IPage<UserCollection> pageByUserId(IPage<UserCollection> page, Long userId) {
        LambdaQueryWrapper<UserCollection> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(UserCollection::getUserId, userId);
        wrapper.orderByDesc(UserCollection::getCreateTime);
        IPage<UserCollection> result = page(page, wrapper);
        for (UserCollection c : result.getRecords()) {
            Product product = productMapper.selectById(c.getProductId());
            if (product != null) {
                c.setProductName(product.getName());
                c.setProductImage(product.getImage());
                c.setProductPrice(product.getPrice());
            }
        }
        return result;
    }

    @Override
    public boolean isCollected(Long userId, Long productId) {
        LambdaQueryWrapper<UserCollection> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(UserCollection::getUserId, userId);
        wrapper.eq(UserCollection::getProductId, productId);
        return count(wrapper) > 0;
    }

    @Override
    public void toggleCollection(Long userId, Long productId) {
        LambdaQueryWrapper<UserCollection> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(UserCollection::getUserId, userId);
        wrapper.eq(UserCollection::getProductId, productId);
        UserCollection existing = getOne(wrapper);
        if (existing != null) {
            removeById(existing.getId());
        } else {
            UserCollection collection = new UserCollection();
            collection.setUserId(userId);
            collection.setProductId(productId);
            save(collection);
        }
    }
}
