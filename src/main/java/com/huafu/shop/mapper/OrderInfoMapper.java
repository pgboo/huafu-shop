package com.huafu.shop.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.huafu.shop.entity.OrderInfo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import java.util.List;

@Mapper
public interface OrderInfoMapper extends BaseMapper<OrderInfo> {

    @Select("SELECT o.*, u.username as user_name FROM order_info o LEFT JOIN sys_user u ON o.user_id = u.id WHERE o.order_no = #{orderNo}")
    OrderInfo selectByOrderNo(@Param("orderNo") String orderNo);
}
