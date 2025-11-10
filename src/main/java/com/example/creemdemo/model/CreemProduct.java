package com.example.creemdemo.model;

import lombok.Data;

@Data
public class CreemProduct {
    private String object;
    private String id;
    private String name;
    private String description;
    private String imageUrl;
    private String productUrl;
    private Long price;
    private String currency;
    private String billingType;
    private String billingPeriod;
    private String status;
    private String taxMode;
    private String taxCategory;
    private String defaultSuccessUrl;
    private String mode;
    private String createdAt;
    private String updatedAt;
}
