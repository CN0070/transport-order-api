package com.company.transport.service;

import com.company.transport.model.Driver;
import com.company.transport.repository.DriverRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DriverService {
    private final DriverRepository driverRepository;

    public Driver createDriver(Driver driver) {
        return driverRepository.save(driver);
    }

    public List<Driver> getActiveDrivers() {
        return driverRepository.findByActiveTrue();
    }
}
