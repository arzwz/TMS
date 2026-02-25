package com.dansmultipro.TMS.dto;

public class ErrorResponseDto<T> {
    private T message;

    public ErrorResponseDto(T message) {
        this.message = message;
    }

    public T getMessage() {
        return message;
    }

    public void setMessage(T message) {
        this.message = message;
    }
}
