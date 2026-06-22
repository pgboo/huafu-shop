package com.huafu.shop.controller;

import com.huafu.shop.common.Result;
import com.huafu.shop.entity.Banner;
import com.huafu.shop.service.BannerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/user/banner")
public class BannerController {

    @Autowired
    private BannerService bannerService;

    @GetMapping("/list")
    public Result<?> list() {
        List<Banner> list = bannerService.listActive();
        return Result.success(list);
    }
}
