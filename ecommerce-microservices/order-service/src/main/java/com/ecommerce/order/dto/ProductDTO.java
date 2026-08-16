package com.ecommerce.order.dto;

/**
 * A DTO (Data Transfer Object) that mirrors the JSON shape returned by
 * product-service's GET /api/products/{id} endpoint.
 *
 * order-service is NOT allowed to import product-service's Product
 * entity directly (that would couple the two services' internal code
 * together and defeat the purpose of splitting them up). Instead we
 * define our own lightweight copy of just the fields we need. Feign
 * uses this class to deserialize the JSON response into a Java object.
 */
public class ProductDTO {

    private Long id;
    private String name;
    private Double price;
    private Integer quantity;

    public ProductDTO() {
    }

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
