package org.example.orderservice;

public record OrderInfo(String orderId, String customerName, String status) {
    // 订单服务返回的基础信息
}
