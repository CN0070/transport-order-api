package com.company.transport.service;

import com.company.transport.exception.ResourceNotFoundException;
import com.company.transport.model.Driver;
import com.company.transport.model.Order;
import com.company.transport.model.OrderStatus;
import com.company.transport.repository.DriverRepository;
import com.company.transport.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final DriverRepository driverRepository;

    public Order createOrder(String origin, String destination) {
        Order order = new Order();
        order.setOrigin(origin);
        order.setDestination(destination);
        order.setStatus(OrderStatus.CREATED);
        return orderRepository.save(order);
    }

    public Order getOrderById(UUID id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found"));
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public List<Order> getOrdersByStatus(OrderStatus status) {
        return orderRepository.findByStatus(status);
    }

    @Transactional
    public Order changeStatus(UUID orderId, OrderStatus newStatus) {
        Order order = getOrderById(orderId);
        validateStateTransition(order.getStatus(), newStatus);
        order.setStatus(newStatus);
        return orderRepository.save(order);
    }

    @Transactional
    public Order assignDriver(UUID orderId, UUID driverId) {
        Order order = getOrderById(orderId);
        if (order.getStatus() != OrderStatus.CREATED) {
            throw new IllegalStateException("Order must be in CREATED state");
        }
        Driver driver = driverRepository.findById(driverId)
                .orElseThrow(() -> new ResourceNotFoundException("Driver not found"));
        if (!driver.isActive()) {
            throw new IllegalStateException("Cannot assign inactive driver");
        }
        order.setDriver(driver);
        return orderRepository.save(order);
    }

    private void validateStateTransition(OrderStatus current, OrderStatus next) {
        boolean isValid = false;
        switch (current) {
            case CREATED: isValid = (next == OrderStatus.IN_TRANSIT || next == OrderStatus.CANCELLED); break;
            case IN_TRANSIT: isValid = (next == OrderStatus.DELIVERED || next == OrderStatus.CANCELLED); break;
            default: isValid = false;
        }
        if (!isValid) throw new IllegalStateException("Invalid transition from " + current + " to " + next);
    }
}
