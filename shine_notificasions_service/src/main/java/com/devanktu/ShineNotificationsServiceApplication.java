package com.devanktu;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class ShineNotificationsServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(ShineNotificationsServiceApplication.class, args);
	}

}
