package com.dansmultipro.TMS.dto;

public class DeleteResponseDto {
    private String massage;

    public DeleteResponseDto(String massage) {
        this.massage = massage;
    }

    public String getMassage() {
        return massage;
    }

    public void setMassage(String massage) {
        this.massage = massage;
    }
}
