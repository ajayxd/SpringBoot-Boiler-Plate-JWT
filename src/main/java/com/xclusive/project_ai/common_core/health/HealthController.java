package com.xclusive.project_ai.common_core.health;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthController {

    @GetMapping("/health_1")
    public String health() {
        return "OK";
    }
}
