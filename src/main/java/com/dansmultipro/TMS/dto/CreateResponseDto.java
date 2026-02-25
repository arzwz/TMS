package com.dansmultipro.TMS.dto;

import java.util.UUID;

public class CreateResponseDto {
    private UUID id;
    private String massage;

    public CreateResponseDto(UUID id, String massage) {
        this.id = id;
        this.massage = massage;
    }

    public CreateResponseDto(String massage) {
        this.massage = massage;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getMassage() {
        return massage;
    }

    public void setMassage(String massage) {
        this.massage = massage;
    }
}
