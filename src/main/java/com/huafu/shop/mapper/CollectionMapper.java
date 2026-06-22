package com.huafu.shop.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.huafu.shop.entity.UserCollection;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface CollectionMapper extends BaseMapper<UserCollection> {
}
