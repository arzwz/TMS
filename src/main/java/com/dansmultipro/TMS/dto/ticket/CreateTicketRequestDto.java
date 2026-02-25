package com.dansmultipro.TMS.dto.ticket;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.UUID;

public class CreateTicketRequestDto {

    @NotBlank(message = "Ticket title must not be blank")
    @Size(max = 150, message = "Ticket title must not exceed 150 characters")
    private String title;

    @NotBlank(message = "Ticket description must not be blank")
    private String description;

    @NotNull(message = "Product ID must not be null")
    private UUID productId;


    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public UUID getProductId() {
        return productId;
    }

    public void setProductId(UUID productId) {
        this.productId = productId;
    }
}

