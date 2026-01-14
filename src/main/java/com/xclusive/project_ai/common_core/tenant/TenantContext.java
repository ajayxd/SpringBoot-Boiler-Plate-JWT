package com.xclusive.project_ai.common_core.tenant;

import java.util.UUID;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;

public class TenantContext {

    private static final ThreadLocal<UUID> TENANT = new ThreadLocal<>();

    public static void setTenantId(UUID tenantId) {
        TENANT.set(tenantId);
    }

    public static UUID getTenantId() {
        return TENANT.get();
    }

    public static void clear() {
        TENANT.remove();
    }
}
