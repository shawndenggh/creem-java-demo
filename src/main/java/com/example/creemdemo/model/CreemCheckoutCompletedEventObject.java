package com.example.creemdemo.model;

import java.util.List;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Data
@EqualsAndHashCode(callSuper = true)
@ToString
public class CreemCheckoutCompletedEventObject extends CreemEventObject {
    private CreemOrder order;
    private CreemProduct product;
    private CreemCustomer customer;
    private CreemSubscription<String, String> subscription;
    private List<CreemCheckoutSession.CustomField> customFields;
    private CreemCheckoutSession.Metadata metadata;
    private Integer units;
    private String successUrl;
}
