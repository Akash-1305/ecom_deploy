package com.mtd.ecommerce_app.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class homecontroller {

    @GetMapping("/")
    public String home() {
        return "✅ E-Commerce App is running! Try: " +
               "<br> /products/all" +
               "<br> /orders/allDetails" +
               "<br> /user/getAll";
    }
}
