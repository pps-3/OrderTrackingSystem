package com.example.OrderTrackingSystem.service;

import java.util.List;

import com.example.OrderTrackingSystem.entity.OrderItems;


public interface OrderItemService {

            
    List<OrderItems> getOrderItemsByOrderId(int orderId);

    List<OrderItems> getOrderItemsByProductId(int productId);
    
}
