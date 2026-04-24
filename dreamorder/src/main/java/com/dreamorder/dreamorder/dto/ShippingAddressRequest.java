package com.dreamorder.dreamorder.dto;

import lombok.Data;

@Data
public class ShippingAddressRequest {
    private String street;
    private String city;
    private State state;
    private String country;
}
