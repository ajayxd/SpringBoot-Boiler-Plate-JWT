CREATE TABLE roles (
                       id CHAR(36) NOT NULL,
                       tenant_id CHAR(36) NOT NULL,
                       name VARCHAR(50) NOT NULL,
                       created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                       updated_at TIMESTAMP NULL,
                       PRIMARY KEY (id),
                       UNIQUE KEY uk_role_name_tenant (tenant_id, name),
                       CONSTRAINT fk_roles_tenant
                           FOREIGN KEY (tenant_id)
                               REFERENCES tenants(id)
                               ON DELETE RESTRICT
) ENGINE=InnoDB;

CREATE TABLE users (
                       id CHAR(36) NOT NULL,
                       tenant_id CHAR(36) NOT NULL,
                       email VARCHAR(255) NOT NULL,
                       password VARCHAR(255) NOT NULL,
                       active BOOLEAN NOT NULL DEFAULT TRUE,
                       created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                       updated_at TIMESTAMP NULL,
                       PRIMARY KEY (id),
                       UNIQUE KEY uk_user_email (email),
                       CONSTRAINT fk_users_tenant
                           FOREIGN KEY (tenant_id)
                               REFERENCES tenants(id)
                               ON DELETE RESTRICT
) ENGINE=InnoDB;

CREATE TABLE user_roles (
                            user_id CHAR(36) NOT NULL,
                            role_id CHAR(36) NOT NULL,
                            PRIMARY KEY (user_id, role_id),
                            CONSTRAINT fk_user_roles_user
                                FOREIGN KEY (user_id)
                                    REFERENCES users(id)
                                    ON DELETE CASCADE,
                            CONSTRAINT fk_user_roles_role
                                FOREIGN KEY (role_id)
                                    REFERENCES roles(id)
                                    ON DELETE CASCADE
) ENGINE=InnoDB;
