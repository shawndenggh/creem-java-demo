package com.example.creemdemo;

import static org.springframework.http.MediaType.APPLICATION_JSON;

import com.example.creemdemo.config.CreemProperties;
import com.example.creemdemo.model.CreemCheckoutSession;
import com.example.creemdemo.model.CreemCheckoutSessionCreateParams;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.client.RestClient;
import org.springframework.web.servlet.view.RedirectView;

@Controller
public class CheckoutController {

    @Resource
    private CreemProperties creemProperties;

    @GetMapping("/session/{productId}")
    public RedirectView createCheckoutSession(@PathVariable("productId") String productId) {
        var session = createCheckoutSession(
            CreemCheckoutSessionCreateParams.builder()
                .productId(productId)
                .customer(
                    CreemCheckoutSessionCreateParams.Customer.builder()
                        .email("wrdnhdgdgui@gmail.com")
                        .build()
                )
                .successUrl("http://localhost:8888/home")
                .build()
        );
        return new RedirectView(session.getCheckoutUrl());
    }

    public CreemCheckoutSession createCheckoutSession(
        CreemCheckoutSessionCreateParams createParams) {
        RestClient restClient = ApiClient.create(creemProperties.getApiKey());
        return restClient.post()
            .uri("/checkouts")
            .contentType(APPLICATION_JSON)
            .body(createParams)
            .retrieve()
            .body(CreemCheckoutSession.class);
    }
}
