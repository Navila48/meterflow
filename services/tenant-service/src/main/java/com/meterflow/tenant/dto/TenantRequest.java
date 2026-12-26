package com.meterflow.tenant.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record TenantRequest (
        @NotBlank
        @Size(max = 120)
        String name,

        @NotBlank
        @Size(max = 80)
        @Pattern(
                regexp = "^[a-z0-9]+(?:-[a-z0-9]+)*$",
                message = "Slug must contain lowercase letters, numbers or hyphens"
        )
        String slug
){ }
