-- V04__create_companies_table

CREATE TABLE companies
(
    id                   BIGSERIAL PRIMARY KEY,
    name                 VARCHAR(150)             NOT NULL,
    document             VARCHAR(20)              NOT NULL UNIQUE,
    plan                 VARCHAR(20)              NOT NULL,
    billing_type         VARCHAR(20)              NOT NULL,
    status               VARCHAR(20)              NOT NULL,
    trial_ends_at        TIMESTAMP WITH TIME ZONE,
    subscription_ends_at TIMESTAMP WITH TIME ZONE,
    created_at           TIMESTAMP WITH TIME ZONE NOT NULL,
    updated_at           TIMESTAMP WITH TIME ZONE NOT NULL
);