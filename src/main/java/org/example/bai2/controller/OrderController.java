package org.example.bai2.controller;

import lombok.RequiredArgsConstructor;
import org.example.bai2.dto.CreateOrderRequest;
import org.example.bai2.entity.Order;
import org.example.bai2.service.OrderService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    public Order createOrder(
            @RequestBody CreateOrderRequest request) {

        return orderService.createOrder(request);
    }
}