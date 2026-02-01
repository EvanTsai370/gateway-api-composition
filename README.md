# Gateway API Composition Demo

## Overview
This is a multi-module Maven demo that uses Spring Cloud Gateway and WebFlux to implement API composition. The gateway aggregates data from multiple backend services and returns a single `OrderDetails` response.

## Modules
- `gateway`: Spring Cloud Gateway + WebFlux composition handler
- `orderservice`: returns order info
- `kitchenservice`: returns ticket info
- `deliveryservice`: returns delivery info
- `accountingservice`: returns bill info

## Ports
Current configured ports:
- gateway: `9080`
- orderservice: `9081`
- kitchenservice: `8082`
- deliveryservice: `8083`
- accountingservice: `8084`

If these ports are occupied, update the `application.yml` files in each module.

## Build
From the project root:

```bash
mvn -DskipTests package
```

## Run
Start each service in separate terminals:

```bash
mvn -pl orderservice spring-boot:run
mvn -pl kitchenservice spring-boot:run
mvn -pl deliveryservice spring-boot:run
mvn -pl accountingservice spring-boot:run
mvn -pl gateway spring-boot:run
```

## Test
Gateway composition endpoint:

```bash
curl http://localhost:9080/orders/1001
```

Direct service calls:

```bash
curl http://localhost:9081/orders/1001
curl http://localhost:8082/tickets/1001
curl http://localhost:8083/deliveries/1001
curl http://localhost:8084/bills/1001
```

## Notes
- Gateway uses `WebClient` with WebFlux and combines responses using `Mono.zip`.
- Downstream services are simple stubs returning fixed data.
