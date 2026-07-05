package com.uk.sbdker.controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping("/message")
    public String home() {
        return """
                <h1>Welcome Usman!</h1>
                <h2>Spring Boot Application Running Inside Docker</h2>
                <h3>Running on AWS EC2</h3>
                """;
    }
}