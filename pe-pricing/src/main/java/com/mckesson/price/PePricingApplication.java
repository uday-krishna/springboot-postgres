package com.mckesson.price;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@AutoConfiguration
@EnableDiscoveryClient
public class PePricingApplication {

	public static void main(String[] args) {
		SpringApplication.run(PePricingApplication.class, args);
	}

}
