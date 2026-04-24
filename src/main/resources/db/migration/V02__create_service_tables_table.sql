-- V02__create_service_tables_table

CREATE TABLE service_tables
(
    id           BIGSERIAL PRIMARY KEY,
    table_number INTEGER                  NOT NULL,
    capacity     INTEGER                  NOT NULL,
    status       VARCHAR(20)              NOT NULL,
    created_at   TIMESTAMP WITH TIME ZONE NOT NULL,
    updated_at   TIMESTAMP WITH TIME ZONE NOT NULL
);

CREATE UNIQUE INDEX uk_service_tables_table_number
    ON service_tables (table_number);