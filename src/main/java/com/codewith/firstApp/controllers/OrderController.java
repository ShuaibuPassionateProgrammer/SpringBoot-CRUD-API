package com.codewith.firstApp.controllers;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.CrossOrigin;

@RestController
@CrossOrigin(origins = "*")
public class OrderController
{
    @GetMapping("/api/order")
    public String getOrder(@RequestParam String order)
    {
        return "You ordered " + order + " item, ooh!";
    }
}