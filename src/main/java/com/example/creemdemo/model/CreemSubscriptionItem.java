package com.example.creemdemo.model;

import lombok.Data;

@Data
public class CreemSubscriptionItem {

    private String id;
    private String mode;
    private String object;
    private String productId;
    private String priceId;
    private Integer units;
    private String createdAt;
    private String updatedAt;
}
