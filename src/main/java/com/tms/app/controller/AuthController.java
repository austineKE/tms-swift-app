package com.tms.app.controller;

import com.tms.app.dto.AuthRequest;
import com.tms.app.dto.TokenRes;
import com.tms.app.dto.UserDto;
import com.tms.app.model.User;
import com.tms.app.service.AuthService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/v1")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/auth/login")
    public Mono<TokenRes> login(@RequestBody AuthRequest request) {
        return authService.login(request.getUsername(), request.getPassword());
    }

    @PostMapping("/auth/register")
    public Mono<UserDto> registerUser(@RequestBody User user) {
        return authService.register(user);
    }
}
