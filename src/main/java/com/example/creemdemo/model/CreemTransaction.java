package com.example.creemdemo.model;

import java.math.BigDecimal;
import lombok.Data;

@Data
public class CreemTransaction {
    private String id;
    private String mode;
    private String object;
    private Long amount;
    private Long amountPaid;
    private Long discountAmount;
    private String currency;
    private String type;
    private String taxCountry;
    private Long taxAmount;
    private String status;
    private Long refundedAmount;
    private String order;
    private String subscription;
    private String customer;
    private String description;
    private Long periodStart;
    private Long periodEnd;
    private Long createdAt;
}
