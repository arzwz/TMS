package com.dansmultipro.TMS.dto.productcustomer;

import jakarta.validation.constraints.NotNull;

import java.util.List;
import java.util.UUID;

public class ProductCustomerUpdateDto {

    @NotNull(message = "Product ID must not be null")
    private UUID customerId;

    @NotNull(message = "Product ids must not be empty")
    private List<UUID> productIds;

    public List<UUID> getProductId() {
        return productIds;
    }

    public void setProductId(List<UUID> productIds) {
        this.productIds = productIds;
    }

    public UUID getCustomerId() {
        return customerId;
    }

    public void setCustomerId(UUID customerId) {
        this.customerId = customerId;
    }
}


