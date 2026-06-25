package com.example.OrderTrackingSystem.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import lombok.Data;

@Data
@Entity
public class OrderItems {

    @EmbeddedId
    private OrderItemsId id=new OrderItemsId();

    @ManyToOne
    @MapsId("productId")
    @JoinColumn(name="product_id")
    private Products product;

    @ManyToOne
    @MapsId("orderId")
    @JoinColumn(name = "order_id")
    @JsonIgnore
    private Orders order;

    private double qty;
    private double price;


}
