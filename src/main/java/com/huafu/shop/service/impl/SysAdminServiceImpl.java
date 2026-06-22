package com.huafu.shop.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.huafu.shop.entity.SysAdmin;
import com.huafu.shop.mapper.SysAdminMapper;
import com.huafu.shop.service.SysAdminService;
import com.huafu.shop.util.JwtUtil;
import com.huafu.shop.util.MD5Util;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class SysAdminServiceImpl extends ServiceImpl<SysAdminMapper, SysAdmin> implements SysAdminService {

    @Autowired
    private JwtUtil jwtUtil;

    @Override
    public Map<String, Object> login(String username, String password) {
        LambdaQueryWrapper<SysAdmin> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(SysAdmin::getUsername, username);
        SysAdmin admin = getOne(wrapper);
        if (admin == null) {
            throw new RuntimeException("用户名不存在");
        }
        if (admin.getStatus() == 0) {
            throw new RuntimeException("账号已被禁用");
        }
        if (!admin.getPassword().equals(MD5Util.encrypt(password))) {
            throw new RuntimeException("密码错误");
        }
        String token = jwtUtil.generateToken(admin.getId(), admin.getUsername(), "admin");
        Map<String, Object> result = new HashMap<>();
        result.put("token", token);
        result.put("admin", admin);
        return result;
    }

    @Override
    public void updatePassword(Long adminId, String oldPassword, String newPassword) {
        SysAdmin admin = getById(adminId);
        if (admin == null) {
            throw new RuntimeException("管理员不存在");
        }
        if (!admin.getPassword().equals(MD5Util.encrypt(oldPassword))) {
            throw new RuntimeException("原密码错误");
        }
        admin.setPassword(MD5Util.encrypt(newPassword));
        updateById(admin);
    }
}
