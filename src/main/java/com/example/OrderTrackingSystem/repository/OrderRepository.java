package com.example.OrderTrackingSystem.repository;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.OrderTrackingSystem.entity.Orders;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.time.*;



public interface OrderRepository extends JpaRepository<Orders,Integer>
{

   @Query("select o from Orders o where o.customer.customerId=:customerId")
   List<Orders> getOrdersByCustomerId(@Param("customerId")int customerId);

   @Query("select o from Orders o where o.orderDate>:orderDate")
   List<Orders> getOrdersAfterDate(@Param("orderDate") LocalDate orderDate);

   @Query("select o from Orders o where o.status=:status")
    List<Orders> getOrderByStatus(@Param("status") char status);


    
}
