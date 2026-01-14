-- Base tables shared by all entities
-- UUID stored as BINARY(16)

CREATE TABLE tenants (
                         id CHAR(36) NOT NULL,
                         name VARCHAR(255) NOT NULL,
                         active BOOLEAN NOT NULL DEFAULT TRUE,
                         created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                         updated_at TIMESTAMP NULL,
                         PRIMARY KEY (id)
) ENGINE=InnoDB;

-- SYSTEM TENANT
INSERT INTO tenants (id, name, active)
VALUES (
           '00000000-0000-0000-0000-000000000001',
           'SYSTEM',
           TRUE
       );
