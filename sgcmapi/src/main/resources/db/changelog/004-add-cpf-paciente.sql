-- liquibase formatted sql

-- changeset WebAcademy:1795568119013-1 splitStatements:false
ALTER TABLE paciente ADD cpf VARCHAR(255) NULL;

-- changeset WebAcademy:1795568119013-2 splitStatements:false
ALTER TABLE paciente ADD CONSTRAINT UC_PACIENTECPF_COL UNIQUE (cpf);
