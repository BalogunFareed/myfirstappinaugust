package com.fareedbalogun.devops.myfirstappinaugust;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "Hello from my DevOps project! (auto-triggered)";
    }

    @GetMapping("/health")
    public String health() {
        return "OK";
    }
}