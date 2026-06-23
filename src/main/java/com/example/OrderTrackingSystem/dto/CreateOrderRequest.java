package com.example.OrderTrackingSystem.dto;

import java.util.List;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;





@Data
public class CreateOrderRequest {

    @NotNull
    private Integer customerId;

    @NotEmpty(message="items list cannot be empty")
    @Valid
    private List<OrderItemRequest> items;

    
}
