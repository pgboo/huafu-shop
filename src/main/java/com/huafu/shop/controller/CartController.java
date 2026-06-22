package com.huafu.shop.controller;

import com.huafu.shop.common.Result;
import com.huafu.shop.entity.Cart;
import com.huafu.shop.service.CartService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/user/cart")
public class CartController {

    @Autowired
    private CartService cartService;

    @GetMapping("/list")
    public Result<?> list(HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("userId");
        List<Cart> list = cartService.listByUserId(userId);
        return Result.success(list);
    }

    @PostMapping("/add")
    public Result<?> add(@RequestBody Cart cart, HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("userId");
        cartService.addItem(userId, cart.getProductId(), cart.getQuantity());
        return Result.success("添加成功");
    }

    @PutMapping("/update")
    public Result<?> update(@RequestBody Cart cart, HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("userId");
        cartService.updateQuantity(userId, cart.getProductId(), cart.getQuantity());
        return Result.success("更新成功");
    }

    @DeleteMapping("/remove/{productId}")
    public Result<?> remove(@PathVariable Long productId, HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("userId");
        cartService.removeItem(userId, productId);
        return Result.success("删除成功");
    }

    @DeleteMapping("/clear")
    public Result<?> clear(HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("userId");
        cartService.clearCart(userId);
        return Result.success("清空成功");
    }
}
