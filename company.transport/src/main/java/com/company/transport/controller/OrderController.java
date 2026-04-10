package com.company.transport.controller;

import com.company.transport.dto.OrderRequestDTO;
import com.company.transport.dto.OrderResponseDTO;
import com.company.transport.model.Order;
import com.company.transport.model.OrderStatus;
import com.company.transport.service.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    private OrderResponseDTO toDto(Order order) {
        OrderResponseDTO dto = new OrderResponseDTO();
        dto.setId(order.getId());
        dto.setStatus(order.getStatus());
        dto.setOrigin(order.getOrigin());
        dto.setDestination(order.getDestination());
        dto.setCreatedAt(order.getCreatedAt());
        if (order.getDriver() != null) {
            dto.setDriverId(order.getDriver().getId());
        }
        return dto;
    }

    @PostMapping
    public ResponseEntity<OrderResponseDTO> createOrder(@Valid @RequestBody OrderRequestDTO dto) {
        return new ResponseEntity<>(toDto(orderService.createOrder(dto.getOrigin(), dto.getDestination())), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrderResponseDTO> getOrderById(@PathVariable UUID id) {
        return ResponseEntity.ok(toDto(orderService.getOrderById(id)));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<OrderResponseDTO> changeStatus(@PathVariable UUID id, @RequestParam OrderStatus status) {
        return ResponseEntity.ok(toDto(orderService.changeStatus(id, status)));
    }

    @PutMapping("/{id}/assign")
    public ResponseEntity<OrderResponseDTO> assignDriver(@PathVariable UUID id, @RequestParam UUID driverId) {
        return ResponseEntity.ok(toDto(orderService.assignDriver(id, driverId)));
    }

    @GetMapping
    public ResponseEntity<List<OrderResponseDTO>> getOrders(@RequestParam(required = false) OrderStatus status) {
        List<Order> orders = (status != null) ? orderService.getOrdersByStatus(status) : orderService.getAllOrders();
        List<OrderResponseDTO> response = orders.stream().map(this::toDto).collect(Collectors.toList());
        return ResponseEntity.ok(response);
    }
}
