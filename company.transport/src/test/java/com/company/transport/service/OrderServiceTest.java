package com.company.transport.service;

import com.company.transport.model.Driver;
import com.company.transport.model.Order;
import com.company.transport.model.OrderStatus;
import com.company.transport.repository.DriverRepository;
import com.company.transport.repository.OrderRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class OrderServiceTest {

    @Mock
    private OrderRepository orderRepository;
    @Mock
    private DriverRepository driverRepository;

    @InjectMocks
    private OrderService orderService;

    @Test
    void assignDriver_ShouldThrowException_WhenDriverIsInactive() {

        UUID orderId = UUID.randomUUID();
        UUID driverId = UUID.randomUUID();

        Order order = new Order();
        order.setStatus(OrderStatus.CREATED);

        Driver driver = new Driver();
        driver.setId(driverId);
        driver.setActive(false);

        when(orderRepository.findById(orderId)).thenReturn(Optional.of(order));
        when(driverRepository.findById(driverId)).thenReturn(Optional.of(driver));


        IllegalStateException exception = assertThrows(IllegalStateException.class, () -> {
            orderService.assignDriver(orderId, driverId);
        });

        assertEquals("Cannot assign inactive driver", exception.getMessage());
        verify(orderRepository, never()).save(any());
    }
}
