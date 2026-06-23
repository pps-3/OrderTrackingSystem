package com.example.OrderTrackingSystem.dto;

import java.time.LocalDate;

import lombok.Data;



@Data
public class OrderSummaryDTO {

    private int orderId;
    private LocalDate orderDate;
    private LocalDate deliveryDate;
    private char status;

    
}
