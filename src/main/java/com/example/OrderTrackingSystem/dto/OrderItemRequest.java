package com.example.OrderTrackingSystem.dto;


import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class OrderItemRequest {

    @NotNull
    private Integer productId;

    @NotNull(message="qty is required")
    @Min(value=1,message="Qty should atleast be 1")
    private Integer qty;


   
}
