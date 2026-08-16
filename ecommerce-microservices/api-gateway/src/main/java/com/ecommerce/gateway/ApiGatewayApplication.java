package com.ecommerce.gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Entry point for the API Gateway.
 *
 * The gateway is the single "front door" for every client (a web app,
 * mobile app, or Postman). Clients never call product-service or
 * order-service directly - they call the gateway, and the gateway
 * forwards the request to the right service. This means clients only
 * need to know ONE address, and we can add auth, rate limiting, or
 * logging in one place instead of duplicating it in every service.
 */
@SpringBootApplication
public class ApiGatewayApplication {

    public static void main(String[] args) {
        SpringApplication.run(ApiGatewayApplication.class, args);
    }
}
