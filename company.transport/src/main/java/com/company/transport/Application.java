package com.company.transport;

import com.company.transport.model.Driver;
import com.company.transport.repository.DriverRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
	}

	@Bean
	CommandLineRunner initData(DriverRepository driverRepository) {
		return args -> {
			if (driverRepository.count() == 0) {
				Driver driver1 = new Driver();
				driver1.setName("Juan Pérez");
				driver1.setLicenseNumber("ABC-12345");
				driver1.setActive(true);
				driverRepository.save(driver1);
				System.out.println("Conductor de prueba insertado.");
			}
		};
	}
}
