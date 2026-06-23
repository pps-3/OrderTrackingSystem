package com.example.OrderTrackingSystem.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.OrderTrackingSystem.entity.Products;

@Repository
public interface ProductRepository extends JpaRepository<Products, Integer> {

    // "List of Products having matching name
    @Query("select p from Products p where p.productName like %:productName%")
    List<Products> searchByName(@Param("productName") String productName);

    @Query("select p from Products p")
    Page<Products> getAllProducts(Pageable pageable);


}