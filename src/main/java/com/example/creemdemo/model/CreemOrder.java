package com.example.creemdemo.model;

import java.time.OffsetDateTime;
import lombok.Data;

@Data
public class CreemOrder {
    private String id;
    private String mode;
    private String object;
    private String product;
    private String customer;
    private String transaction;
    private String discount;
    private Integer amount;
    private Integer subTotal;
    private Integer taxAmount;
    private Integer discountAmount;
    private Integer amountDue;
    private Integer amountPaid;
    private String currency;
    private Double fxAmount;
    private String fxCurrency;
    private Double fxRate;
    private String status;
    private String type;
    private String affiliate;
    private OffsetDateTime createdAt;
    private OffsetDateTime updatedAt;
    // Getters/Setters...
}
