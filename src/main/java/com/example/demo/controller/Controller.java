package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {

    // http://localhost:8080/hello?name=World
    @GetMapping("/hello")
    public String sayHello(@RequestParam String name) {
        return "Hello " + name + " (from REST)";
    }
}
