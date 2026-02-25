package com.dansmultipro.TMS.dto.piccustomer;

import java.util.List;
import java.util.UUID;

public class PicCustomerResponseDto {

    private UUID picId;
    private String picName;
    private List<CustomerResponseDTo> customerResponses;

    public List<CustomerResponseDTo> getCustomerResponses() {
        return customerResponses;
    }

    public void setCustomerResponses(List<CustomerResponseDTo> customerResponses) {
        this.customerResponses = customerResponses;
    }

    public UUID getPicId() {
        return picId;
    }

    public void setPicId(UUID picId) {
        this.picId = picId;
    }

    public String getPicName() {
        return picName;
    }

    public void setPicName(String picName) {
        this.picName = picName;
    }

}

