    // package com.example.OrderTrackingSystem.service;

    // import java.time.LocalDate;
    // import java.util.List;

    // import org.springframework.data.domain.Page;

    // import com.example.OrderTrackingSystem.dto.CreateOrderRequest;
    // import com.example.OrderTrackingSystem.dto.CustomerDTO;
    // import com.example.OrderTrackingSystem.dto.OrderDetailDTO;
    // import com.example.OrderTrackingSystem.dto.OrderItemDetailDTO;
    // import com.example.OrderTrackingSystem.dto.OrderItemForProductDTO;
    // import com.example.OrderTrackingSystem.dto.OrderSummaryDTO;
    // import com.example.OrderTrackingSystem.dto.ProductDTO;

    // public interface OrderTrackingService {

    //     // List all customers
    //     List<CustomerDTO> getAllCustomers();

    //     // List products with pagination
    //     Page<ProductDTO> getAllProducts(int page, int size);

    //     // List orders by customer id
    //     List<OrderSummaryDTO> getOrdersByCustomerId(int customerId);

    //     // List orders after a given date
    //     List<OrderSummaryDTO> getOrdersAfterDate(LocalDate orderDate);

    //     // List orders by status
    //     List<OrderSummaryDTO> getOrdersByStatus(char status);

    //     // List order items in a given order
    //     List<OrderItemDetailDTO> getOrderItemsByOrderId(int orderId);

    //     // Search products by name
    //     List<ProductDTO> searchProductsByName(String productName);

    //     // List order items for a given product
    //     List<OrderItemForProductDTO> getOrderItemsByProductId(int productId);


    //     // Get complete order details
    //     OrderDetailDTO getOrderDetails(int orderId);

    //     // Create a new order
    //     OrderDetailDTO createOrder(CreateOrderRequest request);
    // }