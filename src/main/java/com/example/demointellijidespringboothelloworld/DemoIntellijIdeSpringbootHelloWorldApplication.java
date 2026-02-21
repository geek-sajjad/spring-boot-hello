package com.example.demointellijidespringboothelloworld;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class DemoIntellijIdeSpringbootHelloWorldApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoIntellijIdeSpringbootHelloWorldApplication.class, args);
    }

    @GetMapping
    public String helloWorld() {
        return "Hello world sprting";
    }

}
