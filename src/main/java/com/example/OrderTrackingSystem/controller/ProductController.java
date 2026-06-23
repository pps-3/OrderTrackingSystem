package com.example.OrderTrackingSystem.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.OrderTrackingSystem.dto.OrderItemForProductDTO;
import com.example.OrderTrackingSystem.dto.ProductDTO;
import com.example.OrderTrackingSystem.service.OrderTrackingService;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    @Autowired
    private OrderTrackingService service;

    @GetMapping
    public Page<ProductDTO> getAllProducts(
            @RequestParam int page,
            @RequestParam int size) {

        return service.getAllProducts(page, size);
    }

    @GetMapping("/search")
    public List<ProductDTO> searchProducts(
            @RequestParam String productName) {

        return service.searchProductsByName(productName);
    }

    @GetMapping("/{productId}/orders")
    public List<OrderItemForProductDTO> getOrderItemsByProduct(
            @PathVariable int productId) {

        return service.getOrderItemsByProductId(productId);
    }
}