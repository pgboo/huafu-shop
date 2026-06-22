package com.huafu.shop.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.huafu.shop.entity.CustomerService;

import java.util.List;

public interface CustomerServiceService extends IService<CustomerService> {
    List<CustomerService> listByUserId(Long userId);
    IPage<CustomerService> pageUsers(IPage<CustomerService> page);
    void sendFromUser(Long userId, String content);
    void sendFromAdmin(Long userId, String content);
    void markRead(Long userId, Integer senderType);
}
