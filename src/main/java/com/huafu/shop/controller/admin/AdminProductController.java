package com.huafu.shop.controller.admin;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.huafu.shop.common.Result;
import com.huafu.shop.entity.Category;
import com.huafu.shop.entity.Product;
import com.huafu.shop.service.CategoryService;
import com.huafu.shop.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
public class AdminProductController {

    @Autowired
    private ProductService productService;
    @Autowired
    private CategoryService categoryService;

    // ==================== 商品分类管理 ====================

    @GetMapping("/category/page")
    public Result<?> categoryPage(@RequestParam(defaultValue = "1") Integer current,
                                  @RequestParam(defaultValue = "10") Integer size,
                                  @RequestParam(required = false) String name) {
        LambdaQueryWrapper<Category> wrapper = new LambdaQueryWrapper<>();
        if (name != null && !name.isEmpty()) {
            wrapper.like(Category::getName, name);
        }
        wrapper.orderByAsc(Category::getId);
        IPage<Category> page = categoryService.page(new Page<>(current, size), wrapper);
        return Result.success(page);
    }

    @GetMapping("/category/list")
    public Result<?> categoryList() {
        List<Category> list = categoryService.list();
        return Result.success(list);
    }

    @GetMapping("/category/{id}")
    public Result<?> categoryDetail(@PathVariable Long id) {
        return Result.success(categoryService.getById(id));
    }

    @PostMapping("/category/add")
    public Result<?> addCategory(@RequestBody Category category) {
        category.setStatus(1);
        categoryService.save(category);
        return Result.success("添加成功");
    }

    @PutMapping("/category/update")
    public Result<?> updateCategory(@RequestBody Category category) {
        categoryService.updateById(category);
        return Result.success("修改成功");
    }

    @DeleteMapping("/category/delete/{id}")
    public Result<?> deleteCategory(@PathVariable Long id) {
        categoryService.removeById(id);
        return Result.success("删除成功");
    }

    // ==================== 商品信息管理 ====================

    @GetMapping("/product/page")
    public Result<?> productPage(@RequestParam(defaultValue = "1") Integer current,
                                 @RequestParam(defaultValue = "10") Integer size,
                                 @RequestParam(required = false) String name,
                                 @RequestParam(required = false) Long categoryId,
                                 @RequestParam(required = false) Integer status) {
        IPage<Product> page = productService.pageQuery(new Page<>(current, size), name, categoryId, status);
        return Result.success(page);
    }

    @GetMapping("/product/{id}")
    public Result<?> productDetail(@PathVariable Long id) {
        Product product = productService.getDetailById(id);
        return Result.success(product);
    }

    @PostMapping("/product/add")
    public Result<?> addProduct(@RequestBody Product product) {
        product.setStatus(1);
        product.setSales(0);
        productService.save(product);
        return Result.success("添加成功");
    }

    @PutMapping("/product/update")
    public Result<?> updateProduct(@RequestBody Product product) {
        productService.updateById(product);
        return Result.success("修改成功");
    }

    @DeleteMapping("/product/delete/{id}")
    public Result<?> deleteProduct(@PathVariable Long id) {
        productService.removeById(id);
        return Result.success("删除成功");
    }
}
