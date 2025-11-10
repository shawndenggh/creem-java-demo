package com.example.creemdemo.model;

import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.List;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Data
public class CreemCheckoutSession {

    private String id;
    /**
     * test, prod, sandbox
     */
    private String mode;
    private String object;
    /**
     * pending, processing, completed
     */
    private String status;
    private String requestId;
    private String product;
    private Integer units;
    private CreemOrder order;
    private String subscription;
    private String customer;
    private List<CustomField> customFields;
    private String checkoutUrl;
    private String successUrl;
    private List<Feature> feature;
    private Metadata metadata;

    // --- Nested Classes ---
    @Getter
    @Setter
    public static class CustomField {
        private String type;
        private String key;
        private String label;
        private Boolean optional;
        private Text text;

        // getters and setters
    }

    @NoArgsConstructor
    public static class Metadata extends HashMap<String, String> {
    }

    @Getter
    @Setter
    public static class Text {
        private Integer maxLength;
        private Integer minLength;

        // getters and setters
    }

    @Getter
    @Setter
    public static class Feature {
        private License license;

        // getters and setters
    }

    @Getter
    @Setter
    public static class License {
        private String id;
        private String mode;
        private String object;
        private String status;
        private String key;
        private Integer activation;
        private Integer activationLimit;
        private OffsetDateTime expiresAt;
        private OffsetDateTime createdAt;
        private Instance instance;

        // getters and setters
    }

    @Getter
    @Setter
    public static class Instance {
        private String id;
        private String mode;
        private String object;
        private String name;
        private String status;
        private OffsetDateTime createdAt;

        // getters and setters
    }
}
