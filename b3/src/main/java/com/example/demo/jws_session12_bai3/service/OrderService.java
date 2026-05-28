package com.example.demo.jws_session12_bai3.service;

import com.example.demo.jws_session12_bai3.exception.OrderNotFoundException;
import com.example.demo.jws_session12_bai3.model.Order;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class OrderService {

    private final List<Order> orders = new ArrayList<>();
    private final AtomicLong nextId = new AtomicLong(1);

    public OrderService() {
        addOrder(new Order(null, "Nguyen Van A", "Laptop", 1, 1500.0));
        addOrder(new Order(null, "Tran Thi B", "Keyboard", 2, 80.0));
    }

    public List<Order> getAllOrders() {
        return orders;
    }

    public Order getOrderById(Long id) {
        return orders.stream()
                .filter(order -> order.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new OrderNotFoundException(id));
    }

    public Order addOrder(Order order) {
        order.setId(nextId.getAndIncrement());
        orders.add(order);
        return order;
    }

    public Order updateOrder(Long id, Order updatedOrder) {
        Order existingOrder = getOrderById(id);
        existingOrder.setCustomerName(updatedOrder.getCustomerName());
        existingOrder.setProduct(updatedOrder.getProduct());
        existingOrder.setQuantity(updatedOrder.getQuantity());
        existingOrder.setTotalAmount(updatedOrder.getTotalAmount());
        return existingOrder;
    }

    public void deleteOrder(Long id) {
        Order order = getOrderById(id);
        orders.remove(order);
    }
}
