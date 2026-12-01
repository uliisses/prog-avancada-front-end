--liquibase formatted sql

--changeset sgcm:001-criar-tabelas

CREATE TABLE `especialidade` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `nome` varchar(255) NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `UKrpkedtjcgmd2qw3euipqv5fhu` (`nome`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

CREATE TABLE `unidade` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `endereco` varchar(255) DEFAULT NULL,
  `nome` varchar(255) NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `UKqb849dysiaug9hm77b9puawvp` (`nome`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

CREATE TABLE `convenio` (
  `ativo` bit(1) NOT NULL,
  `id` bigint NOT NULL AUTO_INCREMENT,
  `cnpj` varchar(255) NOT NULL,
  `email` varchar(255) NOT NULL,
  `nome` varchar(255) NOT NULL,
  `razao_social` varchar(255) NOT NULL,
  `representante` varchar(255) NOT NULL,
  `telefone` varchar(255) NOT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

CREATE TABLE `paciente` (
  `data_nascimento` date NOT NULL,
  `id` bigint NOT NULL AUTO_INCREMENT,
  `cep` varchar(255) DEFAULT NULL,
  `cidade` varchar(255) DEFAULT NULL,
  `email` varchar(255) DEFAULT NULL,
  `endereco` varchar(255) DEFAULT NULL,
  `estado` varchar(255) DEFAULT NULL,
  `nome` varchar(255) NOT NULL,
  `telefone` varchar(255) NOT NULL,
  `grupo_sanguineo` enum('AB_NEGATIVO','AB_POSITIVO','A_NEGATIVO','A_POSITIVO','B_NEGATIVO','B_POSITIVO','O_NEGATIVO','O_POSITIVO') DEFAULT NULL,
  `sexo` enum('F','M') NOT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

CREATE TABLE `usuario` (
  `ativo` bit(1) NOT NULL,
  `id` bigint NOT NULL AUTO_INCREMENT,
  `nome_completo` varchar(255) DEFAULT NULL,
  `nome_usuario` varchar(255) NOT NULL,
  `senha` varchar(255) NOT NULL,
  `papel` enum('ROLE_ADMIN','ROLE_ATENDENTE') NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `UKoieu9u1g4ltrbbqf8rrvb0ldc` (`nome_usuario`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

CREATE TABLE `profissional` (
  `especialidade_id` bigint NOT NULL,
  `id` bigint NOT NULL AUTO_INCREMENT,
  `unidade_id` bigint NOT NULL,
  `email` varchar(255) NOT NULL,
  `nome` varchar(255) NOT NULL,
  `registro_conselho` varchar(255) NOT NULL,
  `telefone` varchar(255) NOT NULL,
  PRIMARY KEY (`id`),
  KEY `FKa33m0fssxm8nxjrhnj3mfyj8k` (`especialidade_id`),
  KEY `FKlci5vfb7ppbpvgiuqohv0l547` (`unidade_id`),
  CONSTRAINT `FKa33m0fssxm8nxjrhnj3mfyj8k` FOREIGN KEY (`especialidade_id`) REFERENCES `especialidade` (`id`),
  CONSTRAINT `FKlci5vfb7ppbpvgiuqohv0l547` FOREIGN KEY (`unidade_id`) REFERENCES `unidade` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

CREATE TABLE `atendimento` (
  `data` date NOT NULL,
  `hora` time NOT NULL,
  `convenio_id` bigint DEFAULT NULL,
  `id` bigint NOT NULL AUTO_INCREMENT,
  `paciente_id` bigint NOT NULL,
  `profissional_id` bigint NOT NULL,
  `status` enum('AGENDADO','ATENDIMENTO','CANCELADO','CHEGADA','CONFIRMADO','ENCERRADO') NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `UKnwqyc4uo0umm09hoaovd3ghi` (`data`,`hora`,`paciente_id`),
  UNIQUE KEY `UK7sd95707nv8e3x3lb130ghium` (`data`,`hora`,`profissional_id`),
  KEY `FKkkkeimeckybbwui9hyn5systj` (`convenio_id`),
  KEY `FK5otidx5k8xbj2jv2lp1ie76n6` (`paciente_id`),
  KEY `FKloa22djbikwfwlpm6es9u7qvv` (`profissional_id`),
  CONSTRAINT `FK5otidx5k8xbj2jv2lp1ie76n6` FOREIGN KEY (`paciente_id`) REFERENCES `paciente` (`id`),
  CONSTRAINT `FKkkkeimeckybbwui9hyn5systj` FOREIGN KEY (`convenio_id`) REFERENCES `convenio` (`id`),
  CONSTRAINT `FKloa22djbikwfwlpm6es9u7qvv` FOREIGN KEY (`profissional_id`) REFERENCES `profissional` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
