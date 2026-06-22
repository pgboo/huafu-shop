package com.huafu.shop.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.huafu.shop.entity.CustomerService;
import com.huafu.shop.entity.SysUser;
import com.huafu.shop.mapper.CustomerServiceMapper;
import com.huafu.shop.mapper.SysUserMapper;
import com.huafu.shop.service.CustomerServiceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class CustomerServiceImpl extends ServiceImpl<CustomerServiceMapper, CustomerService> implements CustomerServiceService {

    @Autowired
    private SysUserMapper sysUserMapper;

    @Override
    public List<CustomerService> listByUserId(Long userId) {
        LambdaQueryWrapper<CustomerService> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(CustomerService::getUserId, userId);
        wrapper.orderByAsc(CustomerService::getCreateTime);
        return list(wrapper);
    }

    @Override
    public IPage<CustomerService> pageUsers(IPage<CustomerService> page) {
        // 获取每个用户最新的一条消息来展示用户列表
        LambdaQueryWrapper<CustomerService> wrapper = new LambdaQueryWrapper<>();
        wrapper.groupBy(CustomerService::getUserId);
        wrapper.orderByDesc(CustomerService::getCreateTime);
        return page(page, wrapper);
    }

    @Override
    public void sendFromUser(Long userId, String content) {
        CustomerService msg = new CustomerService();
        msg.setUserId(userId);
        msg.setSenderType(0);
        msg.setContent(content);
        msg.setIsRead(0);
        save(msg);
    }

    @Override
    public void sendFromAdmin(Long userId, String content) {
        CustomerService msg = new CustomerService();
        msg.setUserId(userId);
        msg.setSenderType(1);
        msg.setContent(content);
        msg.setIsRead(0);
        save(msg);
        // 标记用户发的消息为已读
        markRead(userId, 0);
    }

    @Override
    public void markRead(Long userId, Integer senderType) {
        LambdaQueryWrapper<CustomerService> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(CustomerService::getUserId, userId);
        wrapper.eq(CustomerService::getSenderType, senderType);
        wrapper.eq(CustomerService::getIsRead, 0);
        List<CustomerService> list = list(wrapper);
        for (CustomerService msg : list) {
            msg.setIsRead(1);
            updateById(msg);
        }
    }
}
