package com.example.creemdemo.model;

import java.time.OffsetDateTime;
import java.util.List;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Data
@EqualsAndHashCode(callSuper = true)
@ToString
public class CreemSubscriptionEventObject extends CreemEventObject {

    private CreemProduct product;
    private CreemCustomer customer;
    private List<CreemSubscriptionItem> items;

    private String collectionMethod;
    private String lastTransactionId;
    private CreemTransaction lastTransaction;
    private OffsetDateTime lastTransactionDate;
    private OffsetDateTime nextTransactionDate;
    private OffsetDateTime currentPeriodStartDate;
    private OffsetDateTime currentPeriodEndDate;
    private String canceledAt;
    private String createdAt;
    private String updatedAt;
}
