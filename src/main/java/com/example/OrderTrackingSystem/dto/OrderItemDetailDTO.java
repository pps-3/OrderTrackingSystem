package com.example.OrderTrackingSystem.dto;

import java.time.*;
import lombok.*;

@Data
public class OrderItemDetailDTO {

    private String productName;
    private double qty;
    private double price;
    
}
