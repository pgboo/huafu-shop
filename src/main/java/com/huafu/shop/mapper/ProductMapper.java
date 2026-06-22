package com.huafu.shop.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.huafu.shop.entity.Product;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

@Mapper
public interface ProductMapper extends BaseMapper<Product> {

    @Select("SELECT p.*, c.name as category_name FROM product p LEFT JOIN category c ON p.category_id = c.id WHERE p.id = #{id}")
    Product selectByIdWithCategory(@Param("id") Long id);

    @Update("UPDATE product SET sales = sales + #{quantity}, stock = stock - #{quantity} WHERE id = #{id} AND stock >= #{quantity}")
    int updateStock(@Param("id") Long id, @Param("quantity") Integer quantity);
}
