--liquibase formatted sql

--changeset sgcm:003-add-observacoes-atendimento

ALTER TABLE atendimento ADD COLUMN observacoes VARCHAR(255);
