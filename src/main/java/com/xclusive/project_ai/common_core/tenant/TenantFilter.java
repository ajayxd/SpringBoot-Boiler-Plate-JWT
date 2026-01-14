package com.xclusive.project_ai.common_core.tenant;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.UUID;

@Component
public class TenantFilter extends OncePerRequestFilter {

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain) throws ServletException, IOException {

        String path = request.getRequestURI();

        // ✅ SKIP TENANT CHECK FOR INFRA & PUBLIC ENDPOINTS
        if (path.startsWith("/auth")
                || path.startsWith("/actuator")
                || path.equals("/health")
                || path.equals("/health_1")
                || path.equals("/error")) {
            System.out.println("PATH:"+ path);
            filterChain.doFilter(request, response);
            return;
        }

        UUID tenantId = TenantContext.getTenantId();
        TenantContext.setTenantId(tenantId);


        try {
            filterChain.doFilter(request, response);
        } finally {
            TenantContext.clear();
        }
    }
}
