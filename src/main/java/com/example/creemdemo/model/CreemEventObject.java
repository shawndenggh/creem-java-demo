package com.example.creemdemo.model;

import lombok.Data;

@Data
public abstract class CreemEventObject {
    private String id;
    private String object;
    private String requestId;
    private String mode;
    private String status;
}
