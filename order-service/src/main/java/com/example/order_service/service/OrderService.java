package com.example.order_service.service;


import com.example.order_service.model.Order;
import com.example.order_service.model.OrderDetailsDto;
import com.example.order_service.model.UserDto;
import com.example.order_service.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.Collection;

@Service
public class OrderService {

    private final OrderRepository repository;
    private final WebClient userWebClient;

    public OrderService(OrderRepository repository,
                        WebClient userWebClient) {
        this.repository = repository;
        this.userWebClient = userWebClient;
    }

    public Collection<Order> getAllOrders() {
        return repository.findAll();
    }

    public Order getOrder(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Order createOrder(Order order) {
        // Call customer-service to validate customer exists
        UserDto user = userWebClient.get()
                .uri("/users/{id}", order.getUserId())
                .retrieve()
                .onStatus(HttpStatusCode::is4xxClientError,
                        response -> Mono.error(new RuntimeException("User not found")))
                .onStatus(HttpStatusCode::is5xxServerError,
                        response -> Mono.error(new RuntimeException("User service error")))
                .bodyToMono(UserDto.class)
                .block();

        if (user == null) {
            throw new RuntimeException("User not found");
        }
        // If customer exists, save order
        return repository.save(order);
    }

    /**
     * Fetch order + user together (for /orders/{id}/details endpoint).
     */
    public OrderDetailsDto getOrderDetails(Long id) {
        Order order = repository.findById(id).orElse(null);
        if (order == null) {
            return null;
        }

        UserDto user = userWebClient.get()
                .uri("/users/{id}", order.getUserId())
                .retrieve()
                .onStatus(HttpStatusCode::is4xxClientError,
                        response -> Mono.error(new RuntimeException("User not found")))
                .onStatus(HttpStatusCode::is5xxServerError,
                        response -> Mono.error(new RuntimeException("User service error")))
                .bodyToMono(UserDto.class)
                .block();

        if (user == null) {
            throw new RuntimeException("User not found");
        }
        return new OrderDetailsDto(order, user);
    }
}
