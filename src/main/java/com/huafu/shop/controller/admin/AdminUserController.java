package com.huafu.shop.controller.admin;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.huafu.shop.common.Result;
import com.huafu.shop.entity.SysAdmin;
import com.huafu.shop.entity.SysUser;
import com.huafu.shop.service.SysAdminService;
import com.huafu.shop.service.SysUserService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/admin")
public class AdminUserController {

    @Autowired
    private SysAdminService sysAdminService;
    @Autowired
    private SysUserService sysUserService;

    @PostMapping("/login")
    public Result<?> login(@RequestBody Map<String, String> params) {
        String username = params.get("username");
        String password = params.get("password");
        Map<String, Object> result = sysAdminService.login(username, password);
        return Result.success(result);
    }

    @GetMapping("/info")
    public Result<?> info(HttpServletRequest request) {
        Long adminId = (Long) request.getAttribute("adminId");
        SysAdmin admin = sysAdminService.getById(adminId);
        return Result.success(admin);
    }

    @PutMapping("/update")
    public Result<?> update(@RequestBody SysAdmin admin, HttpServletRequest request) {
        Long adminId = (Long) request.getAttribute("adminId");
        admin.setId(adminId);
        admin.setPassword(null);
        sysAdminService.updateById(admin);
        return Result.success("修改成功");
    }

    @PutMapping("/password")
    public Result<?> updatePassword(@RequestBody Map<String, String> params, HttpServletRequest request) {
        Long adminId = (Long) request.getAttribute("adminId");
        sysAdminService.updatePassword(adminId, params.get("oldPassword"), params.get("newPassword"));
        return Result.success("密码修改成功");
    }

    // ==================== 用户管理 ====================

    @GetMapping("/user/page")
    public Result<?> userPage(@RequestParam(defaultValue = "1") Integer current,
                              @RequestParam(defaultValue = "10") Integer size,
                              @RequestParam(required = false) String username) {
        com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper<SysUser> wrapper = new com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper<>();
        if (username != null && !username.isEmpty()) {
            wrapper.like(SysUser::getUsername, username);
        }
        wrapper.orderByDesc(SysUser::getId);
        IPage<SysUser> page = sysUserService.page(new Page<>(current, size), wrapper);
        return Result.success(page);
    }

    @GetMapping("/user/{id}")
    public Result<?> userInfo(@PathVariable Long id) {
        return Result.success(sysUserService.getById(id));
    }

    @PostMapping("/user/add")
    public Result<?> addUser(@RequestBody SysUser user) {
        sysUserService.register(user);
        return Result.success("添加成功");
    }

    @PutMapping("/user/update")
    public Result<?> updateUser(@RequestBody SysUser user) {
        if (user.getPassword() != null && !user.getPassword().isEmpty()) {
            user.setPassword(com.huafu.shop.util.MD5Util.encrypt(user.getPassword()));
        } else {
            user.setPassword(null);
        }
        sysUserService.updateById(user);
        return Result.success("修改成功");
    }

    @DeleteMapping("/user/delete/{id}")
    public Result<?> deleteUser(@PathVariable Long id) {
        sysUserService.removeById(id);
        return Result.success("删除成功");
    }

    // ==================== 管理员信息管理 ====================

    @GetMapping("/admin/page")
    public Result<?> adminPage(@RequestParam(defaultValue = "1") Integer current,
                               @RequestParam(defaultValue = "10") Integer size) {
        IPage<SysAdmin> page = sysAdminService.page(new Page<>(current, size));
        return Result.success(page);
    }

    @PostMapping("/admin/add")
    public Result<?> addAdmin(@RequestBody SysAdmin admin) {
        admin.setPassword(com.huafu.shop.util.MD5Util.encrypt(admin.getPassword()));
        admin.setStatus(1);
        sysAdminService.save(admin);
        return Result.success("添加成功");
    }

    @PutMapping("/admin/update")
    public Result<?> updateAdmin(@RequestBody SysAdmin admin) {
        if (admin.getPassword() != null && !admin.getPassword().isEmpty()) {
            admin.setPassword(com.huafu.shop.util.MD5Util.encrypt(admin.getPassword()));
        } else {
            admin.setPassword(null);
        }
        sysAdminService.updateById(admin);
        return Result.success("修改成功");
    }

    @DeleteMapping("/admin/delete/{id}")
    public Result<?> deleteAdmin(@PathVariable Long id) {
        sysAdminService.removeById(id);
        return Result.success("删除成功");
    }
}
