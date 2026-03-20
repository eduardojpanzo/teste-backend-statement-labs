-- Script informativo: o schema é gerido pelo Hibernate (ddl-auto=update)
-- Este ficheiro serve apenas para referência da estrutura esperada.

-- Tabela de vagas
CREATE TABLE IF NOT EXISTS spots (
    number  INTEGER      PRIMARY KEY,
    status  VARCHAR(10)  NOT NULL DEFAULT 'AVAILABLE'
);

-- Tabela de tickets
CREATE TABLE IF NOT EXISTS tickets (
    id            VARCHAR(36)    PRIMARY KEY,
    license_plate VARCHAR(20)    NOT NULL,
    spot_number   INTEGER        NOT NULL,
    check_in_time TIMESTAMP      NOT NULL,
    check_out_time TIMESTAMP,
    total_fare    DECIMAL(10, 2),
    status        VARCHAR(10)    NOT NULL DEFAULT 'ACTIVE'
);