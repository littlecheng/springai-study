

package com.nsy.springaistudy.entity.api;

public class Address {

    private static final long serialVersionUID = 661434701950670670L;

    private Long addressId;

    private String addressName;

    private String userId;

    public Long getAddressId() {
        return addressId;
    }

    public void setAddressId(final Long addressId) {
        this.addressId = addressId;
    }

    public String getAddressName() {
        return addressName;
    }

    public void setAddressName(final String addressName) {
        this.addressName = addressName;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }
}
