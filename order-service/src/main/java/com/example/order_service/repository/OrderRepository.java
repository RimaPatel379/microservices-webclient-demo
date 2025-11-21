package com.example.order_service.repository;

import com.example.order_service.model.Order;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Repository
public class OrderRepository {

    private final Map<Long, Order> store = new HashMap<>();

    public Collection<Order> findAll() {
        return store.values();
    }

    public Optional<Order> findById(Long id) {
        return Optional.ofNullable(store.get(id));
    }

    public Order save(Order order) {
        if (order.getId() == null) {
            long newId = store.size() + 1L;
            order.setId(newId);
        }
        store.put(order.getId(), order);
        return order;
    }
}
