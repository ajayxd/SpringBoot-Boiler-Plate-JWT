package com.xclusive.project_ai.common_core.entity;

import jakarta.persistence.PrePersist;
import org.hibernate.event.spi.PreInsertEvent;
import org.hibernate.event.spi.PreUpdateEvent;
import com.xclusive.project_ai.common_core.entity.BaseEntity;
import com.xclusive.project_ai.common_core.tenant.TenantContext;

public class TenantAwareListener {

    @PrePersist
    public void setTenant(Object entity) {
        if (entity instanceof BaseEntity baseEntity) {
            if (baseEntity.getTenantId() == null) {
                baseEntity.setTenantId(TenantContext.getTenantId());
            }
        }
    }
}
