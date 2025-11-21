package com.example.user_service.repository;

import com.example.user_service.model.User;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Repository
public class UserRepository {

    private final Map<Long, User> store = new HashMap<>();

    @PostConstruct
    public void init() {
        // Some dummy data
        store.put(1L, new User(1L, "Alice", "alice@example.com"));
        store.put(2L, new User(2L, "Bob", "bob@example.com"));
    }

    public Collection<User> findAll() {
        return store.values();
    }

    public Optional<User> findById(Long id) {
        return Optional.ofNullable(store.get(id));
    }

    public User save(User user) {
        if (user.getId() == null) {
            long newId = store.size() + 1L;
            user.setId(newId);
        }
        store.put(user.getId(), user);
        return user;
    }

}
