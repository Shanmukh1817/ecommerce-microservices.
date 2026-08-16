package com.ecommerce.product.service;

import com.ecommerce.product.exception.ProductNotFoundException;
import com.ecommerce.product.model.Product;
import com.ecommerce.product.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Business logic layer, sitting between the Controller (HTTP concerns)
 * and the Repository (database concerns). Controllers should stay thin
 * and just handle request/response mapping; the "what actually happens"
 * logic belongs here.
 *
 * @Service marks this as a Spring-managed bean so it can be injected
 * wherever it's needed (in this case, into ProductController).
 */
@Service
public class ProductService {

    private final ProductRepository productRepository;

    // Constructor injection (preferred over @Autowired on fields):
    // Spring sees this is the only constructor and automatically
    // injects a ProductRepository bean when creating ProductService.
    // This also makes the class easier to unit test - you can just
    // `new ProductService(mockRepository)` without needing Spring at all.
    @Autowired
    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public Product getProductById(Long id) {
        // findById returns an Optional<Product>. orElseThrow either
        // unwraps the value if present, or runs the lambda (throwing
        // our custom exception) if it's empty - avoids null checks.
        return productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));
    }

    public Product createProduct(Product product) {
        // save() does an INSERT if the entity's id is null,
        // or an UPDATE if the id already exists - Hibernate decides
        // based on whether the id field is populated.
        return productRepository.save(product);
    }

    public Product updateProduct(Long id, Product updatedProduct) {
        Product existing = getProductById(id); // throws 404 if missing
        existing.setName(updatedProduct.getName());
        existing.setDescription(updatedProduct.getDescription());
        existing.setPrice(updatedProduct.getPrice());
        existing.setQuantity(updatedProduct.getQuantity());
        return productRepository.save(existing);
    }

    public void deleteProduct(Long id) {
        Product existing = getProductById(id); // ensures it exists first
        productRepository.delete(existing);
    }

    // Called by order-service (via Feign) before an order is placed,
    // to make sure there's enough stock, then to decrement it.
    public Product reduceStock(Long id, Integer quantityToReduce) {
        Product product = getProductById(id);
        if (product.getQuantity() < quantityToReduce) {
            throw new IllegalStateException("Insufficient stock for product id: " + id);
        }
        product.setQuantity(product.getQuantity() - quantityToReduce);
        return productRepository.save(product);
    }
}
