package com.ecommerce.product.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

/**
 * The Product entity - maps directly to a "products" table in the DB.
 *
 * @Entity tells JPA/Hibernate "this class represents a database table."
 * Every instance of this class = one row in that table.
 */
@Entity
@Table(name = "products")
public class Product {

    @Id
    // IDENTITY delegates ID generation to the database's auto-increment
    // column (MySQL/H2 handle this natively). Alternative strategies:
    // SEQUENCE (Oracle/Postgres sequences) or AUTO (let Hibernate pick).
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Product name is required")
    @Column(nullable = false)
    private String name;

    private String description;

    @Positive(message = "Price must be greater than zero")
    @Column(nullable = false)
    private Double price;

    @Positive(message = "Quantity must be greater than zero")
    @Column(nullable = false)
    private Integer quantity;

    // JPA requires a no-args constructor so Hibernate can instantiate
    // the entity via reflection before populating its fields.
    public Product() {
    }

    public Product(String name, String description, Double price, Integer quantity) {
        this.name = name;
        this.description = description;
        this.price = price;
        this.quantity = quantity;
    }

    // Standard getters/setters - Hibernate uses these to read/write
    // field values when mapping rows <-> objects.
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }
}
