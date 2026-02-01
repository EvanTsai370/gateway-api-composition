package org.example.gateway.orders;

import org.example.gateway.services.AccountingService;
import org.example.gateway.services.DeliveryService;
import org.example.gateway.services.KitchenService;
import org.example.gateway.services.OrderService;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.ServerResponse;
import org.springframework.web.reactive.function.server.RouterFunctions;
import org.springframework.web.reactive.function.client.WebClient;

import static org.springframework.web.reactive.function.server.RequestPredicates.GET;

@Configuration
@EnableConfigurationProperties(OrderDestinations.class)
public class OrderConfiguration {
    @Bean
    public RouteLocator orderProxyRouting(RouteLocatorBuilder builder, OrderDestinations orderDestinations) {
        return builder.routes()
                // 默认代理路由：/orders/** 转发到订单服务
                .route("orders", r -> r.path("/orders/**")
                        .uri(orderDestinations.getOrderServiceUrl()))
                .build();
    }

    @Bean
    public RouterFunction<ServerResponse> orderHandlerRouting(OrderHandlers orderHandlers) {
        // 自定义处理器：对 GET /orders/{orderId} 做 API 组合
        return RouterFunctions.route(GET("/orders/{orderId}"), orderHandlers::getOrderDetails);
    }

    @Bean
    public OrderHandlers orderHandlers(OrderService orderService,
                                       KitchenService kitchenService,
                                       DeliveryService deliveryService,
                                       AccountingService accountingService) {
        // 组合处理器依赖的远程代理服务
        return new OrderHandlers(orderService, kitchenService, deliveryService, accountingService);
    }

    @Bean
    public OrderService orderService(OrderDestinations orderDestinations, WebClient.Builder builder) {
        // 订单服务 WebClient 代理
        return new OrderService(builder, orderDestinations.getOrderServiceUrl());
    }

    @Bean
    public KitchenService kitchenService(OrderDestinations orderDestinations, WebClient.Builder builder) {
        // 厨房服务 WebClient 代理
        return new KitchenService(builder, orderDestinations.getKitchenServiceUrl());
    }

    @Bean
    public DeliveryService deliveryService(OrderDestinations orderDestinations, WebClient.Builder builder) {
        // 配送服务 WebClient 代理
        return new DeliveryService(builder, orderDestinations.getDeliveryServiceUrl());
    }

    @Bean
    public AccountingService accountingService(OrderDestinations orderDestinations, WebClient.Builder builder) {
        // 账单服务 WebClient 代理
        return new AccountingService(builder, orderDestinations.getAccountingServiceUrl());
    }
}
