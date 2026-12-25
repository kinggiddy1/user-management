package com.thefocalmedia.userApplication.Controller;

import java.util.Map;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import com.thefocalmedia.userApplication.Dto.AuthRequest;
import com.thefocalmedia.userApplication.Dto.RegisterRequest;
import com.thefocalmedia.userApplication.Service.UserService;
import lombok.RequiredArgsConstructor;
import java.util.List;



@RestController
@RequestMapping("/v1")
@RequiredArgsConstructor
public class UserController {

    private final UserService service;

       @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public Map<String, Object> register(@Valid @RequestBody RegisterRequest request) {
        return service.register(request);
    }

    @PostMapping("/login")
    public Map<String, String> login(@Valid @RequestBody AuthRequest request) {
        return Map.of("token", service.login(request));
    }

    // GET /v1/users
    @GetMapping("/users")
    public List<Map<String, Object>> list() {
        return service.list();
    }
}