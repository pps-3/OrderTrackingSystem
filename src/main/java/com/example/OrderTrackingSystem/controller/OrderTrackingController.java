// package com.example.OrderTrackingSystem.controller;

// import java.time.LocalDate;
// import java.util.List;

// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.data.domain.Page;
// import org.springframework.format.annotation.DateTimeFormat;
// import org.springframework.web.bind.annotation.GetMapping;
// import org.springframework.web.bind.annotation.PathVariable;
// import org.springframework.web.bind.annotation.PostMapping;
// import org.springframework.web.bind.annotation.RequestBody;
// import org.springframework.web.bind.annotation.RequestMapping;
// import org.springframework.web.bind.annotation.RequestParam;
// import org.springframework.web.bind.annotation.RestController;

// import com.example.OrderTrackingSystem.dto.CreateOrderRequest;
// import com.example.OrderTrackingSystem.dto.CustomerDTO;
// import com.example.OrderTrackingSystem.dto.OrderDetailDTO;
// import com.example.OrderTrackingSystem.dto.OrderItemDetailDTO;
// import com.example.OrderTrackingSystem.dto.OrderItemForProductDTO;
// import com.example.OrderTrackingSystem.dto.OrderSummaryDTO;
// import com.example.OrderTrackingSystem.dto.ProductDTO;
// import com.example.OrderTrackingSystem.service.OrderTrackingService;

// @RestController
// @RequestMapping("/api")
// public class OrderTrackingController {

//     @Autowired
//     private OrderTrackingService orderTrackingService;

//     // 1. List all customers
//     @GetMapping("/customers")
//     public List<CustomerDTO> getAllCustomers() {
//         return orderTrackingService.getAllCustomers();
//     }

//     // 2. List products with pagination
//     @GetMapping("/products")
//     public Page<ProductDTO> getAllProducts(
//             @RequestParam int page,
//             @RequestParam int size) {

//         return orderTrackingService.getAllProducts(page, size);
//     }

//     // 3. List orders by customer id
//     @GetMapping("/orders/customer/{customerId}")
//     public List<OrderSummaryDTO> getOrdersByCustomerId(
//             @PathVariable int customerId) {

//         return orderTrackingService.getOrdersByCustomerId(customerId);
//     }

//     // 4. List orders after a given date
//     @GetMapping("/orders/date")
//     public List<OrderSummaryDTO> getOrdersAfterDate(
//             @RequestParam
//             @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
//             LocalDate orderDate) {

//         return orderTrackingService.getOrdersAfterDate(orderDate);
//     }

//     // 5. List orders by status
//     @GetMapping("/orders/status/{status}")
//     public List<OrderSummaryDTO> getOrdersByStatus(
//             @PathVariable char status) {

//         return orderTrackingService.getOrdersByStatus(status);
//     }

//     // 6. List order items in a given order
//     @GetMapping("/orders/{orderId}/items")
//     public List<OrderItemDetailDTO> getOrderItemsByOrderId(
//             @PathVariable int orderId) {

//         return orderTrackingService.getOrderItemsByOrderId(orderId);
//     }

//     // 7. Search products by name
//     @GetMapping("/products/search")
//     public List<ProductDTO> searchProductsByName(
//             @RequestParam String productName) {

//         return orderTrackingService.searchProductsByName(productName);
//     }

//     // 8. List order items for a given product
//     @GetMapping("/products/{productId}/orders")
//     public List<OrderItemForProductDTO> getOrderItemsByProductId(
//             @PathVariable int productId) {

//         return orderTrackingService.getOrderItemsByProductId(productId);
//     }

//     // 9. Get complete order details
//     @GetMapping("/orders/{orderId}")
//     public OrderDetailDTO getOrderDetails(
//             @PathVariable int orderId) {

//         return orderTrackingService.getOrderDetails(orderId);
//     }

//     // 10. Create a new order
//     @PostMapping("/orders")
//     public OrderDetailDTO createOrder(
//             @RequestBody CreateOrderRequest request) {

//         return orderTrackingService.createOrder(request);
//     }
// }