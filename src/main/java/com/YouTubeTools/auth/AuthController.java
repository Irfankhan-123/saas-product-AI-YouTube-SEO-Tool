package com.YouTubeTools.auth;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/auth")
@CrossOrigin
public class AuthController {

    @Autowired
    private AuthService authService;

    // LOGIN
    @PostMapping("/login")
    public Object login(@RequestBody Map<String, String> body) {

        return authService.login(
                body.get("email"),
                body.get("password")
        );
    }

    // REGISTER
    @PostMapping("/register")
    public Object register(@RequestBody Map<String, String> body) {

        return authService.register(body);
    }
}