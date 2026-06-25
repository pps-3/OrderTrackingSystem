package com.example.OrderTrackingSystem.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.OrderTrackingSystem.entity.OrderItems;
import com.example.OrderTrackingSystem.repository.OrderItemRepository;

@Service
public class OrderItemServiceImpl implements OrderItemService {

    private final OrderItemRepository orderItemRepository;

    public OrderItemServiceImpl(OrderItemRepository orderItemRepository) {
        this.orderItemRepository = orderItemRepository;
    }

    @Override
    public List<OrderItems> getOrderItemsByOrderId(int orderId) {

        return orderItemRepository.findByOrderOrderId(orderId);

    }

    @Override
    public List<OrderItems> getOrderItemsByProductId(int productId) {

        return orderItemRepository.findByProductProductId(productId);

    }

}