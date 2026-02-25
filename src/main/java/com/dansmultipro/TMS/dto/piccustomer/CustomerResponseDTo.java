package com.dansmultipro.TMS.dto.piccustomer;

import java.util.UUID;

public class CustomerResponseDTo {
    private UUID customerId;
    private String customerName;

    public UUID getCustomerId() {
        return customerId;
    }

    public void setCustomerId(UUID customerId) {
        this.customerId = customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }
}
