package com.codewith.firstApp.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
public class HelloController
{
    @GetMapping("/")
    public String hello()
    {
        return "This is the Hello APi endpoint";
    }
}