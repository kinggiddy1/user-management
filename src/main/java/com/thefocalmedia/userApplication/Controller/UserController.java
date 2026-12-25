package com.thefocalmedia.userApplication.Controller;

import java.util.Map;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import com.thefocalmedia.userApplication.Dto.AuthRequest;
import com.thefocalmedia.userApplication.Service.UserService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService service;

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public Map<String, String> register(@Valid @RequestBody AuthRequest request) {
        service.register(request);
        return Map.of("message", "User registered");
    }

    @PostMapping("/login")
    public Map<String, String> login(@Valid @RequestBody AuthRequest request) {
        return Map.of("token", service.login(request));
    }
}

