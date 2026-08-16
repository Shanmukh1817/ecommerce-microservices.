package com.ecommerce.order.service;

import com.ecommerce.order.client.ProductClient;
import com.ecommerce.order.dto.ProductDTO;
import com.ecommerce.order.exception.OrderNotFoundException;
import com.ecommerce.order.model.Order;
import com.ecommerce.order.model.OrderStatus;
import com.ecommerce.order.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final ProductClient productClient;

    @Autowired
    public OrderService(OrderRepository orderRepository, ProductClient productClient) {
        this.orderRepository = orderRepository;
        this.productClient = productClient;
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public Order getOrderById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new OrderNotFoundException(id));
    }

    /**
     * This is the key inter-service workflow in the whole project:
     *
     * 1. Call product-service (via Feign) to fetch the current price
     *    and stock level for the requested productId.
     * 2. If product-service can't find it, Feign throws
     *    FeignException.NotFound, which GlobalExceptionHandler turns
     *    into a clean 404 for our caller.
     * 3. Calculate totalPrice ourselves - order-service is the source
     *    of truth for order data (price at time of purchase), not
     *    product-service.
     * 4. Call product-service AGAIN to decrement stock, now that we
     *    know the order is valid.
     * 5. Persist the Order locally in order-service's own database.
     *
     * Note this is a synchronous, request/response chain (Order ->
     * Product -> Order). In a production system you'd often make step
     * 4 asynchronous (e.g. publish an event to Kafka/RabbitMQ) so
     * order-service doesn't block waiting on product-service and the
     * two stay more loosely coupled - a common interview follow-up.
     */
    public Order placeOrder(Long productId, Integer quantity) {
        ProductDTO product = productClient.getProductById(productId);

        Order order = new Order(productId, quantity);
        order.setTotalPrice(product.getPrice() * quantity);
        order.setOrderDate(LocalDateTime.now());

        productClient.reduceStock(productId, quantity);

        order.setStatus(OrderStatus.CONFIRMED);
        return orderRepository.save(order);
    }

    public void cancelOrder(Long id) {
        Order order = getOrderById(id);
        order.setStatus(OrderStatus.CANCELLED);
        orderRepository.save(order);
    }
}
