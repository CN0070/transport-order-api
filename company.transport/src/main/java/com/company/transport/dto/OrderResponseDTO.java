package com.company.transport.dto;

import com.company.transport.model.OrderStatus;
import lombok.Data;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
public class OrderResponseDTO {
    private UUID id;
    private OrderStatus status;
    private String origin;
    private String destination;
    private UUID driverId;
    private LocalDateTime createdAt;
}
