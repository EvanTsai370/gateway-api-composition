package org.example.kitchenservice;

public record TicketInfo(String ticketId, String orderId, String kitchenStatus) {
    // 厨房服务返回的小票信息
}
