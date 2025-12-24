
package com.codequest.codequest.controller;

import com.codequest.codequest.service.UserService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/signup")
public class SignUpController {

    private final UserService userService;

    public SignUpController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public String signUp(@RequestParam String username, @RequestParam String password) {
        if (username == null || username.isEmpty() || password == null || password.isEmpty()) {
            return "Error: Missing username or password!";
        }
        if (userService.registerUser(username, password)) {
            return "Sign-up successful!";
        } else {
            return "Error: Username already exists!";
        }
    }
}
