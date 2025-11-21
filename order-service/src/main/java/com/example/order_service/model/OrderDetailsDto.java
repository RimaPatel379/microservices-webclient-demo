package com.example.order_service.model;

public class OrderDetailsDto {

    private Order order;
    private UserDto user;

    public OrderDetailsDto() {
    }

    public OrderDetailsDto(Order order, UserDto user) {
        this.order = order;
        this.user = user;
    }

    public Order getOrder() {
        return order;
    }

    public void setOrder(Order order) {
        this.order = order;
    }

    public UserDto getUser() {
        return user;
    }

    public void setUser(UserDto user) {
        this.user = user;
    }
}
