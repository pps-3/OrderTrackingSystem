package com.example.OrderTrackingSystem.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.OrderTrackingSystem.dto.CreateOrderRequest;
import com.example.OrderTrackingSystem.dto.OrderDetailDTO;
import com.example.OrderTrackingSystem.dto.OrderItemDetailDTO;
import com.example.OrderTrackingSystem.dto.OrderSummaryDTO;
import com.example.OrderTrackingSystem.service.OrderTrackingService;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    @Autowired
    private OrderTrackingService service;

    @GetMapping("/customer/{customerId}")
    public List<OrderSummaryDTO> getOrdersByCustomerId(
            @PathVariable int customerId) {

        return service.getOrdersByCustomerId(customerId);
    }

    @GetMapping("/date")
    public List<OrderSummaryDTO> getOrdersAfterDate(
            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate orderDate) {

        return service.getOrdersAfterDate(orderDate);
    }

    @GetMapping("/status/{status}")
    public List<OrderSummaryDTO> getOrdersByStatus(
            @PathVariable char status) {

        return service.getOrdersByStatus(status);
    }

    @GetMapping("/{orderId}/items")
    public List<OrderItemDetailDTO> getOrderItems(
            @PathVariable int orderId) {

        return service.getOrderItemsByOrderId(orderId);
    }

    @GetMapping("/{orderId}")
    public OrderDetailDTO getOrderDetails(
            @PathVariable int orderId) {

        return service.getOrderDetails(orderId);
    }

    @PostMapping
    public OrderDetailDTO createOrder(
            @RequestBody CreateOrderRequest request) {

        return service.createOrder(request);
    }
}