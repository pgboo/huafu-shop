package com.huafu.shop.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.huafu.shop.entity.OrderInfo;
import com.huafu.shop.entity.OrderItem;
import com.huafu.shop.entity.Product;
import com.huafu.shop.entity.SysUser;
import com.huafu.shop.mapper.OrderInfoMapper;
import com.huafu.shop.mapper.OrderItemMapper;
import com.huafu.shop.mapper.ProductMapper;
import com.huafu.shop.mapper.SysUserMapper;
import com.huafu.shop.service.OrderInfoService;
import com.huafu.shop.util.OrderNoUtil;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class OrderInfoServiceImpl extends ServiceImpl<OrderInfoMapper, OrderInfo> implements OrderInfoService {

    @Autowired
    private OrderItemMapper orderItemMapper;
    @Autowired
    private ProductMapper productMapper;
    @Autowired
    private SysUserMapper sysUserMapper;

    @Override
    @Transactional
    public OrderInfo createOrder(Long userId, Long addressId, List<Long> productIds, List<Integer> quantities, String remark) {
        BigDecimal totalAmount = BigDecimal.ZERO;
        List<OrderItem> items = new ArrayList<>();

        for (int i = 0; i < productIds.size(); i++) {
            Product product = productMapper.selectById(productIds.get(i));
            if (product == null) {
                throw new RuntimeException("商品不存在: " + productIds.get(i));
            }
            if (product.getStatus() != 1) {
                throw new RuntimeException("商品已下架: " + product.getName());
            }
            int qty = quantities.get(i);
            if (product.getStock() < qty) {
                throw new RuntimeException("库存不足: " + product.getName());
            }
            int updated = productMapper.updateStock(product.getId(), qty);
            if (updated == 0) {
                throw new RuntimeException("库存不足: " + product.getName());
            }

            OrderItem item = new OrderItem();
            item.setProductId(product.getId());
            item.setProductName(product.getName());
            item.setProductImage(product.getImage());
            item.setPrice(product.getPrice());
            item.setQuantity(qty);
            items.add(item);
            totalAmount = totalAmount.add(product.getPrice().multiply(BigDecimal.valueOf(qty)));
        }

        OrderInfo order = new OrderInfo();
        order.setOrderNo(OrderNoUtil.generate());
        order.setUserId(userId);
        order.setTotalAmount(totalAmount);
        order.setStatus(0);
        order.setAddressId(addressId);
        order.setRemark(remark);
        save(order);

        for (OrderItem item : items) {
            item.setOrderId(order.getId());
            orderItemMapper.insert(item);
        }

        order.setItems(items);
        return order;
    }

    @Override
    public IPage<OrderInfo> pageQuery(IPage<OrderInfo> page, Long userId, Integer status) {
        LambdaQueryWrapper<OrderInfo> wrapper = new LambdaQueryWrapper<>();
        if (userId != null) {
            wrapper.eq(OrderInfo::getUserId, userId);
        }
        if (status != null) {
            wrapper.eq(OrderInfo::getStatus, status);
        }
        wrapper.orderByDesc(OrderInfo::getCreateTime);
        return page(page, wrapper);
    }

    @Override
    public IPage<OrderInfo> pageQueryAdmin(IPage<OrderInfo> page, String orderNo, Integer status) {
        LambdaQueryWrapper<OrderInfo> wrapper = new LambdaQueryWrapper<>();
        if (StringUtils.isNotBlank(orderNo)) {
            wrapper.like(OrderInfo::getOrderNo, orderNo);
        }
        if (status != null) {
            wrapper.eq(OrderInfo::getStatus, status);
        }
        wrapper.orderByDesc(OrderInfo::getCreateTime);
        IPage<OrderInfo> result = page(page, wrapper);
        // 填充用户名
        List<Long> userIds = result.getRecords().stream().map(OrderInfo::getUserId).distinct().collect(Collectors.toList());
        if (!userIds.isEmpty()) {
            Map<Long, String> userMap = sysUserMapper.selectBatchIds(userIds).stream()
                    .collect(Collectors.toMap(SysUser::getId, SysUser::getUsername));
            result.getRecords().forEach(o -> o.setUsername(userMap.get(o.getUserId())));
        }
        return result;
    }

    @Override
    public OrderInfo getDetailById(Long id) {
        OrderInfo order = getById(id);
        if (order != null) {
            LambdaQueryWrapper<OrderItem> wrapper = new LambdaQueryWrapper<>();
            wrapper.eq(OrderItem::getOrderId, id);
            order.setItems(orderItemMapper.selectList(wrapper));
        }
        return order;
    }

    @Override
    public OrderInfo getDetailByOrderNo(String orderNo) {
        OrderInfo order = baseMapper.selectByOrderNo(orderNo);
        if (order != null) {
            LambdaQueryWrapper<OrderItem> wrapper = new LambdaQueryWrapper<>();
            wrapper.eq(OrderItem::getOrderId, order.getId());
            order.setItems(orderItemMapper.selectList(wrapper));
        }
        return order;
    }

    @Override
    public void payOrder(Long id) {
        OrderInfo order = getById(id);
        if (order == null) throw new RuntimeException("订单不存在");
        if (order.getStatus() != 0) throw new RuntimeException("订单状态异常");
        order.setStatus(1);
        order.setPayTime(LocalDateTime.now());
        updateById(order);
    }

    @Override
    public void shipOrder(Long id) {
        OrderInfo order = getById(id);
        if (order == null) throw new RuntimeException("订单不存在");
        if (order.getStatus() != 1) throw new RuntimeException("订单状态异常");
        order.setStatus(2);
        order.setShipTime(LocalDateTime.now());
        updateById(order);
    }

    @Override
    public void receiveOrder(Long id) {
        OrderInfo order = getById(id);
        if (order == null) throw new RuntimeException("订单不存在");
        if (order.getStatus() != 2) throw new RuntimeException("订单状态异常");
        order.setStatus(3);
        order.setReceiveTime(LocalDateTime.now());
        updateById(order);
    }

    @Override
    @Transactional
    public void cancelOrder(Long id) {
        OrderInfo order = getById(id);
        if (order == null) throw new RuntimeException("订单不存在");
        if (order.getStatus() != 0) throw new RuntimeException("只有未支付订单可取消");
        LambdaQueryWrapper<OrderItem> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(OrderItem::getOrderId, id);
        List<OrderItem> items = orderItemMapper.selectList(wrapper);
        for (OrderItem item : items) {
            productMapper.updateStock(item.getProductId(), -item.getQuantity());
        }
        order.setStatus(4);
        updateById(order);
    }

    @Override
    @Transactional
    public void refundOrder(Long id) {
        OrderInfo order = getById(id);
        if (order == null) throw new RuntimeException("订单不存在");
        if (order.getStatus() != 1) throw new RuntimeException("只有已支付订单可退款");
        LambdaQueryWrapper<OrderItem> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(OrderItem::getOrderId, id);
        List<OrderItem> items = orderItemMapper.selectList(wrapper);
        for (OrderItem item : items) {
            productMapper.updateStock(item.getProductId(), -item.getQuantity());
        }
        order.setStatus(5);
        updateById(order);
    }
}
