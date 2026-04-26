-- V01__create_products_table

CREATE TABLE products
(
    id          BIGSERIAL PRIMARY KEY,
    name        VARCHAR(120)             NOT NULL,
    description VARCHAR(500),
    price       NUMERIC(12, 2)           NOT NULL,
    active      BOOLEAN                  NOT NULL,
    company_id  BIGINT                   NOT NULL,
    created_at  TIMESTAMP WITH TIME ZONE NOT NULL,
    updated_at  TIMESTAMP WITH TIME ZONE NOT NULL
);

CREATE UNIQUE INDEX uk_products_name_lower
    ON products (LOWER(name));