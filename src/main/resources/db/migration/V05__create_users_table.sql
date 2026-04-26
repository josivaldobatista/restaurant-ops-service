-- V05__create_users_table.sql

CREATE TABLE users
(
    id            BIGSERIAL PRIMARY KEY,
    company_id    BIGINT                   NOT NULL,
    name          VARCHAR(120)             NOT NULL,
    email         VARCHAR(150)             NOT NULL UNIQUE,
    password_hash VARCHAR(255)             NOT NULL,
    role          VARCHAR(30)              NOT NULL,
    active        BOOLEAN                  NOT NULL,
    created_at    TIMESTAMP WITH TIME ZONE NOT NULL,
    updated_at    TIMESTAMP WITH TIME ZONE NOT NULL,

    CONSTRAINT fk_users_company
        FOREIGN KEY (company_id)
            REFERENCES companies (id)
);