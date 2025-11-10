package com.example.creemdemo.model;

import java.util.List;
import java.util.Map;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Data
@Builder(toBuilder = true)
@AllArgsConstructor
@NoArgsConstructor
public class CreemCheckoutSessionCreateParams {

    private String requestId;
    private String productId;
    private Integer units;
    private String discountCode;
    private Customer customer;
    private List<CustomField> customField;
    private String successUrl;
    private Map<String, String> metadata;

    @Setter
    @Getter
    @Builder(toBuilder = true)
    public static class Customer {
        private String id;
        private String email;
    }

    @Setter
    @Getter
    public static class CustomField {
        private String type;
        private String key;
        private String label;
        private Boolean optional;
        private Text text;
    }

    @Setter
    @Getter
    public static class Text {
        private Integer maxLength;
        private Integer minLength;
    }
}
