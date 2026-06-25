package com.example.OrderTrackingSystem.dto;

import java.time.LocalDate;
import java.util.List;

import com.example.OrderTrackingSystem.entity.OrderItems;

import lombok.Data;


@Data
public class OrderDetailDTO {

    private int orderId;

    private LocalDate orderDate;
    private char status;

    private LocalDate deliveryDate;
    private String customerName;
   
    private List<OrderItems> items;


}
