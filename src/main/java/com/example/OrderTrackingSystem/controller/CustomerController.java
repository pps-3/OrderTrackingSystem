package com.example.OrderTrackingSystem.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.OrderTrackingSystem.dto.CustomerDTO;
import com.example.OrderTrackingSystem.service.OrderTrackingService;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    @Autowired
    private OrderTrackingService service;

    @GetMapping
    public List<CustomerDTO> getAllCustomers() {
        return service.getAllCustomers();
    }
}