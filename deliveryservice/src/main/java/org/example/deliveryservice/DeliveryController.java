package org.example.deliveryservice;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
public class DeliveryController {
    @GetMapping("/deliveries/{orderId}")
    public Mono<DeliveryInfo> getDelivery(@PathVariable("orderId") String orderId) {
        // Demo：返回固定数据
        DeliveryInfo delivery = new DeliveryInfo("D-" + orderId, orderId, "ZhangSan");
        return Mono.just(delivery);
    }
}
