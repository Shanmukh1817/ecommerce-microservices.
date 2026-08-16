package com.ecommerce.order.client;

import com.ecommerce.order.dto.ProductDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

/**
 * This is how order-service talks to product-service over HTTP,
 * WITHOUT writing any manual RestTemplate/HttpClient boilerplate.
 *
 * @FeignClient(name = "product-service") does NOT point to a fixed
 * URL. "product-service" is the Eureka registration name (see
 * spring.application.name in product-service's application.yml).
 * At runtime, Feign asks Eureka "where is product-service right now?",
 * gets back a live host:port, and sends the request there. If we scale
 * product-service to 3 instances, Feign + Eureka load-balance across
 * them automatically.
 *
 * The method signatures below mirror ProductController's endpoints
 * EXACTLY (same path, same HTTP verb) - Feign uses these annotations
 * to build the actual HTTP request, then deserializes the JSON
 * response into a ProductDTO for us.
 */
@FeignClient(name = "product-service")
public interface ProductClient {

    @GetMapping("/api/products/{id}")
    ProductDTO getProductById(@PathVariable("id") Long id);

    @PatchMapping("/api/products/{id}/reduce-stock")
    ProductDTO reduceStock(@PathVariable("id") Long id, @RequestParam("quantity") Integer quantity);
}
