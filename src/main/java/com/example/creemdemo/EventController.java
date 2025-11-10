package com.example.creemdemo;

import com.example.creemdemo.config.CreemProperties;
import com.example.creemdemo.model.CreemCheckoutCompletedEventObject;
import com.example.creemdemo.model.CreemEvent;
import com.example.creemdemo.model.CreemEventObject;
import com.example.creemdemo.model.CreemSubscriptionEventObject;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.util.StreamUtils;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EventController {

    @Resource
    private CreemProperties creemProperties;

    private static final String STRIPE_SIGNATURE_HEADER = "creem-signature";
    private static final String HMAC_SHA256 = "HmacSHA256";

    @GetMapping("/hello")
    public String hello() {
        return "Hello, World!";
    }

    @PostMapping(path = "/creem/event")
    public String retrieveStripeEvent(@RequestHeader HttpHeaders headers,
                                      HttpServletRequest request, HttpServletResponse response)
        throws Exception {
        String payload;
        try {
            payload = StreamUtils.copyToString(request.getInputStream(), StandardCharsets.UTF_8);
        } catch (IOException e) {
            response.setStatus(HttpStatus.BAD_REQUEST.value());
            return "read payload error";
        }
        System.out.println("=======>");
        System.out.println("Payload: " + payload);
        String signature = headers.getFirst(STRIPE_SIGNATURE_HEADER);
        if (!StringUtils.hasText(signature)) {
            response.setStatus(HttpStatus.BAD_REQUEST.value());
            return "Signature not exist";
        }
        CreemEvent event = this.parseEvent(payload, signature);
        if (event == null) {
            return "unknow event type";
        }
        System.out.println("Event: " + event);
        // handle switch case event
        return "";
    }

    private CreemEvent parseEvent(String payload, String headerSignature) throws Exception {
        var verifySignature = verifySignature(payload, headerSignature);
        if (!verifySignature) {
            throw new Exception("Verify creem event signature fail");
        }
        ObjectMapper mapper = new ObjectMapper();
        mapper.findAndRegisterModules();
        mapper.setPropertyNamingStrategy(PropertyNamingStrategies.SNAKE_CASE);
//        mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
        mapper.configure(DeserializationFeature.FAIL_ON_INVALID_SUBTYPE, false);
        CreemEvent event = mapper.readValue(payload, CreemEvent.class);
        CreemEventObject object = event.getObject();
        System.out.println("Event Type: " + event.getEventType());
        System.out.println("Event to JSON: " + JsonUtil.toJson(event));
        switch (event.getEventType()) {
            case "checkout.completed": {
                var eventObject = (CreemCheckoutCompletedEventObject) object;
                System.out.println("Checkout.completed: " + eventObject);
                System.out.println("event status: " + eventObject.getStatus());
                break;
            }
            case "subscription.trialing": {
                var eventObject = (CreemSubscriptionEventObject) object;
                System.out.println("Subscription.trialing: " + eventObject);
                System.out.println("event status: " + eventObject.getStatus());
                break;
            }
            case "subscription.paid": {
                var eventObject = (CreemSubscriptionEventObject) object;
                System.out.println("Subscription.paid: " + eventObject);
                System.out.println("event status: " + eventObject.getStatus());
                break;
            }
            case "subscription.active": {
                var eventObject = (CreemSubscriptionEventObject) object;
                System.out.println("Subscription.active: " + eventObject);
                System.out.println("event status: " + eventObject.getStatus());
                break;
            }
            case "subscription.paused": {
                var eventObject = (CreemSubscriptionEventObject) object;
                System.out.println("Subscription.paused: " + eventObject);
                System.out.println("event status: " + eventObject.getStatus());
                break;
            }
            case "subscription.expired": {
                var eventObject = (CreemSubscriptionEventObject) object;
                System.out.println("Subscription.expired: " + eventObject);
                System.out.println("event status: " + eventObject.getStatus());
                break;
            }
            case "subscription.canceled": {
                var eventObject = (CreemSubscriptionEventObject) object;
                System.out.println("Subscription.canceled: " + eventObject);
                System.out.println("event status: " + eventObject.getStatus());
                break;
            }
            case "subscription.update": {
                var eventObject = (CreemSubscriptionEventObject) object;
                System.out.println("Subscription.update: " + eventObject);
                System.out.println("event status: " + eventObject.getStatus());
                break;
            }
            default:
                System.out.println("Unknown event type: " + event.getEventType());
        }
        return null;
    }

    private boolean verifySignature(String payload, String headerSignature) {
        try {
            Mac mac = Mac.getInstance(HMAC_SHA256);
            SecretKeySpec secretKey =
                new SecretKeySpec(
                    creemProperties.getSignatureSecret().getBytes(StandardCharsets.UTF_8),
                    HMAC_SHA256);
            mac.init(secretKey);

            byte[] computedHash = mac.doFinal(payload.getBytes(StandardCharsets.UTF_8));

            String computedSignature = bytesToHex(computedHash);

            return computedSignature.equalsIgnoreCase(headerSignature);

        } catch (Exception e) {
            return false;
        }
    }

    private static String bytesToHex(byte[] bytes) {
        StringBuilder sb = new StringBuilder(bytes.length * 2);
        for (byte b : bytes) {
            sb.append(String.format("%02x", b & 0xff));
        }
        return sb.toString();
    }
}
