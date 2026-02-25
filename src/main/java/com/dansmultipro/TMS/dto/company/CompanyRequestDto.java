package com.dansmultipro.TMS.dto.company;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class CompanyRequestDto {

    @NotBlank(message = "Company name must not be blank")
    @Size(max = 50, message = "Company name must not exceed 50 characters")
    private String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

}

