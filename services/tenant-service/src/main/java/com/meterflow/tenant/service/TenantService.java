package com.meterflow.tenant.service;

import com.meterflow.tenant.dto.TenantRequest;
import com.meterflow.tenant.dto.TenantResponse;
import com.meterflow.tenant.entity.Tenant;
import com.meterflow.tenant.exception.DuplicateTenantSlugException;
import com.meterflow.tenant.exception.TenantNotFoundException;
import com.meterflow.tenant.repository.TenantRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TenantService {
    private final TenantRepository tenantRepository;

    @Transactional
    public TenantResponse createTenant(
            TenantRequest request) {

        if (tenantRepository.existsBySlug(request.slug())) {
            throw new DuplicateTenantSlugException(
                    request.slug()
            );
        }

        Tenant tenant = new Tenant(
                request.name(),
                request.slug()
        );

        Tenant savedTenant = tenantRepository.save(tenant);

        return mapToResponse(savedTenant);
    }

    @Transactional(readOnly = true)
    public TenantResponse getTenant(UUID id) {

        Tenant tenant = tenantRepository.findById(id)
                .orElseThrow(() ->
                        new TenantNotFoundException(id)
                );

        return mapToResponse(tenant);
    }
    @Transactional(readOnly = true)
    public Page<TenantResponse> getTenants(Pageable pageable) {

        return tenantRepository.findAll(pageable)
                .map(this::mapToResponse);
    }

    @Transactional
    public TenantResponse suspendTenant(UUID id) {

        Tenant tenant = tenantRepository.findById(id)
                .orElseThrow(() ->
                        new TenantNotFoundException(id)
                );

        tenant.suspend();

        return mapToResponse(tenant);
    }

    private TenantResponse mapToResponse(Tenant tenant) {

        return new TenantResponse(
                tenant.getId(),
                tenant.getName(),
                tenant.getSlug(),
                tenant.getStatus(),
                tenant.getCreatedAt()
        );
    }
}
