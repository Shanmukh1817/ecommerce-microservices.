package com.ecommerce.product;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Entry point for product-service.
 *
 * @SpringBootApplication is itself a shortcut for three annotations:
 *  - @Configuration: this class can define Spring beans
 *  - @EnableAutoConfiguration: Spring Boot guesses the beans you need
 *    based on the jars on the classpath (e.g. seeing spring-web means
 *    "set up an embedded Tomcat and a DispatcherServlet")
 *  - @ComponentScan: scan this package and sub-packages for
 *    @Component/@Service/@Repository/@Controller classes and register
 *    them as Spring beans automatically
 */
@SpringBootApplication
public class ProductServiceApplication {

    public static void main(String[] args) {
        // Bootstraps the embedded Tomcat server, creates the Spring
        // ApplicationContext (the container that holds all our beans),
        // and wires everything together.
        SpringApplication.run(ProductServiceApplication.class, args);
    }
}
