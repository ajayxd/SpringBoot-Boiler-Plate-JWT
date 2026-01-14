package com.xclusive.project_ai.auth.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import com.xclusive.project_ai.auth.entity.UserRole;

public interface UserRoleRepository extends JpaRepository<UserRole, UUID> {

    @Query("""
                SELECT r.name FROM UserRole ur
                JOIN Role r ON ur.role_id = r.id
                WHERE ur.user_id = :userId
            """)
    List<String> findRolesByUserId(UUID userId);

}
