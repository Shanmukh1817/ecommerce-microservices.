package com.ecommerce.order;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

/**
 * Entry point for order-service.
 *
 * @EnableFeignClients tells Spring to scan for interfaces annotated
 * with @FeignClient (see client/ProductClient.java) and generate a
 * working HTTP client implementation for each one at startup. Without
 * this annotation, Spring would never activate Feign's component scan
 * and injecting ProductClient anywhere would fail.
 */
@SpringBootApplication
@EnableFeignClients
public class OrderServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(OrderServiceApplication.class, args);
    }
}
