package com.huafu.shop.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.huafu.shop.entity.Address;
import com.huafu.shop.mapper.AddressMapper;
import com.huafu.shop.service.AddressService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AddressServiceImpl extends ServiceImpl<AddressMapper, Address> implements AddressService {

    @Override
    public List<Address> listByUserId(Long userId) {
        LambdaQueryWrapper<Address> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Address::getUserId, userId);
        wrapper.orderByDesc(Address::getIsDefault);
        wrapper.orderByDesc(Address::getCreateTime);
        return list(wrapper);
    }

    @Override
    public void setDefault(Long userId, Long addressId) {
        // 先取消所有默认
        LambdaQueryWrapper<Address> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Address::getUserId, userId);
        wrapper.eq(Address::getIsDefault, 1);
        List<Address> addresses = list(wrapper);
        for (Address addr : addresses) {
            addr.setIsDefault(0);
            updateById(addr);
        }
        // 设置新的默认
        Address address = getById(addressId);
        if (address != null) {
            address.setIsDefault(1);
            updateById(address);
        }
    }
}
