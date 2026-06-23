package com.example.OrderTrackingSystem.dto;

import java.time.LocalDate;

import lombok.Data;


@Data
public class OrderItemForProductDTO {

    private String productName;
    private String customerName;
    private double qty;
    private double price;
    private LocalDate orderDate;

    
}
