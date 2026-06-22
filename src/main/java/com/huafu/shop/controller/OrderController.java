package com.huafu.shop.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.huafu.shop.common.Result;
import com.huafu.shop.entity.OrderInfo;
import com.huafu.shop.service.OrderInfoService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/user/order")
public class OrderController {

    @Autowired
    private OrderInfoService orderInfoService;

    @PostMapping("/create")
    public Result<?> create(@RequestBody Map<String, Object> params, HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("userId");
        Long addressId = Long.valueOf(params.get("addressId").toString());
        @SuppressWarnings("unchecked")
        java.util.List<java.lang.Number> productIds = (java.util.List<java.lang.Number>) params.get("productIds");
        @SuppressWarnings("unchecked")
        java.util.List<java.lang.Number> quantities = (java.util.List<java.lang.Number>) params.get("quantities");
        String remark = (String) params.getOrDefault("remark", "");

        java.util.List<Long> pidList = new java.util.ArrayList<>();
        java.util.List<Integer> qtyList = new java.util.ArrayList<>();
        for (java.lang.Number n : productIds) pidList.add(n.longValue());
        for (java.lang.Number n : quantities) qtyList.add(n.intValue());

        OrderInfo order = orderInfoService.createOrder(userId, addressId, pidList, qtyList, remark);
        return Result.success(order);
    }

    @GetMapping("/list")
    public Result<?> list(@RequestParam(defaultValue = "1") Integer current,
                          @RequestParam(defaultValue = "10") Integer size,
                          @RequestParam(required = false) Integer status,
                          HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("userId");
        IPage<OrderInfo> page = orderInfoService.pageQuery(new Page<>(current, size), userId, status);
        return Result.success(page);
    }

    @GetMapping("/{id}")
    public Result<?> detail(@PathVariable Long id) {
        OrderInfo order = orderInfoService.getDetailById(id);
        return Result.success(order);
    }

    @PutMapping("/pay/{id}")
    public Result<?> pay(@PathVariable Long id) {
        orderInfoService.payOrder(id);
        return Result.success("支付成功");
    }

    @PutMapping("/cancel/{id}")
    public Result<?> cancel(@PathVariable Long id) {
        orderInfoService.cancelOrder(id);
        return Result.success("取消成功");
    }

    @PutMapping("/receive/{id}")
    public Result<?> receive(@PathVariable Long id) {
        orderInfoService.receiveOrder(id);
        return Result.success("确认收货成功");
    }
}
