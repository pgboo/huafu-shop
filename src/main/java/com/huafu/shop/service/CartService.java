package com.huafu.shop.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.huafu.shop.entity.Cart;

import java.util.List;

public interface CartService extends IService<Cart> {
    List<Cart> listByUserId(Long userId);
    void addItem(Long userId, Long productId, Integer quantity);
    void updateQuantity(Long userId, Long productId, Integer quantity);
    void removeItem(Long userId, Long productId);
    void clearCart(Long userId);
}
