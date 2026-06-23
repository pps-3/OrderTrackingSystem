package com.example.OrderTrackingSystem.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.OrderTrackingSystem.entity.OrderItems;
import com.example.OrderTrackingSystem.entity.OrderItemsId;



public interface OrderItemRepository extends JpaRepository<OrderItems,OrderItemsId>
{

    @Query("select oi from OrderItems oi where oi.order.orderId=:orderId")
    List<OrderItems> getItemsByOrderId(@Param("orderId") int orderId);

    @Query("select oi from OrderItems oi where oi.product.productId=:productId")
    List<OrderItems> getItemsByProductId(@Param("productId") int productId);

}