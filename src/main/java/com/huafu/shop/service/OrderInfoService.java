package com.huafu.shop.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.huafu.shop.entity.OrderInfo;

import java.util.List;

public interface OrderInfoService extends IService<OrderInfo> {
    OrderInfo createOrder(Long userId, Long addressId, List<Long> productIds, List<Integer> quantities, String remark);
    IPage<OrderInfo> pageQuery(IPage<OrderInfo> page, Long userId, Integer status);
    IPage<OrderInfo> pageQueryAdmin(IPage<OrderInfo> page, String orderNo, Integer status);
    OrderInfo getDetailById(Long id);
    OrderInfo getDetailByOrderNo(String orderNo);
    void payOrder(Long id);
    void shipOrder(Long id);
    void receiveOrder(Long id);
    void cancelOrder(Long id);
    void refundOrder(Long id);
}
