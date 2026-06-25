package com.example.OrderTrackingSystem.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.OrderTrackingSystem.entity.OrderItems;
import com.example.OrderTrackingSystem.entity.OrderItemsId;

public interface OrderItemRepository
        extends JpaRepository<OrderItems, OrderItemsId> {

    // Get all items of an order
    List<OrderItems> findByOrderOrderId(int orderId);

    // Get all order items of a product
    List<OrderItems> findByProductProductId(int productId);

}