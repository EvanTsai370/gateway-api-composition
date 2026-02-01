package org.example.gateway.services;

import org.example.gateway.model.OrderInfo;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

public class OrderService {
    private final WebClient webClient;

    public OrderService(WebClient.Builder builder, String baseUrl) {
        // 订单服务的基础 URL
        this.webClient = builder.baseUrl(baseUrl).build();
    }

    public Mono<OrderInfo> findOrderById(String orderId) {
        // 调用订单服务查询订单
        return webClient.get()
                .uri("/orders/{orderId}", orderId)
                .retrieve()
                .bodyToMono(OrderInfo.class);
    }
}
