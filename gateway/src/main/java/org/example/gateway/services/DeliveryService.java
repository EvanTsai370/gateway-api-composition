package org.example.gateway.services;

import org.example.gateway.model.DeliveryInfo;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

public class DeliveryService {
    private final WebClient webClient;

    public DeliveryService(WebClient.Builder builder, String baseUrl) {
        // 配送服务的基础 URL
        this.webClient = builder.baseUrl(baseUrl).build();
    }

    public Mono<DeliveryInfo> findDeliveryByOrderId(String orderId) {
        // 调用配送服务查询配送信息
        return webClient.get()
                .uri("/deliveries/{orderId}", orderId)
                .retrieve()
                .bodyToMono(DeliveryInfo.class);
    }
}
