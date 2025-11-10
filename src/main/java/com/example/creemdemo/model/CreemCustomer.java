package com.example.creemdemo.model;

import lombok.Data;

@Data
public class CreemCustomer {
    private String id;
    private String object;
    private String email;
    private String name;
    private String country;
    private String createdAt;
    private String updatedAt;
    private String mode;
    // Getters/Setters...
}
