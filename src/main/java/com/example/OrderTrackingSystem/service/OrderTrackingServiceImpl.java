// package com.example.OrderTrackingSystem.service;

// import java.time.LocalDate;
// import java.util.List;
// import java.util.stream.Collectors;

// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.data.domain.Page;
// import org.springframework.data.domain.PageRequest;
// import org.springframework.stereotype.Service;

// import com.example.OrderTrackingSystem.dto.CreateOrderRequest;
// import com.example.OrderTrackingSystem.dto.CustomerDTO;
// import com.example.OrderTrackingSystem.dto.OrderDetailDTO;
// import com.example.OrderTrackingSystem.dto.OrderItemDetailDTO;
// import com.example.OrderTrackingSystem.dto.OrderItemForProductDTO;
// import com.example.OrderTrackingSystem.dto.OrderItemRequest;
// import com.example.OrderTrackingSystem.dto.OrderSummaryDTO;
// import com.example.OrderTrackingSystem.dto.ProductDTO;
// import com.example.OrderTrackingSystem.entity.Customer;
// import com.example.OrderTrackingSystem.entity.OrderItems;
// import com.example.OrderTrackingSystem.entity.OrderItemsId;
// import com.example.OrderTrackingSystem.entity.Orders;
// import com.example.OrderTrackingSystem.entity.Products;
// import com.example.OrderTrackingSystem.repository.CustomerRepository;
// import com.example.OrderTrackingSystem.repository.OrderItemRepository;
// import com.example.OrderTrackingSystem.repository.OrderRepository;
// import com.example.OrderTrackingSystem.repository.ProductRepository;

// @Service
// public class OrderTrackingServiceImpl implements OrderTrackingService {

//     @Autowired
//     private CustomerRepository customerRepository;

//     @Autowired
//     private ProductRepository productRepository;

//     @Autowired
//     private OrderRepository orderRepository;

//     @Autowired
//     private OrderItemRepository orderItemRepository;

//     @Override
//     public List<CustomerDTO> getAllCustomers() {

//         return customerRepository.findAll()
//                 .stream()
//                 .map(customer -> {

//                     CustomerDTO dto = new CustomerDTO();

//                     dto.setCustomerId(customer.getCustomerId());
//                     dto.setCustomerName(customer.getCustomerName());
//                     dto.setEmail(customer.getEmail());
//                     dto.setMobileNo(customer.getMobileNo());

//                     return dto;
//                 })
//                 .toList();
//     }



//     @Override
//     public Page<ProductDTO> getAllProducts(int page, int size) {

//     Page<Products> products =
//             productRepository.getAllProducts(
//                     PageRequest.of(page, size));

//                 return products.map(product -> {

//                     ProductDTO dto = new ProductDTO();

//                     dto.setProductId(product.getProductId());
//                     dto.setProductName(product.getProductName());
//                     dto.setDescription(product.getDescription());
//                     dto.setPrice(product.getPrice());

//                      return dto;
//                 });
//     }


//         @Override
//         public List<ProductDTO> searchProductsByName(String productName) {

//         return productRepository.searchByName(productName)
//                 .stream()
//                 .map(product -> {

//                     ProductDTO dto = new ProductDTO();

//                     dto.setProductId(product.getProductId());
//                     dto.setProductName(product.getProductName());
//                     dto.setDescription(product.getDescription());
//                     dto.setPrice(product.getPrice());

//                     return dto;
//                 })
//                 .collect(Collectors.toList());
//     }


//     @Override
//     public List<OrderSummaryDTO> getOrdersByCustomerId(int customerId) {

//     return orderRepository.getOrdersByCustomerId(customerId)
//             .stream()
//             .map(order -> {

//                 OrderSummaryDTO dto = new OrderSummaryDTO();

//                 dto.setOrderId(order.getOrderId());
//                 dto.setOrderDate(order.getOrderDate());
//                 dto.setDeliveryDate(order.getDeliveryDate());
//                 dto.setStatus(order.getStatus());

//                 return dto;
//             })
            
//             .collect(Collectors.toList());
// }


//     @Override
//     public List<OrderSummaryDTO> getOrdersAfterDate(LocalDate orderDate) {

//     return orderRepository.getOrdersAfterDate(orderDate)
//             .stream()
//             .map(order -> {

//                 OrderSummaryDTO dto = new OrderSummaryDTO();

