package org.example.accountingservice;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
public class AccountingController {
    @GetMapping("/bills/{orderId}")
    public Mono<BillInfo> getBill(@PathVariable("orderId") String orderId) {
        // Demo：返回固定数据
        BillInfo bill = new BillInfo("B-" + orderId, orderId, "88.00");
        return Mono.just(bill);
    }
}
