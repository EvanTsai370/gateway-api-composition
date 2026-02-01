package org.example.gateway.services;

import org.example.gateway.model.TicketInfo;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

public class KitchenService {
    private final WebClient webClient;

    public KitchenService(WebClient.Builder builder, String baseUrl) {
        // 厨房服务的基础 URL
        this.webClient = builder.baseUrl(baseUrl).build();
    }

    public Mono<TicketInfo> findTicketByOrderId(String orderId) {
        // 调用厨房服务查询小票
        return webClient.get()
                .uri("/tickets/{orderId}", orderId)
                .retrieve()
                .bodyToMono(TicketInfo.class);
    }
}
