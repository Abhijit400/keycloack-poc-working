
package com.example.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/api/hello")
    public String hello() {
        return "Hello, secured world!";
    }

    @GetMapping("/api/public")
    public String pub() {
        return "Public endpoint";
    }
}
