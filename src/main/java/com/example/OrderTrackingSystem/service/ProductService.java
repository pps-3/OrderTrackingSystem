package com.example.OrderTrackingSystem.service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.example.OrderTrackingSystem.entity.Products;


public interface ProductService {

    Page<Products> getAllProducts(int page, int size);

    List<Products> searchProductsByName(String productName);

}
    

