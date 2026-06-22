package com.huafu.shop.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("customer_service")
public class CustomerService {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long userId;
    private Integer senderType;
    private String content;
    private Integer isRead;
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;
}
