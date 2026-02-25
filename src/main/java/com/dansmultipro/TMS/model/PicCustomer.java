package com.dansmultipro.TMS.model;

import jakarta.persistence.*;

@Entity
@Table(name = "pic_customers")
public class PicCustomer extends BaseModel {

    @ManyToOne
    @JoinColumn(name = "pic_id", nullable = false)
    private User pic;

    @OneToOne
    @JoinColumn(name = "customer_id", nullable = false)
    private User customer;

    public User getPic() {
        return pic;
    }

    public void setPic(User pic) {
        this.pic = pic;
    }

    public User getCustomer() {
        return customer;
    }

    public void setCustomer(User customer) {
        this.customer = customer;
    }
}

