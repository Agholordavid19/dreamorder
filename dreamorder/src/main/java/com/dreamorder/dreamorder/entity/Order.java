package com.dreamorder.dreamorder.entity;

import com.dreamorder.dreamorder.dto.PaymentMethod;
import com.dreamorder.dreamorder.dto.Status;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(nullable = false, unique = true)
    private String id;
    @Column(nullable = false, name = "buyer_id")
    private String buyerId;
    @Column(nullable = false, columnDefinition = "VARCHAR(50) DEFAULT 'PENDING'")
    @Enumerated(EnumType.STRING)
    private Status status;
    @Column(nullable = false)
    private BigDecimal totalAmount;
    @Column(nullable = false, columnDefinition = "DEFAULT NGN")
    private String currency;
    @Column(nullable = false)
    private PaymentMethod paymentMethod;
    @Column(nullable = false)
    private ShippingAddress shippingAddressRequest;
    @Column(nullable = false, unique = true)
    private String idempotencyKey;
    @Column(nullable = true)
    private LocalDateTime cancelledAt;
    @Column(nullable = true)
    private String cancelReason;
}
