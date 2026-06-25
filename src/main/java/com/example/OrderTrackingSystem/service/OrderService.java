package com.example.OrderTrackingSystem.service;

import java.time.LocalDate;
import java.util.List;

import com.example.OrderTrackingSystem.dto.CreateOrderRequest;
import com.example.OrderTrackingSystem.dto.OrderDetailDTO;
import com.example.OrderTrackingSystem.entity.Orders;

public interface OrderService {

    List<Orders> getOrdersByCustomerId(int customerId);

    List<Orders> getOrdersAfterDate(LocalDate orderDate);

    List<Orders> getOrdersByStatus(char status);

    OrderDetailDTO getOrderDetails(int orderId);

    OrderDetailDTO createOrder(CreateOrderRequest request);

}