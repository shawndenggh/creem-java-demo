package com.example.creemdemo;

import com.example.creemdemo.config.CreemProperties;
import com.example.creemdemo.model.CreemCreateCustomerBillingParams;
import com.example.creemdemo.model.CreemCustomer;
import com.example.creemdemo.model.CreemCustomerBilling;
import com.example.creemdemo.model.CreemProduct;
import com.fasterxml.jackson.core.JsonProcessingException;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.client.RestClient;
import org.springframework.web.servlet.view.RedirectView;

@Controller
public class EntryController {

    @Resource
    private CreemProperties creemProperties;

    @GetMapping("/home")
    @ResponseBody
    public String home() {
        return "Hi, Welcome to Home!";
    }

    @GetMapping("/product/{id}")
    @ResponseBody
    public CreemProduct getProduct(@PathVariable("id") String id) {
        RestClient restClient = ApiClient.create(creemProperties.getApiKey());
        return restClient.get()
            .uri(String.format("/products?product_id=%s", id))
            .retrieve()
            .body(CreemProduct.class);
    }

    @GetMapping("/customer/{id}")
    @ResponseBody
    public CreemCustomer getCustomer(@PathVariable("id") String id) {
        RestClient restClient = ApiClient.create(creemProperties.getApiKey());
        return restClient.get()
            .uri(String.format("/customers?customer_id=%s", id))
            .retrieve()
            .body(CreemCustomer.class);
    }

    @GetMapping("/customers")
    @ResponseBody
    public CreemCustomer getCustomerByEmail() throws JsonProcessingException {
        RestClient restClient = ApiClient.create(creemProperties.getApiKey());
        String email = "wrdnhdgdgui@gmail.com";
        return restClient.get()
            .uri(String.format("/customers?email=%s", email))
            .retrieve()
            .body(CreemCustomer.class);
    }

    @GetMapping("/portal/{id}")
    public RedirectView createCustomerPortal(@PathVariable("id") String id) {
        RestClient restClient = ApiClient.create(creemProperties.getApiKey());
        var customerBilling = restClient.post()
            .uri("/customers/billing")
            .body(CreemCreateCustomerBillingParams.builder().customerId(id).build())
            .retrieve()
            .body(CreemCustomerBilling.class);
        assert customerBilling != null;
        return new RedirectView(customerBilling.getCustomerPortalLink());
    }

}
