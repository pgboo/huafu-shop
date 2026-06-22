package com.huafu.shop.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.huafu.shop.entity.Address;

import java.util.List;

public interface AddressService extends IService<Address> {
    List<Address> listByUserId(Long userId);
    void setDefault(Long userId, Long addressId);
}
