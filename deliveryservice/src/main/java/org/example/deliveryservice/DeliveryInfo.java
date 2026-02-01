package org.example.deliveryservice;

public record DeliveryInfo(String deliveryId, String orderId, String courier) {
    // 配送服务返回的配送信息
}
