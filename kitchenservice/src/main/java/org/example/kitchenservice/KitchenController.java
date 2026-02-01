package org.example.kitchenservice;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
public class KitchenController {
    @GetMapping("/tickets/{orderId}")
    public Mono<TicketInfo> getTicket(@PathVariable("orderId") String orderId) {
        // Demo：返回固定数据
        TicketInfo ticket = new TicketInfo("T-" + orderId, orderId, "PREPARING");
        return Mono.just(ticket);
    }
}
