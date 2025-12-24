
package com.codequest.codequest.controller;

import com.codequest.codequest.service.UserService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/login")
public class LoginController {

    private final UserService userService;

    public LoginController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public String login(@RequestParam String username, @RequestParam String password) {
        if (userService.validateLogin(username, password)) {
            return "Login successful!";
        } else {
            return "Invalid credentials!";
        }
    }
}
