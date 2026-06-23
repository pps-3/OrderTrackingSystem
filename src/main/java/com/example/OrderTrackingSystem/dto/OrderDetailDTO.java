package com.example.OrderTrackingSystem.dto;

import java.util.List;
import java.time.*;

import lombok.Data;


@Data
public class OrderDetailDTO {

    private int orderId;

    private LocalDate orderDate;
    private char status;

    private LocalDate deliveryDate;
    private String customerName;
   
    private List<OrderItemDetailDTO> items;


}
