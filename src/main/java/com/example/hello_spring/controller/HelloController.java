package com.example.hello_spring.controller;

import org.springframework.web.bind.annotation.*;

@RestController
public class HelloController {

    @GetMapping("/hello")
    public String sayHello(
        @RequestParam String name,
        @RequestParam(required=false, defaultValue = "0") int age) {
        return "Hello " + name + ", you are: " + age + " years old.";
    }

    @GetMapping("/hello-welcome/{name}")
    public String helloWelcome(
        @PathVariable String name
    ) {
        return "Hello, welcome " + name + " !";
    }

    @GetMapping("/count")
    public String addNumbers(
        @RequestParam int first,
        @RequestParam(required = false, defaultValue = "0") int second
    ) {
        return first + " + " + second + " = " + (first + second);
    }
}
