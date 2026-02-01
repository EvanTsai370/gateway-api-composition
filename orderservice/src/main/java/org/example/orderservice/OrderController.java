package org.example.orderservice;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
public class OrderController {
    @GetMapping("/orders/{orderId}")
    public Mono<OrderInfo> getOrder(@PathVariable("orderId") String orderId) {
        // Demo：返回固定数据
        OrderInfo order = new OrderInfo(orderId, "Alice", "CREATED");
        return Mono.just(order);
    }
}
