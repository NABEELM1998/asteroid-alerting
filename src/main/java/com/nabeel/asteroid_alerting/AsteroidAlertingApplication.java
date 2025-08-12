package com.nabeel.asteroid_alerting;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class AsteroidAlertingApplication {

	public static void main(String[] args) {
		SpringApplication.run(AsteroidAlertingApplication.class, args);
		System.out.println("started");
	}

}
