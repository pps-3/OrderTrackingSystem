package com.example.OrderTrackingSystem.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.OrderTrackingSystem.dto.CreateOrderRequest;
import com.example.OrderTrackingSystem.dto.OrderDetailDTO;
import com.example.OrderTrackingSystem.dto.OrderItemRequest;
import com.example.OrderTrackingSystem.entity.Customer;
import com.example.OrderTrackingSystem.entity.OrderItems;
import com.example.OrderTrackingSystem.entity.OrderItemsId;
import com.example.OrderTrackingSystem.entity.Orders;
import com.example.OrderTrackingSystem.entity.Products;
import com.example.OrderTrackingSystem.repository.CustomerRepository;
import com.example.OrderTrackingSystem.repository.OrderItemRepository;
import com.example.OrderTrackingSystem.repository.OrderRepository;
import com.example.OrderTrackingSystem.repository.ProductRepository;

@Service
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final CustomerRepository customerRepository;
    private final ProductRepository productRepository;
    private final OrderItemRepository orderItemRepository;

    public OrderServiceImpl(OrderRepository orderRepository,
                            CustomerRepository customerRepository,
                            ProductRepository productRepository,
                            OrderItemRepository orderItemRepository) {

        this.orderRepository = orderRepository;
        this.customerRepository = customerRepository;
        this.productRepository = productRepository;
        this.orderItemRepository = orderItemRepository;
    }

    @Override
    public List<Orders> getOrdersByCustomerId(int customerId) {

        return orderRepository.findByCustomerCustomerId(customerId);

    }

    @Override
    public List<Orders> getOrdersAfterDate(LocalDate orderDate) {

        return orderRepository.findByOrderDateAfter(orderDate);

    }

    @Override
    public List<Orders> getOrdersByStatus(char status) {

        return orderRepository.findByStatus(status);

    }

    @Override
    public OrderDetailDTO getOrderDetails(int orderId) {

        Orders order = orderRepository.findById(orderId).orElse(null);

        if (order == null) {
            return null;
        }

        OrderDetailDTO dto = new OrderDetailDTO();

        dto.setOrderId(order.getOrderId());
        dto.setOrderDate(order.getOrderDate());
        dto.setDeliveryDate(order.getDeliveryDate());
        dto.setStatus(order.getStatus());
        dto.setCustomerName(order.getCustomer().getCustomerName());

        dto.setItems(
        orderItemRepository.findByOrderOrderId(orderId)
);

        return dto;

    }

    @Override
    public OrderDetailDTO createOrder(CreateOrderRequest request) {

        Customer customer = customerRepository
                .findById(request.getCustomerId())
                .orElse(null);

        if (customer == null) {

            return null;

        }

        Orders order = new Orders();

        order.setCustomer(customer);
        order.setOrderDate(LocalDate.now());
        order.setDeliveryDate(LocalDate.now().plusDays(3));
        order.setStatus('n');

        Orders savedOrder = orderRepository.save(order);

        for (OrderItemRequest item : request.getItems()) {

            Products product = productRepository
                    .findById(item.getProductId())
                    .orElse(null);

            if (product == null) {

                continue;

            }

            OrderItems orderItem = new OrderItems();

            OrderItemsId id = new OrderItemsId();

            id.setOrderId(savedOrder.getOrderId());
            id.setProductId(product.getProductId());

            orderItem.setId(id);
            orderItem.setOrder(savedOrder);
            orderItem.setProduct(product);
            orderItem.setQty(item.getQty());
            orderItem.setPrice(product.getPrice());

            orderItemRepository.save(orderItem);

        }

        return getOrderDetails(savedOrder.getOrderId());

    }

}