package com.dreamorder.dreamorder.entity;

import com.dreamorder.dreamorder.dto.CustomerOrderRequest;
import lombok.RequiredArgsConstructor;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@RequiredArgsConstructor
public class OrderTest {


    @Test
    @DisplayName("create new order")
    void createOrder_thenSave(){
        CustomerOrderRequest newOrder = new CustomerOrderRequest();
    }
}
