CREATE TABLE tenants
(
    id         UUID PRIMARY KEY,
    name       VARCHAR(120) NOT NULL,
    slug       VARCHAR(80) NOT NULL,
    status     VARCHAR(20) NOT NULL,
    created_at TIMESTAMPTZ NOT NULL,

    CONSTRAINT uk_tenants_slug UNIQUE (slug)
);

CREATE INDEX idx_tenants_status
    ON tenants(status);
