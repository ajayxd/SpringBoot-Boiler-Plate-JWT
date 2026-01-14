package com.xclusive.project_ai.auth.repository;

import com.xclusive.project_ai.common_core.response.UserResponse;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import com.xclusive.project_ai.auth.entity.User;

public interface UserRepository extends JpaRepository<User, UUID> {
    Optional<User> findByEmailAndActiveTrue(String email);

    List<UserResponse> findAllByTenantId(UUID tenantId);

    boolean existsByEmail(String email);
}
