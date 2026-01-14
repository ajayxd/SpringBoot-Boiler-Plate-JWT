package com.xclusive.project_ai.auth.controller;

import com.xclusive.project_ai.auth.dto.CreateUserRequest;
import com.xclusive.project_ai.auth.entity.User;
import com.xclusive.project_ai.auth.service.UserService;
import com.xclusive.project_ai.common_core.response.ApiResponse;
import com.xclusive.project_ai.common_core.response.UserResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/create-user")
    public ApiResponse<String> createUser(@RequestBody CreateUserRequest request) {
        System.out.println("CONTROLLER HIT");
        userService.createUser(request);
        return ApiResponse.success(String.format("User %s created successfully!", request.getRoles()) );
    }

//    @PreAuthorize("hasRole('ADMIN')")
//    @GetMapping("/users")
//    public ApiResponse<List<UserResponse>> listUsers() {
//        return ApiResponse.success(userService.listUsers());
//    }


}
