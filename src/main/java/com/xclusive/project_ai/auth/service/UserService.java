package com.xclusive.project_ai.auth.service;

import com.xclusive.project_ai.auth.dto.AdminRegisterRequest;
import com.xclusive.project_ai.auth.dto.CreateUserRequest;
import com.xclusive.project_ai.auth.dto.RegisterRequest;
import com.xclusive.project_ai.auth.entity.Role;
import com.xclusive.project_ai.auth.entity.User;
import com.xclusive.project_ai.auth.repository.RoleRepository;
import com.xclusive.project_ai.auth.repository.UserRepository;
import com.xclusive.project_ai.common_core.response.UserResponse;
import com.xclusive.project_ai.common_core.tenant.TenantContext;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    public void registerAdmin(AdminRegisterRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

//        Role userRole = roleRepository.findByName("USER")
//                .orElseThrow(() -> new IllegalStateException("Role USER not found"));

        // 2. Fetch roles
        Set<Role> roles = roleRepository.findByNameIn(request.getRoles());
        if (roles.size() != request.getRoles().size()) {
            throw new RuntimeException("Invalid role provided");
        }

        User user = new User();
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRoles(roles);
        user.setActive(true);
        user.setTenantId(request.getTenant_id());
        userRepository.save(user);
    }

    public String createUser(CreateUserRequest request) {
        System.out.println(request.getEmail());

        // 1. Check if email already exists
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already registered");
        }

        // 2. Fetch roles
        Set<Role> roles = roleRepository.findByNameIn(request.getRoles());
        if (roles.size() != request.getRoles().size()) {
            throw new RuntimeException("Invalid role provided");
        }

        UUID tenantId = TenantContext.getTenantId();
        if (tenantId == null) {
            throw new IllegalStateException("TenantId not found in context");
        }


        // 3. Create user
        User user = new User();
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRoles(roles);
        user.setActive(true);
        user.setTenantId(tenantId);

        // tenant_id will be auto-set by TenantAwareListener
        userRepository.save(user);
        return "Created";
    }

//    public List<UserResponse> listUsers() {
//
//        UUID tenantId = TenantContext.getTenantId();
//        if (tenantId == null) {
//            throw new IllegalStateException("TenantId not found in context");
//        }
//
//        List<UserResponse> users = userRepository.findAllByTenantId(tenantId);
//
//        return users.stream()
//                .map(UserResponse::fromEntity)
//                .toList();
//    }

}
