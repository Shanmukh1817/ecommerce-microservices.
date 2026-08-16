package com.ecommerce.product.repository;

import com.ecommerce.product.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Data access layer for Product.
 *
 * By extending JpaRepository<Product, Long> we get a full set of CRUD
 * methods (save, findById, findAll, deleteById, etc.) for FREE - Spring
 * generates the implementation at runtime via a dynamic proxy. We
 * didn't write a single line of SQL or JDBC code.
 *
 * <Product, Long> means: this repository manages Product entities
 * whose primary key (@Id) is of type Long.
 *
 * @Repository marks this as a Spring bean in the persistence layer and
 * enables automatic translation of database exceptions into Spring's
 * DataAccessException hierarchy.
 */
@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    // No methods needed yet - JpaRepository already gives us:
    // save(), findById(), findAll(), existsById(), deleteById(), count()...
    //
    // If we needed custom queries, we could add method signatures like:
    //   List<Product> findByNameContainingIgnoreCase(String name);
    // and Spring Data would generate the query from the method name alone.
}
