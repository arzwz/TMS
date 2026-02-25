package com.dansmultipro.TMS.dto;

import java.util.UUID;

public class UpdateResponseDto {
    private UUID id;
    private Integer version;
    private String message;

    public UpdateResponseDto(UUID id, Integer version) {
        this.id = id;
        this.version = version;
    }

    public UpdateResponseDto(UUID id, String message) {
        this.id = id;
        this.message = message;
    }

    public UpdateResponseDto(String message) {
        this.message = message;
    }


    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public Integer getVersion() {
        return version;
    }

    public void setVersion(Integer version) {
        this.version = version;
    }
}
