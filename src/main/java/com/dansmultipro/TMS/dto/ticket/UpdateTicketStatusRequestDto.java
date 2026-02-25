package com.dansmultipro.TMS.dto.ticket;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class UpdateTicketStatusRequestDto {

    @NotBlank(message = "Status code must not be blank")
    @Size(max = 20, message = "Status code must not exceed 20 characters")
    private String statusCode;


    public String getStatusCode() {
        return statusCode;
    }

    public void setStatusCode(String statusCode) {
        this.statusCode = statusCode;
    }
}

