package com.codewith.firstApp;

import java.util.Map;
import java.util.HashMap;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;

@SpringBootApplication
@RestController
public class FirstAppApplication
{
	public static void main(String args[])
	{
		SpringApplication.run(FirstAppApplication.class, args);
	}

	@GetMapping("/api/test")
	public String index()
	{
		return "This is an amazing API endpoints";
	}

	@GetMapping("/api/seed")
	public Map<String, String> getSeed()
	{
		Map<String, String> res = new HashMap<String, String>();
		res.put("message", "Amazing, yup ooh!");

		return res;
	}
}