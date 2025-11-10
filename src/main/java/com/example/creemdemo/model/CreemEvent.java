package com.example.creemdemo.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import lombok.Data;

@Data
public class CreemEvent {

    private String id;

    @JsonProperty("eventType")
    private String eventType;

    private long createdAt;

    @JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.EXTERNAL_PROPERTY, property = "eventType")
    @JsonSubTypes({
        @JsonSubTypes.Type(value = CreemCheckoutCompletedEventObject.class, name = "checkout.completed"),
        @JsonSubTypes.Type(value = CreemSubscriptionEventObject.class, name = "subscription.active"),
        @JsonSubTypes.Type(value = CreemSubscriptionEventObject.class, name = "subscription.paid"),
        @JsonSubTypes.Type(value = CreemSubscriptionEventObject.class, name = "subscription.canceled"),
        @JsonSubTypes.Type(value = CreemSubscriptionEventObject.class, name = "subscription.expired"),
        @JsonSubTypes.Type(value = CreemSubscriptionEventObject.class, name = "subscription.update"),
        @JsonSubTypes.Type(value = CreemSubscriptionEventObject.class, name = "subscription.paused"),
//        @JsonSubTypes.Type(value = CreemSubscriptionEventObject.class, name = "subscription.trialing")
    })
    private CreemEventObject object;
}