//                 dto.setOrderId(order.getOrderId());
//                 dto.setOrderDate(order.getOrderDate());
//                 dto.setDeliveryDate(order.getDeliveryDate());
//                 dto.setStatus(order.getStatus());

//                 return dto;
//             })
//             .collect(Collectors.toList());
// }

//     @Override
//     public OrderDetailDTO getOrderDetails(int orderId) {

//     Orders order = orderRepository.findById(orderId).orElse(null);

//     if (order == null) {
//         return null;
//     }

//     OrderDetailDTO dto = new OrderDetailDTO();

//     dto.setOrderId(order.getOrderId());
//     dto.setOrderDate(order.getOrderDate());
//     dto.setStatus(order.getStatus());
//     dto.setDeliveryDate(order.getDeliveryDate());
//     dto.setCustomerName(order.getCustomer().getCustomerName());

//     List<OrderItemDetailDTO> items =
//             orderItemRepository.getItemsByOrderId(orderId)
//             .stream()
//             .map(item -> {

//                 OrderItemDetailDTO itemDto = new OrderItemDetailDTO();

//                 itemDto.setProductName(item.getProduct().getProductName());
//                 itemDto.setQty(item.getQty());
//                 itemDto.setPrice(item.getPrice());

//                 return itemDto;

//             })
//             .collect(Collectors.toList());

//     dto.setItems(items);

//     return dto;
// }


// @Override
// public OrderDetailDTO createOrder(CreateOrderRequest request) {

//     Customer customer =
//             customerRepository.findById(request.getCustomerId())
//             .orElse(null);

//     if (customer == null) {
//         return null;
//     }

//     Orders order = new Orders();

//     order.setCustomer(customer);
//     order.setOrderDate(LocalDate.now());
//     order.setDeliveryDate(LocalDate.now().plusDays(3));
//     order.setStatus('n');

//     Orders savedOrder = orderRepository.save(order);

//     for (OrderItemRequest item : request.getItems()) {

//         Products product =
//                 productRepository.findById(item.getProductId())
//                 .orElse(null);

//         if (product == null) {
//             continue;
//         }

//         OrderItems orderItem = new OrderItems();

//         OrderItemsId id = new OrderItemsId();
//         id.setOrderId(savedOrder.getOrderId());
//         id.setProductId(product.getProductId());

//         orderItem.setId(id);
//         orderItem.setOrder(savedOrder);
//         orderItem.setProduct(product);
//         orderItem.setQty(item.getQty());
//         orderItem.setPrice(product.getPrice());

//         orderItemRepository.save(orderItem);
//     }

//     return getOrderDetails(savedOrder.getOrderId());
// }

//     @Override
// public List<OrderSummaryDTO> getOrdersByStatus(char status) {

//     return orderRepository.getOrderByStatus(status)
//             .stream()
//             .map(order -> {

//                 OrderSummaryDTO dto = new OrderSummaryDTO();

//                 dto.setOrderId(order.getOrderId());
//                 dto.setOrderDate(order.getOrderDate());
//                 dto.setDeliveryDate(order.getDeliveryDate());
//                 dto.setStatus(order.getStatus());

//                 return dto;
//             })
//             .collect(Collectors.toList());
// }


// @Override
// public List<OrderItemDetailDTO> getOrderItemsByOrderId(int orderId) {

//     return orderItemRepository.getItemsByOrderId(orderId)
//             .stream()
//             .map(item -> {

//                 OrderItemDetailDTO dto = new OrderItemDetailDTO();

//                 dto.setProductName(item.getProduct().getProductName());
//                 dto.setQty(item.getQty());
//                 dto.setPrice(item.getPrice());

//                 return dto;
//             })
//             .collect(Collectors.toList());
// }



// @Override
// public List<OrderItemForProductDTO> getOrderItemsByProductId(int productId) {

//     return orderItemRepository.getItemsByProductId(productId)
//             .stream()
//             .map(item -> {

//                 OrderItemForProductDTO dto = new OrderItemForProductDTO();

//                 dto.setProductName(item.getProduct().getProductName());
//                 dto.setCustomerName(
//                         item.getOrder()
//                             .getCustomer()
//                             .getCustomerName());

//                 dto.setQty(item.getQty());
//                 dto.setPrice(item.getPrice());
//                 dto.setOrderDate(item.getOrder().getOrderDate());

//                 return dto;
//             })
//             .collect(Collectors.toList());
// }
// }