package com.xclusive.project_ai.auth.entity;

import java.io.Serializable;
import java.util.UUID;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@EqualsAndHashCode
public class UserRoleId implements Serializable {

    private UUID user_id;
    private UUID role_id;
}