package com.example.live;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class LiveApplication {

	public static void main(String[] args) {
		System.out.println("Backend Started");
		SpringApplication.run(LiveApplication.class, args);
        System.out.println("Backend Closed");
	}

}
