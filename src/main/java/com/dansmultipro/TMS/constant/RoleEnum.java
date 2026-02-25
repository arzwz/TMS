package com.dansmultipro.TMS.constant;

public enum RoleEnum {
    CUST("CUST"),
    PIC("PIC"),
    SA("Super Admin");

    private final String desc;

    RoleEnum(String desc) {
        this.desc = desc;
    }

    public String getDesc() {
        return desc;
    }
}
