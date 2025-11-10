package com.example.creemdemo.model;


import lombok.Builder;
import lombok.Data;

@Data
@Builder(toBuilder = true)
public class CreemCreateCustomerBillingParams {

    private String customerId;
}
