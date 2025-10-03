package org.example;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/jar")
    public String hello() {
        return "Hello from Spring Boot JAR!";
    }
}
