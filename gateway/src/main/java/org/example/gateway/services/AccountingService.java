package org.example.gateway.services;

import org.example.gateway.model.BillInfo;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

public class AccountingService {
    private final WebClient webClient;

    public AccountingService(WebClient.Builder builder, String baseUrl) {
        // 账单服务的基础 URL
        this.webClient = builder.baseUrl(baseUrl).build();
    }

    public Mono<BillInfo> findBillByOrderId(String orderId) {
        // 调用账单服务查询账单
        return webClient.get()
                .uri("/bills/{orderId}", orderId)
                .retrieve()
                .bodyToMono(BillInfo.class);
    }
}
