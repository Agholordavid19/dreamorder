package com.dreamorder.dreamorder.dto;

import lombok.Data;

@Data
public class OrderItemRequest {
    private String uuid;
    private int qty;
    private String unitPrice;
}
