package com.huafu.shop.controller;

import com.huafu.shop.common.Result;
import com.huafu.shop.entity.Address;
import com.huafu.shop.service.AddressService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/user/address")
public class AddressController {

    @Autowired
    private AddressService addressService;

    @GetMapping("/list")
    public Result<?> list(HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("userId");
        List<Address> list = addressService.listByUserId(userId);
        return Result.success(list);
    }

    @PostMapping("/add")
    public Result<?> add(@RequestBody Address address, HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("userId");
        address.setUserId(userId);
        addressService.save(address);
        if (address.getIsDefault() != null && address.getIsDefault() == 1) {
            addressService.setDefault(userId, address.getId());
        }
        return Result.success("添加成功");
    }

    @PutMapping("/update")
    public Result<?> update(@RequestBody Address address, HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("userId");
        address.setUserId(userId);
        addressService.updateById(address);
        if (address.getIsDefault() != null && address.getIsDefault() == 1) {
            addressService.setDefault(userId, address.getId());
        }
        return Result.success("修改成功");
    }

    @DeleteMapping("/delete/{id}")
    public Result<?> delete(@PathVariable Long id) {
        addressService.removeById(id);
        return Result.success("删除成功");
    }

    @PutMapping("/setDefault/{id}")
    public Result<?> setDefault(@PathVariable Long id, HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("userId");
        addressService.setDefault(userId, id);
        return Result.success("设置成功");
    }
}
