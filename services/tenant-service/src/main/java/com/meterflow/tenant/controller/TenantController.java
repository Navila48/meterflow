package com.meterflow.tenant.controller;

import com.meterflow.tenant.dto.TenantRequest;
import com.meterflow.tenant.dto.TenantResponse;
import com.meterflow.tenant.service.TenantService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/tenants")
public class TenantController {
    private final TenantService tenantService;

    @PostMapping
    public ResponseEntity<TenantResponse> createTenant(
            @Valid @RequestBody TenantRequest request) {

        TenantResponse response =
                tenantService.createTenant(request);

        return ResponseEntity
                .created(URI.create(
                        "/api/v1/tenants/" + response.id()
                ))
                .body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TenantResponse> getTenant(
            @PathVariable UUID id) {

        return ResponseEntity.ok(
                tenantService.getTenant(id)
        );
    }

    @GetMapping
    public ResponseEntity<Page<TenantResponse>> getTenants(
            @PageableDefault(
                    size = 20,
                    sort = "createdAt",
                    direction = Sort.Direction.DESC
            ) Pageable pageable) {

        return ResponseEntity.ok(
                tenantService.getTenants(pageable)
        );
    }

    @PostMapping("/{id}/suspension")
    public ResponseEntity<TenantResponse> suspendTenant(
            @PathVariable UUID id) {

        return ResponseEntity.ok(
                tenantService.suspendTenant(id)
        );
    }
}
