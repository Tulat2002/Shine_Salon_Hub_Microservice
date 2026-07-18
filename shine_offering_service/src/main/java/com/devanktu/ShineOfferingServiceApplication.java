package com.devanktu;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class ShineOfferingServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(ShineOfferingServiceApplication.class, args);
	}

}
