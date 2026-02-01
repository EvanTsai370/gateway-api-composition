package org.example.accountingservice;

public record BillInfo(String billId, String orderId, String total) {
    // 账单服务返回的账单信息
}
