package com.example.OrderTrackingSystem.entity;

import java.io.Serializable;

import jakarta.persistence.Embeddable;
import lombok.Data;


@Data
@Embeddable
public class OrderItemsId implements Serializable{

    private int productId;
    private int orderId;
    
}
