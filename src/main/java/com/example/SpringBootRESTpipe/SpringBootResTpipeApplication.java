package com.example.SpringBootRESTpipe;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class SpringBootResTpipeApplication {
	@GetMapping("/get")
	public String msg() 
		{
		return "Welcome to KLH Campus";
	}
	
	public static void main(String[] args) {
		SpringApplication.run(SpringBootResTpipeApplication.class, args);
	}

}
