package com.codewith.first.pp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;

@SpringBootApplication
public class FirstAppApplication
{
	public static void main(String args[])
	{
		SpringApplication.run(FirstAppApplication.class, args);
	}

	@GetMapping("/api/test")
	public String index()
	{
		return "Hello, this is a test API endpoint";
	}
}