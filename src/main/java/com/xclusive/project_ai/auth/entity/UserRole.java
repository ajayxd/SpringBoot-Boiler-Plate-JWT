package com.xclusive.project_ai.auth.entity;

import java.util.UUID;
import com.xclusive.project_ai.common_core.entity.BaseEntity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

@Entity
@Table(name = "user_roles")
@Getter
@Setter
@IdClass(UserRoleId.class)
public class UserRole {
    @Id
    @JdbcTypeCode(SqlTypes.CHAR)
    @Column(name = "user_id", nullable = false)
    private UUID user_id;

    @Id
    @JdbcTypeCode(SqlTypes.CHAR)
    @Column(name = "role_id", nullable = false)
    private UUID role_id;
}
