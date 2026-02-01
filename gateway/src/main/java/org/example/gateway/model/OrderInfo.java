package org.example.gateway.model;

public record OrderInfo(String orderId, String customerName, String status) {
    // 订单基础信息
}
