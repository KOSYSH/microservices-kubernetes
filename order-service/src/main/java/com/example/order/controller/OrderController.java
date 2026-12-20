package com.example.order.controller;

import com.example.order.model.Order;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;
import java.util.*;

@RestController
@RequestMapping({"/api/orders", "/orders"})
public class OrderController {

    private final RestTemplate restTemplate;
    private static final Map<Long, Order> orders = new HashMap<>();
    private static long idCounter = 1;

    @Value("${USER_SERVICE_URL}")
    private String userServiceUrl;

    @Value("${PRODUCT_SERVICE_URL}")
    private String productServiceUrl;

    public OrderController(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @GetMapping
    public List<Order> getAllOrders() {
        return new ArrayList<>(orders.values());
    }

    @PostMapping
    public Order createOrder(@RequestBody Order order) {
        // 1. Vérifier l'utilisateur
        try {
            restTemplate.getForObject(userServiceUrl + "/api/users/" + order.getUserId(), Object.class);
        } catch (Exception e) {
            throw new RuntimeException("User not found or service unavailable");
        }

        // 2. Vérifier le produit
        try {
            restTemplate.getForObject(productServiceUrl + "/api/products/" + order.getProductId(), Object.class);
        } catch (Exception e) {
            throw new RuntimeException("Product not found or service unavailable");
        }

        // 3. Créer la commande
        order.setId(idCounter++);
        order.setCreatedAt(java.time.LocalDateTime.now());
        orders.put(order.getId(), order);
        return order;
    }
}
