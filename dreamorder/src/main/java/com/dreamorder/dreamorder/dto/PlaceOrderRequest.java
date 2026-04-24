package com.dreamorder.dreamorder.dto;

import lombok.Data;

import java.util.List;

@Data
public class PlaceOrderRequest {
    private List<OrderItemRequest> items;
    private ShippingAddressRequest shippingAddress;
    private String paymentMethod;
}
