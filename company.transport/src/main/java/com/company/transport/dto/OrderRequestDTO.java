package com.company.transport.dto;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;

@Data
public class OrderRequestDTO {
    @NotBlank
    private String origin;
    @NotBlank
    private String destination;
}