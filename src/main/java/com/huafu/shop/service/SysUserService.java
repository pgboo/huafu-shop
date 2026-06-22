package com.huafu.shop.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.huafu.shop.entity.SysUser;

import java.util.Map;

public interface SysUserService extends IService<SysUser> {
    Map<String, Object> login(String username, String password);
    void register(SysUser user);
    void updatePassword(Long userId, String oldPassword, String newPassword);
}
