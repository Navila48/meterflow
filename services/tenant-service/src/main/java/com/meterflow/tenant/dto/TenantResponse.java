package com.meterflow.tenant.dto;

import com.meterflow.tenant.entity.TenantStatus;

import java.time.Instant;
import java.util.UUID;

public record TenantResponse(
        UUID id,
        String name,
        String slug,
        TenantStatus status,
        Instant createdAt
) {
}
