package com.ecommerce.eureka;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

/**
 * Entry point for the Eureka Discovery Server.
 *
 * Every other microservice (product-service, order-service, api-gateway)
 * registers itself with this server on startup. Instead of hardcoding
 * "product-service is at http://localhost:8081", services just ask Eureka
 * "where is product-service right now?" and Eureka returns the current
 * address(es). This is what makes the system a true microservices setup:
 * services can scale up/down or move without breaking callers.
 */
@SpringBootApplication
@EnableEurekaServer
public class EurekaServerApplication {

    public static void main(String[] args) {
        SpringApplication.run(EurekaServerApplication.class, args);
    }
}
