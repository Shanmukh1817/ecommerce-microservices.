package com.ecommerce.order.model;

// @Enumerated(EnumType.STRING) on Order.status stores these names
// ("PENDING", "CONFIRMED"...) as text in the DB column, instead of
// their ordinal index (0, 1, 2...) which would silently break if we
// ever reordered the enum values.
public enum OrderStatus {
    PENDING,
    CONFIRMED,
    CANCELLED,
    FAILED
}
