package com.example.OrderTrackingSystem.service;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.example.OrderTrackingSystem.entity.Products;
import com.example.OrderTrackingSystem.repository.ProductRepository;

@Service
public class ProductServiceImpl implements ProductService
{
    private final ProductRepository productRepository;

    public ProductServiceImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public Page<Products> getAllProducts(int page, int size) {

        return productRepository.findAll(PageRequest.of(page, size));

    }

    @Override
    public List<Products> searchProductsByName(String productName) {

        return productRepository.findByProductNameContainingIgnoreCase(productName);

    }
}