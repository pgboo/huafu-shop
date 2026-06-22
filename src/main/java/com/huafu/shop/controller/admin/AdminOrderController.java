package com.huafu.shop.controller.admin;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.huafu.shop.common.Result;
import com.huafu.shop.entity.OrderInfo;
import com.huafu.shop.service.OrderInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/order")
public class AdminOrderController {

    @Autowired
    private OrderInfoService orderInfoService;

    @GetMapping("/page")
    public Result<?> page(@RequestParam(defaultValue = "1") Integer current,
                          @RequestParam(defaultValue = "10") Integer size,
                          @RequestParam(required = false) String orderNo,
                          @RequestParam(required = false) Integer status) {
        IPage<OrderInfo> page = orderInfoService.pageQueryAdmin(new Page<>(current, size), orderNo, status);
        return Result.success(page);
    }

    @GetMapping("/{id}")
    public Result<?> detail(@PathVariable Long id) {
        OrderInfo order = orderInfoService.getDetailById(id);
        return Result.success(order);
    }

    @PutMapping("/ship/{id}")
    public Result<?> ship(@PathVariable Long id) {
        orderInfoService.shipOrder(id);
        return Result.success("发货成功");
    }

    @PutMapping("/refund/{id}")
    public Result<?> refund(@PathVariable Long id) {
        orderInfoService.refundOrder(id);
        return Result.success("退款成功");
    }

    @PutMapping("/complete/{id}")
    public Result<?> complete(@PathVariable Long id) {
        orderInfoService.receiveOrder(id);
        return Result.success("已完成");
    }
}
