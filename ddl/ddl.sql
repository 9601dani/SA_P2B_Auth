-- Extensiones necesarias
CREATE EXTENSION IF NOT EXISTS "uuid-ossp";

CREATE SCHEMA identity;

CREATE TABLE identity.roleDomainEntity (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(50) UNIQUE NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP
);

CREATE TABLE identity.user (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    password TEXT NOT NULL,
    email VARCHAR(100) NOT NULL,
    full_name VARCHAR(150) NOT NULL,
    role_id BIGINT NOT NULL references identity.roleDomainEntity(id),
    status BOOLEAN DEFAULT true,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP
);



