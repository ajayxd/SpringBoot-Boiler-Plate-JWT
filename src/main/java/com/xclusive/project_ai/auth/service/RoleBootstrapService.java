package com.xclusive.project_ai.auth.service;

import com.xclusive.project_ai.auth.entity.Role;
import com.xclusive.project_ai.auth.repository.RoleRepository;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.List;
import java.util.Set;

@Component
@RequiredArgsConstructor
public class RoleBootstrapService {

    private final RoleRepository roleRepository;

    @PostConstruct
    public void initRoles() {
        List<String> roles = List.of("ADMIN", "USER");

//        for (String role : roles) {
//            Set<String> roles_ = Collections.singleton(role);
//            roleRepository.findByName(roles_)
//                    .orElseGet(() -> roleRepository.save(new Role(role)));
//        }
    }
}
