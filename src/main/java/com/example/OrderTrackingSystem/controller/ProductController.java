package com.example.OrderTrackingSystem.controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.OrderTrackingSystem.entity.OrderItems;
import com.example.OrderTrackingSystem.entity.Products;
import com.example.OrderTrackingSystem.service.OrderItemService;
import com.example.OrderTrackingSystem.service.ProductService;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;
    private final OrderItemService orderItemService;

    public ProductController(ProductService productService,
                             OrderItemService orderItemService) {

        this.productService = productService;
        this.orderItemService = orderItemService;
    }

    @GetMapping
    public Page<Products> getAllProducts(
            @RequestParam int page,
            @RequestParam int size) {

        return productService.getAllProducts(page, size);
    }

    @GetMapping("/search")
    public List<Products> searchProducts(
            @RequestParam String productName) {

        return productService.searchProductsByName(productName);
    }

    @GetMapping("/{productId}/orders")
    public List<OrderItems> getOrderItemsByProduct(
            @PathVariable int productId) {

        return orderItemService.getOrderItemsByProductId(productId);
    }
}