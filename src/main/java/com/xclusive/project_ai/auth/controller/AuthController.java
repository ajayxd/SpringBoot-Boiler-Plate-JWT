package com.xclusive.project_ai.auth.controller;

import com.xclusive.project_ai.auth.dto.AdminRegisterRequest;
import com.xclusive.project_ai.auth.dto.CreateUserRequest;
import com.xclusive.project_ai.auth.service.UserService;
import org.springframework.web.bind.annotation.*;
import org.springframework.validation.annotation.Validated;
import lombok.RequiredArgsConstructor;
import jakarta.validation.Valid;
import com.xclusive.project_ai.auth.dto.LoginRequest;
import com.xclusive.project_ai.auth.dto.AuthResponse;
import com.xclusive.project_ai.auth.service.AuthService;
import com.xclusive.project_ai.common_core.response.ApiResponse;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {
    private final UserService userService;
    private final AuthService authService;

    @PostMapping("/register")
    public ApiResponse<String> registerAdmin(@RequestBody AdminRegisterRequest request) {
        System.out.println(request.getRoles());
        userService.registerAdmin(request);
        return ApiResponse.success("Admin created successfully!");
    }

    @PostMapping("/login")
    public ApiResponse<AuthResponse> login(@RequestBody LoginRequest request) {
        var res = ApiResponse.success(authService.login(request));
        System.out.println(res);
        return res;
    }

    @PostMapping("/refresh")
    public ApiResponse<AuthResponse> refresh(@RequestParam String refreshToken) {
        return ApiResponse.success(authService.refresh(refreshToken));
    }

    @PostMapping("/logout")
    public void logout(@RequestParam String refreshToken) {
        authService.logout(refreshToken);
    }
}
