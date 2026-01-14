CREATE TABLE refresh_tokens (
                                id CHAR(36) NOT NULL,
                                tenant_id CHAR(36) NOT NULL,
                                user_id CHAR(36) NOT NULL,
                                token VARCHAR(512) NOT NULL,
                                expires_at TIMESTAMP NOT NULL,
                                revoked BOOLEAN NOT NULL DEFAULT FALSE,
                                created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                                PRIMARY KEY (id),
                                UNIQUE KEY uk_refresh_token (token),
                                INDEX idx_refresh_user (user_id),
                                CONSTRAINT fk_refresh_user
                                    FOREIGN KEY (user_id) REFERENCES users(id),
                                CONSTRAINT fk_refresh_tenant
                                    FOREIGN KEY (tenant_id) REFERENCES tenants(id)
) ENGINE=InnoDB;
