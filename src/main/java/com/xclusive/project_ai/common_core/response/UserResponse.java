package com.xclusive.project_ai.common_core.response;

import com.xclusive.project_ai.auth.entity.Role;
import com.xclusive.project_ai.auth.entity.User;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

@Getter
@AllArgsConstructor
public class UserResponse {

    private UUID id;
    private String email;
    private boolean active;
    private Set<String> roles;

    public static UserResponse fromEntity(User user) {
        return new UserResponse(
                user.getId(),
                user.getEmail(),
                user.isActive(),
                user.getRoles()
                        .stream()
                        .map(Role::getName)
                        .collect(Collectors.toSet())
        );
    }
}
