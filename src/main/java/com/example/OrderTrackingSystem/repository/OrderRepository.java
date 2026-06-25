package com.example.OrderTrackingSystem.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.OrderTrackingSystem.entity.Orders;

public interface OrderRepository extends JpaRepository<Orders, Integer> {

    // Get orders by customer id
    List<Orders> findByCustomerCustomerId(int customerId);

    // Get orders after a given date
    List<Orders> findByOrderDateAfter(LocalDate orderDate);

    // Get orders by status
    List<Orders> findByStatus(char status);

}