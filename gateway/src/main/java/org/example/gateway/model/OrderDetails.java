package org.example.gateway.model;

import java.util.Optional;

import reactor.util.function.Tuple4;

public record OrderDetails(
        OrderInfo orderInfo,
        Optional<TicketInfo> ticketInfo,
        Optional<DeliveryInfo> deliveryInfo,
        Optional<BillInfo> billInfo
) {
    // 聚合后的订单详情
    public static OrderDetails makeOrderDetails(
            Tuple4<OrderInfo, Optional<TicketInfo>, Optional<DeliveryInfo>, Optional<BillInfo>> tuple) {
        return new OrderDetails(tuple.getT1(), tuple.getT2(), tuple.getT3(), tuple.getT4());
    }
}
