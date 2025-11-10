package com.example.creemdemo.model;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Map;
import lombok.Data;

@Data
public class CreemSubscription<P, C> {
    private String id;
    private String mode;
    private String object;
    private P product;
    private C customer;
    private List<CreemSubscriptionItem> items;
    private String collectionMethod;
    private String status;
    private String lastTransactionId;
    private CreemTransaction lastTransaction;
    private OffsetDateTime lastTransactionDate;
    private OffsetDateTime nextTransactionDate;
    private OffsetDateTime currentPeriodStartDate;
    private OffsetDateTime currentPeriodEndDate;
    private OffsetDateTime canceledAt;
    private OffsetDateTime createdAt;
    private OffsetDateTime updatedAt;
    private Map<String, String> metadata;
}
