package com.ecommerce.product.controller;

import com.ecommerce.product.model.Product;
import com.ecommerce.product.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST controller - the HTTP entry point for everything Product-related.
 *
 * @RestController = @Controller + @ResponseBody. It means every method's
 * return value is automatically serialized to JSON (via Jackson) and
 * written directly to the HTTP response body, instead of being resolved
 * as a view name.
 *
 * @RequestMapping sets the base path - every endpoint below is prefixed
 * with /api/products.
 */
@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;

    @Autowired
    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    // GET /api/products -> list every product
    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts() {
        return ResponseEntity.ok(productService.getAllProducts());
    }

    // GET /api/products/5 -> fetch a single product by id
    // @PathVariable pulls the {id} segment out of the URL and binds it
    // to the method parameter.
    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable Long id) {
        return ResponseEntity.ok(productService.getProductById(id));
    }

    // POST /api/products -> create a new product
    // @RequestBody deserializes the incoming JSON into a Product object.
    // @Valid triggers the Bean Validation annotations on Product
    // (@NotBlank, @Positive) - failures are caught by
    // GlobalExceptionHandler.handleValidation().
    @PostMapping
    public ResponseEntity<Product> createProduct(@Valid @RequestBody Product product) {
        Product saved = productService.createProduct(product);
        // 201 Created is the correct status for a successful POST that
        // creates a new resource (as opposed to 200 OK).
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    // PUT /api/products/5 -> replace an existing product's fields
    @PutMapping("/{id}")
    public ResponseEntity<Product> updateProduct(@PathVariable Long id,
                                                  @Valid @RequestBody Product product) {
        return ResponseEntity.ok(productService.updateProduct(id, product));
    }

    // DELETE /api/products/5
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
        // 204 No Content: request succeeded, nothing to send back.
        return ResponseEntity.noContent().build();
    }

    // PATCH /api/products/5/reduce-stock?quantity=2
    // Internal endpoint called by order-service when an order is placed.
    @PatchMapping("/{id}/reduce-stock")
    public ResponseEntity<Product> reduceStock(@PathVariable Long id,
                                                @RequestParam Integer quantity) {
        return ResponseEntity.ok(productService.reduceStock(id, quantity));
    }
}
