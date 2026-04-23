-- V01__create_products_table.sql

CREATE TABLE products
(
    id          BIGSERIAL PRIMARY KEY,
    name        VARCHAR(120)             NOT NULL,
    description VARCHAR(500),
    price       NUMERIC(12, 2)           NOT NULL,
    active      BOOLEAN                  NOT NULL,
    created_at  TIMESTAMP WITH TIME ZONE NOT NULL,
    updated_at  TIMESTAMP WITH TIME ZONE NOT NULL
);

CREATE UNIQUE INDEX uk_products_name_lower
    ON products (LOWER(name));