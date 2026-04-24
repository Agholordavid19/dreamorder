package com.dreamorder.dreamorder.entity;

import com.dreamorder.dreamorder.dto.OrderItemRequest;
import com.dreamorder.dreamorder.dto.PlaceOrderRequest;
import com.dreamorder.dreamorder.service.OrderServiceImplementation;
import lombok.RequiredArgsConstructor;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;

import java.util.List;


@RequiredArgsConstructor
public class PlaceOrderTest {

    @InjectMocks
    private OrderServiceImplementation orderService;

    @Test
    @DisplayName("user does an order")
    void placeOrder(){
        //this is setting up the setItems-the items(products)
        OrderItemRequest item = new OrderItemRequest();
        item.setQty(2);
        item.setUuid("f3a9c2d7-6b4e-4e1a-9f5b-2c8d7a1e9b64");
        item.setUnitPrice("10.00");
        List<OrderItemRequest> itemsCollection = List.of(item);

        ShippingAddressRequest address = new ShippingAddressRequest()

        //this is setting the order request or rather what comes from the frontend
        PlaceOrderRequest orderRequest = new PlaceOrderRequest();
        orderRequest.setItems(itemsCollection);
        orderRequest.setPaymentMethod("Wallet");
        orderRequest.setShippingAddress();
        orderService.createCustomerOrder(orderRequest);
    }


}
