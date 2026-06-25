package com.example.OrderTrackingSystem.controller;

import java.time.LocalDate;
import java.util.List;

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
import com.example.OrderTrackingSystem.entity.OrderItems;
import com.example.OrderTrackingSystem.entity.Orders;
import com.example.OrderTrackingSystem.service.OrderItemService;
import com.example.OrderTrackingSystem.service.OrderService;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;
    private final OrderItemService orderItemService;

    public OrderController(OrderService orderService,
                           OrderItemService orderItemService) {

        this.orderService = orderService;
        this.orderItemService = orderItemService;
    }

    @GetMapping("/customer/{customerId}")
    public List<Orders> getOrdersByCustomerId(
            @PathVariable int customerId) {

        return orderService.getOrdersByCustomerId(customerId);
    }

    @GetMapping("/date")
    public List<Orders> getOrdersAfterDate(
            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate orderDate) {

        return orderService.getOrdersAfterDate(orderDate);
    }

    @GetMapping("/status/{status}")
    public List<Orders> getOrdersByStatus(
            @PathVariable char status) {

        return orderService.getOrdersByStatus(status);
    }

    @GetMapping("/{orderId}/items")
    public List<OrderItems> getOrderItems(
            @PathVariable int orderId) {

        return orderItemService.getOrderItemsByOrderId(orderId);
    }

    @GetMapping("/{orderId}")
    public OrderDetailDTO getOrderDetails(
            @PathVariable int orderId) {

        return orderService.getOrderDetails(orderId);
    }

    @PostMapping
    public OrderDetailDTO createOrder(
            @RequestBody CreateOrderRequest request) {

        return orderService.createOrder(request);
    }
}   