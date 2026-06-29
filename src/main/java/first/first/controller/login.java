package first.first.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class login {

    @GetMapping("/login")
    public String login() {
        return "Hey, I am from Login";
    }
} 

