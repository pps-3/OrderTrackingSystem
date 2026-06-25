package com.example.OrderTrackingSystem;

import java.net.URI;
import java.time.LocalDate;
import java.util.List;

import com.example.OrderTrackingSystem.dto.CreateOrderRequest;
import com.example.OrderTrackingSystem.dto.OrderDetailDTO;
import com.example.OrderTrackingSystem.dto.OrderItemRequest;
import com.example.OrderTrackingSystem.entity.Customer;
import com.example.OrderTrackingSystem.entity.OrderItems;
import com.example.OrderTrackingSystem.entity.Orders;
import com.example.OrderTrackingSystem.entity.Products;
import com.example.OrderTrackingSystem.repository.CustomerRepository;
import com.example.OrderTrackingSystem.repository.OrderItemRepository;
import com.example.OrderTrackingSystem.repository.OrderRepository;
import com.example.OrderTrackingSystem.repository.ProductRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class OrderTrackingSystemEndToEndTests {

    @LocalServerPort
    private int port;

    private final RestTemplate restTemplate = new RestTemplate();

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private OrderItemRepository orderItemRepository;

    private Customer customer1;
    private Customer customer2;
    private Products product1;
    private Products product2;
    private Orders order1;
    private Orders order2;
    private OrderItems order1Item1;
    private OrderItems order2Item1;

    @BeforeEach
    void setupDatabase() {
        orderItemRepository.deleteAll();
        orderRepository.deleteAll();
        productRepository.deleteAll();
        customerRepository.deleteAll();

        customer1 = new Customer();
        customer1.setCustomerName("Alice");
        customer1.setEmail("alice@example.com");
        customer1.setMobileNo("1234567890");
        customer1 = customerRepository.save(customer1);

        customer2 = new Customer();
        customer2.setCustomerName("Bob");
        customer2.setEmail("bob@example.com");
        customer2.setMobileNo("0987654321");
        customer2 = customerRepository.save(customer2);

        product1 = new Products();
        product1.setProductName("Widget");
        product1.setDescription("A useful widget.");
        product1.setPrice(9.99);
        product1 = productRepository.save(product1);

        product2 = new Products();
        product2.setProductName("Gadget");
        product2.setDescription("A handy gadget.");
        product2.setPrice(19.99);
        product2 = productRepository.save(product2);

        order1 = new Orders();
        order1.setCustomer(customer1);
        order1.setOrderDate(LocalDate.now().minusDays(1));
        order1.setDeliveryDate(LocalDate.now().plusDays(2));
        order1.setStatus('n');
        order1 = orderRepository.save(order1);

        order2 = new Orders();
        order2.setCustomer(customer1);
        order2.setOrderDate(LocalDate.now().minusDays(5));
        order2.setDeliveryDate(LocalDate.now().minusDays(1));
        order2.setStatus('d');
        order2 = orderRepository.save(order2);

        order1Item1 = new OrderItems();
        order1Item1.setOrder(order1);
        order1Item1.setProduct(product1);
        order1Item1.setQty(2);
        order1Item1.setPrice(product1.getPrice());
        order1Item1.getId().setOrderId(order1.getOrderId());
        order1Item1.getId().setProductId(product1.getProductId());
        order1Item1 = orderItemRepository.save(order1Item1);

        order2Item1 = new OrderItems();
        order2Item1.setOrder(order2);
        order2Item1.setProduct(product2);
        order2Item1.setQty(1);
        order2Item1.setPrice(product2.getPrice());
        order2Item1.getId().setOrderId(order2.getOrderId());
        order2Item1.getId().setProductId(product2.getProductId());
        order2Item1 = orderItemRepository.save(order2Item1);
    }

    private String baseUrl(String path) {
        return "http://localhost:" + port + path;
    }

    private HttpHeaders authHeaders() {
        HttpHeaders headers = new HttpHeaders();
        headers.setBasicAuth("admin", "admin123");
        return headers;
    }

    @Test
    void getAllCustomers_returnsAllCustomers() {
        ResponseEntity<List<Customer>> response = restTemplate.exchange(
                URI.create(baseUrl("/api/customers")),
                HttpMethod.GET,
                new HttpEntity<>(authHeaders()),
                new ParameterizedTypeReference<>() {
                }
        );

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).extracting(Customer::getCustomerName)
                .containsExactlyInAnyOrder("Alice", "Bob");
    }

    @Test
    void getAllProducts_returnsPagedProducts() throws Exception {
        ResponseEntity<String> response = restTemplate.exchange(
                URI.create(baseUrl("/api/products?page=0&size=10")),
                HttpMethod.GET,
                new HttpEntity<>(authHeaders()),
                String.class
        );

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        ObjectMapper mapper = new ObjectMapper();
        JsonNode root = mapper.readTree(response.getBody());
        assertThat(root.path("content").isArray()).isTrue();
        assertThat(root.path("content").size()).isGreaterThanOrEqualTo(2);
        assertThat(root.path("content").findValuesAsText("productName")).contains("Widget", "Gadget");
    }

    @Test
    void searchProductsByName_returnsMatchingProduct() {
        ResponseEntity<List<Products>> response = restTemplate.exchange(
                URI.create(baseUrl("/api/products/search?productName=Widget")),
                HttpMethod.GET,
                new HttpEntity<>(authHeaders()),
                new ParameterizedTypeReference<>() {
                }
        );

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).hasSize(1);
        assertThat(response.getBody().get(0).getProductName()).isEqualTo("Widget");
    }

    @Test
    void getOrderItemsByProduct_returnsOrderItemsForProduct() {
        ResponseEntity<List<OrderItems>> response = restTemplate.exchange(
                URI.create(baseUrl("/api/products/" + product1.getProductId() + "/orders")),
                HttpMethod.GET,
                new HttpEntity<>(authHeaders()),
                new ParameterizedTypeReference<>() {
                }
        );

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).hasSize(1);
        assertThat(response.getBody().get(0).getProduct().getProductId()).isEqualTo(product1.getProductId());
    }

    @Test
    void getOrdersByCustomerId_returnsCustomerOrders() {
        ResponseEntity<List<Orders>> response = restTemplate.exchange(
                URI.create(baseUrl("/api/orders/customer/" + customer1.getCustomerId())),
                HttpMethod.GET,
                new HttpEntity<>(authHeaders()),
                new ParameterizedTypeReference<>() {
                }
        );

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).extracting(Orders::getOrderId)
                .containsExactlyInAnyOrder(order1.getOrderId(), order2.getOrderId());
    }

    @Test
    void getOrdersAfterDate_returnsRecentOrders() {
        String queryDate = LocalDate.now().minusDays(3).toString();
        ResponseEntity<List<Orders>> response = restTemplate.exchange(
                URI.create(baseUrl("/api/orders/date?orderDate=" + queryDate)),
                HttpMethod.GET,
                new HttpEntity<>(authHeaders()),
                new ParameterizedTypeReference<>() {
                }
        );

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).extracting(Orders::getOrderId)
                .contains(order1.getOrderId())
                .doesNotContain(order2.getOrderId());
    }

    @Test
    void getOrdersByStatus_returnsOrdersWithMatchingStatus() {
        ResponseEntity<List<Orders>> response = restTemplate.exchange(
                URI.create(baseUrl("/api/orders/status/n")),
                HttpMethod.GET,
                new HttpEntity<>(authHeaders()),
                new ParameterizedTypeReference<>() {
                }
        );

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).extracting(Orders::getStatus)
                .containsExactly('n');
    }

    @Test
    void getOrderDetails_returnsOrderWithDetails() {
        ResponseEntity<OrderDetailDTO> response = restTemplate.exchange(
                URI.create(baseUrl("/api/orders/" + order1.getOrderId())),
                HttpMethod.GET,
                new HttpEntity<>(authHeaders()),
                OrderDetailDTO.class
        );

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        OrderDetailDTO dto = response.getBody();
        assertThat(dto).isNotNull();
        assertThat(dto.getOrderId()).isEqualTo(order1.getOrderId());
        assertThat(dto.getCustomerName()).isEqualTo(customer1.getCustomerName());
        assertThat(dto.getItems()).hasSize(1);
    }

    @Test
    void getOrderItems_returnsItemsForOrder() {
        ResponseEntity<List<OrderItems>> response = restTemplate.exchange(
                URI.create(baseUrl("/api/orders/" + order1.getOrderId() + "/items")),
                HttpMethod.GET,
                new HttpEntity<>(authHeaders()),
                new ParameterizedTypeReference<>() {
                }
        );

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).hasSize(1);
        assertThat(response.getBody().get(0).getProduct().getProductId()).isEqualTo(product1.getProductId());
        assertThat(response.getBody().get(0).getQty()).isEqualTo(2.0);
    }

    @Test
    void createOrder_returnsCreatedOrderDetail() {
        CreateOrderRequest request = new CreateOrderRequest();
        request.setCustomerId(customer2.getCustomerId());
        OrderItemRequest itemRequest = new OrderItemRequest();
        itemRequest.setProductId(product2.getProductId());
        itemRequest.setQty(3);
        request.setItems(List.of(itemRequest));

        HttpHeaders headers = authHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<CreateOrderRequest> entity = new HttpEntity<>(request, headers);
        ResponseEntity<OrderDetailDTO> response = restTemplate.exchange(
                URI.create(baseUrl("/api/orders")),
                HttpMethod.POST,
                entity,
                OrderDetailDTO.class
        );

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        OrderDetailDTO created = response.getBody();
        assertThat(created).isNotNull();
        assertThat(created.getOrderId()).isPositive();
        assertThat(created.getCustomerName()).isEqualTo(customer2.getCustomerName());
        assertThat(created.getItems()).hasSize(1);
        assertThat(created.getItems().get(0).getProduct().getProductName()).isEqualTo(product2.getProductName());
    }

    @Test
    void createOrderWithInvalidCustomer_returnsNullBody() {
        CreateOrderRequest request = new CreateOrderRequest();
        request.setCustomerId(99999);
        OrderItemRequest itemRequest = new OrderItemRequest();
        itemRequest.setProductId(product1.getProductId());
        itemRequest.setQty(1);
        request.setItems(List.of(itemRequest));

        HttpHeaders headers = authHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<CreateOrderRequest> entity = new HttpEntity<>(request, headers);
        ResponseEntity<OrderDetailDTO> response = restTemplate.exchange(
                URI.create(baseUrl("/api/orders")),
                HttpMethod.POST,
                entity,
                OrderDetailDTO.class
        );

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNull();
    }
}
