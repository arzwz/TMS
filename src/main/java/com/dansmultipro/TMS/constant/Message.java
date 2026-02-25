package com.dansmultipro.TMS.constant;

public enum Message {
    CREATED("Success Saved"),
    UPDATED("Success Updated"),
    DELETED("Success Deleted");

    private final String msg;

    Message(String msg) {
        this.msg = msg;
    }

    public String getMsg() {
        return msg;
    }
}
