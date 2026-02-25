package com.dansmultipro.TMS.dto.piccustomer;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.List;
import java.util.UUID;

public class PicCustomerRequestDto {

    @NotNull(message = "PIC ID must not be null")
    private UUID picId;

    @NotEmpty(message = "Customer ID must not be null")
    private List<UUID> customerId;

    public UUID getPicId() {
        return picId;
    }

    public void setPicId(UUID picId) {
        this.picId = picId;
    }

    public List<UUID> getCustomerId() {
        return customerId;
    }

    public void setCustomerId(List<UUID> customerId) {
        this.customerId = customerId;
    }
}

