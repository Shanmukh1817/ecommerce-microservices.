package com.ecommerce.order.repository;

import com.ecommerce.order.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

    // Spring Data JPA parses this method name and generates the query
    // "SELECT * FROM orders WHERE product_id = ?" automatically - no
    // @Query annotation or SQL needed for simple lookups like this.
    List<Order> findByProductId(Long productId);
}
