package org.example.gateway.orders;

import java.util.Optional;

import org.example.gateway.model.BillInfo;
import org.example.gateway.model.DeliveryInfo;
import org.example.gateway.model.OrderDetails;
import org.example.gateway.model.OrderInfo;
import org.example.gateway.model.TicketInfo;
import org.example.gateway.services.AccountingService;
import org.example.gateway.services.DeliveryService;
import org.example.gateway.services.KitchenService;
import org.example.gateway.services.OrderService;
import org.springframework.http.MediaType;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;
import reactor.util.function.Tuple4;

public class OrderHandlers {
    private final OrderService orderService;
    private final KitchenService kitchenService;
    private final DeliveryService deliveryService;
    private final AccountingService accountingService;

    public OrderHandlers(OrderService orderService,
                         KitchenService kitchenService,
                         DeliveryService deliveryService,
                         AccountingService accountingService) {
        this.orderService = orderService;
        this.kitchenService = kitchenService;
        this.deliveryService = deliveryService;
        this.accountingService = accountingService;
    }

    public Mono<ServerResponse> getOrderDetails(ServerRequest serverRequest) {
        // 解析路径参数
        String orderId = serverRequest.pathVariable("orderId");

        // 核心服务：订单信息必须成功
        // 下游服务不一定要返回 Mono；只要提供 HTTP 接口，WebClient 就能调用并解析响应。
        Mono<OrderInfo> orderInfo = orderService.findOrderById(orderId);

        Mono<Optional<TicketInfo>> ticketInfo = kitchenService
                .findTicketByOrderId(orderId)
                .map(Optional::of)
                // 非核心服务：失败则返回空
                .onErrorReturn(Optional.empty());

        Mono<Optional<DeliveryInfo>> deliveryInfo = deliveryService
                .findDeliveryByOrderId(orderId)
                .map(Optional::of)
                // 非核心服务：失败则返回空
                .onErrorReturn(Optional.empty());

        Mono<Optional<BillInfo>> billInfo = accountingService
                .findBillByOrderId(orderId)
                .map(Optional::of)
                // 非核心服务：失败则返回空
                .onErrorReturn(Optional.empty());

        // 并行组合多个调用结果
        Mono<Tuple4<OrderInfo, Optional<TicketInfo>, Optional<DeliveryInfo>, Optional<BillInfo>>> combined =
                Mono.zip(orderInfo, ticketInfo, deliveryInfo, billInfo);

        // 转为对外返回的聚合模型
        Mono<OrderDetails> orderDetails = combined.map(OrderDetails::makeOrderDetails);

        return ServerResponse.ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(orderDetails, OrderDetails.class);
    }
}
