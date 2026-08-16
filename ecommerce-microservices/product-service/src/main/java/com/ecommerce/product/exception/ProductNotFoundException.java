package com.ecommerce.product.exception;

/**
 * Custom unchecked exception thrown when a lookup by ID fails to find
 * a matching product. Extending RuntimeException means callers are NOT
 * forced to catch it (unlike checked exceptions) - it propagates up to
 * our GlobalExceptionHandler, which turns it into a proper HTTP 404.
 */
public class ProductNotFoundException extends RuntimeException {
    public ProductNotFoundException(Long id) {
        super("Product not found with id: " + id);
    }
}
