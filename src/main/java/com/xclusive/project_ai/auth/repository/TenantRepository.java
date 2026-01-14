package com.xclusive.project_ai.auth.repository;

import com.xclusive.project_ai.common_core.entity.Tenant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface TenantRepository  extends JpaRepository<Tenant, UUID> {
Optional<Tenant> findByName(String name);
boolean existsByName(String name);
}
