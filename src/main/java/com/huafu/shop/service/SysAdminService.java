package com.huafu.shop.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.huafu.shop.entity.SysAdmin;

import java.util.Map;

public interface SysAdminService extends IService<SysAdmin> {
    Map<String, Object> login(String username, String password);
    void updatePassword(Long adminId, String oldPassword, String newPassword);
}
