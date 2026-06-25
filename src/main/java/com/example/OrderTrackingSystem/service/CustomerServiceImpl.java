package com.example.OrderTrackingSystem.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.OrderTrackingSystem.entity.Customer;
import com.example.OrderTrackingSystem.repository.CustomerRepository;

@Service
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerServiceImpl(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @Override
    public List<Customer> getAllCustomers() {

        return customerRepository.findAll();

    }
}