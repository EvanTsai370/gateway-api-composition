package org.example.gateway.orders;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

@Validated
@ConfigurationProperties(prefix = "order")
public class OrderDestinations {
    // 下游服务地址配置（由 application.yml 注入）
    private String orderServiceUrl;
    private String kitchenServiceUrl;
    private String deliveryServiceUrl;
    private String accountingServiceUrl;

    public String getOrderServiceUrl() {
        return orderServiceUrl;
    }

    public void setOrderServiceUrl(String orderServiceUrl) {
        this.orderServiceUrl = orderServiceUrl;
    }

    public String getKitchenServiceUrl() {
        return kitchenServiceUrl;
    }

    public void setKitchenServiceUrl(String kitchenServiceUrl) {
        this.kitchenServiceUrl = kitchenServiceUrl;
    }

    public String getDeliveryServiceUrl() {
        return deliveryServiceUrl;
    }

    public void setDeliveryServiceUrl(String deliveryServiceUrl) {
        this.deliveryServiceUrl = deliveryServiceUrl;
    }

    public String getAccountingServiceUrl() {
        return accountingServiceUrl;
    }

    public void setAccountingServiceUrl(String accountingServiceUrl) {
        this.accountingServiceUrl = accountingServiceUrl;
    }
}
