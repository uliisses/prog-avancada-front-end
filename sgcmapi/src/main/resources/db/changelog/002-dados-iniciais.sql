--liquibase formatted sql

--changeset sgcm:002-dados-iniciais

SET SESSION FOREIGN_KEY_CHECKS=0;

INSERT INTO `atendimento` (`id`, `data`, `hora`, `status`, `convenio_id`, `paciente_id`, `profissional_id`) VALUES
    (1,'2026-12-07','14:00:00','AGENDADO',1,1,1),
    (2,'2026-12-07','14:30:00','AGENDADO',2,2,2),
    (3,'2026-12-08','14:30:00','AGENDADO',3,3,3),
    (4,'2026-12-08','15:00:00','AGENDADO',1,4,4),
    (5,'2026-12-10','15:00:00','AGENDADO',2,1,1),
    (6,'2026-12-10','16:00:00','AGENDADO',3,2,1),
    (7,'2026-12-11','15:30:00','AGENDADO',1,3,2),
    (8,'2026-12-11','16:30:00','AGENDADO',2,4,2),
    (9,'2026-12-14','17:00:00','AGENDADO',3,5,5),
    (10,'2026-12-14','17:30:00','AGENDADO',1,2,3),
    (11,'2026-12-14','18:00:00','AGENDADO',3,3,1),
    (12,'2026-12-15','17:00:00','AGENDADO',1,3,5),
    (13,'2026-12-15','17:30:00','AGENDADO',1,4,5),
    (14,'2026-12-16','18:00:00','AGENDADO',1,5,5),
    (15,'2026-12-16','18:30:00','AGENDADO',1,1,5),
    (16,'2026-12-17','15:00:00','AGENDADO',1,4,4),
    (17,'2026-12-17','15:00:00','AGENDADO',2,1,1),
    (18,'2026-12-18','16:00:00','AGENDADO',3,2,1),
    (19,'2026-12-18','15:30:00','AGENDADO',1,3,2),
    (20,'2026-12-18','16:30:00','AGENDADO',2,4,2),
    (21,'2026-12-21','14:00:00','AGENDADO',2,5,3),
    (22,'2026-12-21','14:30:00','AGENDADO',3,1,4),
    (23,'2026-12-22','15:00:00','AGENDADO',3,2,5),
    (24,'2026-12-22','16:00:00','AGENDADO',1,3,1),
    (25,'2026-12-23','17:00:00','AGENDADO',2,4,2);

INSERT INTO `convenio` (`id`, `ativo`, `cnpj`, `email`, `nome`, `razao_social`, `representante`, `telefone`) VALUES
    (1,b'1','84.313.741/0001-12','contato@unimedriobranco.com.br','Unimed','Unimed Rio Branco Cooperativa de Trabalho Médico Ltda.','Thayline Figueredo Vaz','(68) 3668-1546'),
    (2,b'1','29.309.127/0001-79','contato@amil.com.br','Amil','AMIL ASSISTENCIA MEDICA INTERNACIONAL S.A.','Davi Faria da Conceição','(11) 3279-3035'),
    (3,b'1','92.693.118/0001-60','contato@bradescosaude.com.br','Bradesco','BRADESCO SAUDE S.A.','Leandra Paes dos Anjos','(21) 2503-0787'),
    (4,b'1','63.554.067/0001-98','contato@hapvida.com.br','Hapvida','HAPVIDA ASSISTENCIA MEDICA S.A.','Renato Borges Cavalcanti','(85) 3878-4000'),
    (5,b'1','01.685.053/0001-56','contato@sulamerica.com.br','SulAmérica','SUL AMERICA COMPANHIA DE SEGURO SAUDE','Patrícia Dumont Fonseca','(21) 2506-3000'),
    (6,b'1','44.649.812/0001-38','contato@notredame.com.br','Notre Dame','NOTRE DAME INTERMEDICA SAUDE S.A.','Marcos Vinícius Teixeira Lima','(11) 3155-2000'),
    (7,b'1','04.540.010/0001-70','contato@portosaude.com.br','Porto Saúde','PORTO SEGURO - SEGURO SAUDE S.A.','Cláudia Resende Machado','(11) 3366-3000'),
    (8,b'1','33.719.485/0001-27','contato@cassi.com.br','CASSI','CAIXA DE ASSISTENCIA DOS FUNCIONARIOS DO BANCO DO BRASIL','Eduardo Santana Braga','(11) 3003-3400'),
    (9,b'1','03.658.432/0001-82','contato@geap.com.br','GEAP','GEAP AUTOGESTAO EM SAUDE','Fernanda Lopes Ribeiro','(14) 2104-7000'),
    (10,b'1','02.725.347/0001-27','contato@careplus.com.br','Care Plus','CARE PLUS MEDICINA ASSISTENCIAL LTDA.','Antônio Carlos Medeiros Neto','(21) 2535-3535');

INSERT INTO `especialidade` (`id`, `nome`) VALUES
    (1,'Cardiologia'),
    (2,'Dermatologia'),
    (3,'Geriatria'),
    (4,'Infectologia'),
    (5,'Pediatria'),
    (6,'Psiquiatria'),
    (7,'Urologia'),
    (8,'Endocrinologia'),
    (9,'Ginecologia'),
    (10,'Neurologia'),
    (11,'Oftalmologia'),
    (12,'Ortopedia'),
    (13,'Otorrinolaringologia'),
    (14,'Pneumologia'),
    (15,'Reumatologia');

INSERT INTO `paciente` (`id`, `cep`, `cidade`, `data_nascimento`, `email`, `endereco`, `estado`, `grupo_sanguineo`, `nome`, `sexo`, `telefone`) VALUES
    (1,'69903-134','Rio Branco','1945-09-28','giulia.bencatel@gmail.com','Rua Cedro, 100 - Parque dos Sabiás','AC','AB_POSITIVO','Giulia Farias Bencatel','F','(68) 98105-2583'),
    (2,'69901-884','Rio Branco','1941-04-22','wallace.soriano@yahoo.com','Travessa Mossoró, 90 - Vitória','AC','B_POSITIVO','Wallace Macedo Inácio Soriano','M','(68) 97431-7722'),
    (3,'69909-060','Rio Branco','1997-06-05','helen.vilar@gmail.com','Rua Adelaide, 50 - Rosa Linda','AC','AB_NEGATIVO','Helen Dutra Vilar','F','(68) 99752-4954'),
    (4,'69911-262','Rio Branco','2009-03-10','mario.branco@uol.com.br','Rua Luiz Galvez, 200 - Conjunto Castelo Branco','AC','O_POSITIVO','Jean Schuenck Amorin','M','(68) 97120-8079'),
    (5,'69980-970','Cruzeiro do Sul','1974-11-14','lucilene.lucas@gmail.com','Rua Rego Barros, 427 - Centro','AC','A_POSITIVO','Lucilene Santos Lucas','F','(68) 99384-3354'),
    (6,'69914-290','Rio Branco','1977-08-09','silvio.passos@gmail.com','Rua Teresina, 213 - Waldemar Maciel','AC','O_POSITIVO','Silvio Abreu Passos','M','(68) 98041-8649'),
    (7,'69907-567','Rio Branco','1959-01-12','laysa.filho@uol.com.br','Rua Lázaro, 114 - Recanto dos Buritis','AC','B_POSITIVO','Laysa Guimarães Filho','F','(68) 97344-6728'),
    (8,'69908-116','Rio Branco','1975-04-17','luiza.cosme@gmail.com','Travessa da Casa de Farinha, 443 - Vila Santa Cecília','AC','AB_POSITIVO','Luiza da Silva Cosme','F','(68) 98241-5978'),
    (9,'69917-540','Rio Branco','1976-07-19','elio.pedroso@uol.com.br','Alameda Garças, 11 - Chácara Ipê','AC','AB_POSITIVO','Elio da Sousa Pedroso','M','(68) 98726-9181'),
    (10,'69906-021','Rio Branco','1987-05-03','ruan.souza@gmail.com','Rua Jasmim, 213 - Areal','AC','B_NEGATIVO','Ruan Alvarenga da Souza','M','(68) 97179-3565'),
    (11,'69900-019','Rio Branco','2012-02-04','maria.carino@gmail.com','Rua Xapuri, 325 - Base','AC','B_POSITIVO','Maria Rosa Reis Carino','F','(68) 98631-1584'),
    (12,'69912-500','Cruzeiro do Sul','1946-09-09','fernanda.chaves@uol.com.br','Rua Tabosa, 129 - Floresta Sul','AC','B_POSITIVO','Fernanda Beatriz Reis Chaves','F','(68) 96734-6577'),
    (13,'69918-026','Rio Branco','1935-04-16','hugo.macedo@uol.com.br','Rua Tijuca, 323 - Conjunto Mascarenhas de Moraes','AC','AB_POSITIVO','Hugo Frossard Macedo','M','(68) 98249-3158'),
    (14,'69912-006','Rio Branco','1969-06-24','sonia.franca@gmail.com','Rua 11 de Dezembro, 340 - Sobral','AC','AB_NEGATIVO','Sonia da Sousa França','F','(68) 98289-2278'),
    (15,'69920-224','Rio Branco','1937-05-08','jhonne.heizelmann@uol.com.br','Rua Josefa Feitosa da Silva, 386 - Distrito Industrial','AC','A_NEGATIVO','Jhonne Marcello Heizelmann','M','(68) 96883-1175'),
    (16,'69902-840','Rio Branco','2006-03-28','iara.valansuela@hotmail.com','Rua Anibal Viana, 362 - Wanderley Dantas','AC','A_NEGATIVO','Iára Spilman Valansuela','F','(68) 99285-5212'),
    (17,'69902-744','Rio Branco','1950-09-01','lilian.portela@yahoo.com','Rua 13 de Maio, 360 - Chico Mendes','AC','O_NEGATIVO','Lilian Consendey Portela','F','(68) 99312-9295'),
    (18,'69901-438','Rio Branco','1968-09-13','isabela.carino@outlook.com','Rua Wilde Viana das Neves Filho, 104 - Conjunto Guiomard Santos','AC','B_POSITIVO','Isabela Bilé Carino','F','(68) 99475-7255'),
    (19,'69921-362','Rio Branco','1948-08-27','gilmara.conceicao@hotmail.com','Rua Maçaranduba, 323 - Alto Alegre','AC','B_POSITIVO','Gilmara Ximenes da Conceição','F','(68) 99165-8169'),
    (20,'69921-001','Rio Branco','2018-07-07','gabrielle.gabrig@uol.com.br','Rua 11, 264 - Raimundo Melo','AC','B_NEGATIVO','Gabrielle de Carvalho Gabrig','F','(68) 99239-2457');

INSERT INTO `profissional` (`id`, `email`, `nome`, `registro_conselho`, `telefone`, `especialidade_id`, `unidade_id`) VALUES
    (1,'monique.nespoli@uol.com.br','Maria Adelia Serravalle Bezerra','CRM/AC 377','(68) 98205-4704',1,1),
    (2,'elielson.andrade@gmail.com','Elielson Silveira Andrade','CRM/AC 455','(68) 98085-4910',1,1),
    (3,'davi.mendes@yahoo.com','Davi Jesus Mendes','CRM/AC 123','(68) 98408-5352',4,3),
    (4,'carla.valle@gmail.com','Carla da Paixão Valle','CRM/AC 234','(68) 98395-5604',3,1),
    (5,'neuza.nobrega@uol.com.br','Neuza Biango Nobrega','CRM/AC 232','(68) 98561-6622',2,2),
    (6,'eva.campelo@gmail.com','Eva Vitorino Campelo','CRM/AC 345','(68) 99368-3962',2,1),
    (7,'carmen.oliveira@gmail.com','Carmen Marins de Oliveira','CRM/AC 782','(68) 98842-4368',2,3),
    (8,'denise.barthon@uol.com.br','Denise Pacheco Barthon','CRM/AC 543','(68) 98860-5446',3,3),
    (9,'vanderlei.mota@gmail.com','Vanderlei Nunes Mota','CRM/AC 323','(68) 98034-7858',4,2),
    (10,'maria.rabelo@uol.com.br','Maria Alice Lopes Rabelo','CRM/AC 189','(68) 99710-6657',5,1),
    (11,'luiz.camelo@yahoo.com','Luiz Feitosa Camelo','CRM/AC 256','(68) 98034-0867',5,3),
    (12,'diogo.vieira@gmail.com','Diogo da Silva Vieira','CRM/AC 654','(68) 98563-9765',6,2),
    (13,'jonas.siqueira@gmail.com','Jonas Biango Siqueira','CRM/AC 621','(68) 96835-5271',7,2),
    (14,'gilson.saraiva@uol.com.br','Gilson Ramos Saraiva','CRM/AC 545','(68) 98664-0836',7,3);

INSERT INTO `unidade` (`id`, `endereco`, `nome`) VALUES
    (1,'Rua Independência, 56 - Conjunto Bela Vista','Bela Vista'),
    (2,'Rua Paulo VI, 100 - Bosque','Bosque'),
    (3,'Rua Rui Barbosa, 252 - Centro','Cruzeiro do Sul'),
    (4,'Alameda Napoli, 87 - Jardim Europa','Jardim Europa'),
    (5,'Rua Montreal, 112 - Conjunto Esperança','Conjunto Esperança'),
    (6,'Rua Orquídeas, 45 - Jardim Primavera','Jardim Primavera'),
    (7,'Rua Diamantina, 230 - Cidade Nova','Cidade Nova'),
    (8,'Rua Leandro Melo, 95 - Xavier Maia','Xavier Maia'),
    (9,'Rua Dom Júlio Matiolli, 290 - Centro','Sena Madureira'),
    (10,'Rua Raimundo Chaar, 180 - Centro','Brasiléia');

INSERT INTO `usuario` (`id`, `ativo`, `nome_completo`, `nome_usuario`, `papel`, `senha`) VALUES
    (1,b'1','Administrador','admin','ROLE_ADMIN','$2a$10$zArhMpAXoIhDRvqmJSPI2uDJbGxoQft9g2LCa.7fBCOXDuqKVC6cS'),
    (2,b'1','Daniel','daniel','ROLE_ADMIN','$2a$10$ZKaOzSH3atFflX/Xs7.w2OqVwGiZNl/FhpPHyLt3AyI7YNaFmnFS2'),
    (3,b'1','Teste','teste','ROLE_ATENDENTE','$2a$10$5yif05ifZBUj1dneF71s6.s14HeAagOpeYWY1RZr1EKOMcf/4xrn2'),
    (4,b'1','Ana','ana','ROLE_ATENDENTE','$2a$10$sYVziCq2UBwpG0Ga1vdxk.zxdw2KOwpQvCO9m1mZrejm3QQi54OOu'),
    (5,b'1','Bruno','bruno','ROLE_ATENDENTE','$2a$10$HtBglYjQHxi9epBog1sJbOGbEU9.OBBaa5udtUfMN3iH4fbgV9dWK'),
    (6,b'1','Cecília','cecilia','ROLE_ADMIN','$2a$10$NUbUEgJaeg.6mgb76UUg8.NNzd.tAPS2lC4kR0AWK.LnY8k4GwPOy'),
    (7,b'1','Diego','diego','ROLE_ATENDENTE','$2a$10$ePfTgeG7b47aJsEi2dzRFOzqgVogGIOxtrlJIfCoy742LViBpqwta'),
    (8,b'1','Elaine','elaine','ROLE_ATENDENTE','$2a$10$nQziR2bvOQTUqVhuc2prY.108kcCZBxGWHpO2cyyDkkI4sQs.LD.G'),
    (9,b'1','Fábio','fabio','ROLE_ATENDENTE','$2a$10$IuURjFqia52adwqNhMA1AeBZWRnwHd7vqWbV30XhXxUKUmC918b2y'),
    (10,b'1','Gabriela','gabriela','ROLE_ATENDENTE','$2a$10$TqEu0TPfL01D/JOtwL1cwO6.a/5sPCpCThc60sX1rhVmKxYCIy0p6'),
    (11,b'1','Heitor','heitor','ROLE_ADMIN','$2a$10$tv8jlD91cHu1HXq9YObBdeDLW0F1tUl3K9Rri2ttI5FraPxOhxnOW'),
    (12,b'1','Irene','irene','ROLE_ATENDENTE','$2a$10$FXz8lGII/OY0Vj3/J/wrjePYbwP1xu1NzgSIYBDw422kxA3Jcy6i.'),
    (13,b'1','Jorge','jorge','ROLE_ATENDENTE','$2a$10$YKNPMpp82RinpNbplA2TK.jAEtc.08w9wCgEsz.t2Gr7Tf47.z0dO'),
    (14,b'1','Karina','karina','ROLE_ATENDENTE','$2a$10$tC1m/ibH9vCMu8E57ioLmujkxgTUCJYNTujW7uHpC1u88RW2KG9BK'),
    (15,b'1','Lucas','lucas','ROLE_ATENDENTE','$2a$10$44HwQDouesz9E9c8b6yqS.s7sGVvuFiCG878pp5bUFV1HF1f.L0wO'),
    (16,b'1','Mariana','mariana','ROLE_ATENDENTE','$2a$10$rXd6QtpEBgOtE06WVa/epO0VGYvB7ngiTGRQfD8MBwzNv.6G84crK'),
    (17,b'1','Nelson','nelson','ROLE_ADMIN','$2a$10$wyjnFrIz4h.T07583401h.Gm98hMgUroTv9Qz1b5otggSwIE.l8b2'),
    (18,b'1','Otávio','otavio','ROLE_ATENDENTE','$2a$10$Z15ZrvOTJEP.lLOkNK4QQuno2UAcWwf8J2N2AmmYg8LQR9Bsu261a'),
    (19,b'1','Priscila','priscila','ROLE_ATENDENTE','$2a$10$bAZ7hL0h4c8IRvNr5sVJw.eeZ4e6TsoMjOLDE6Dncrq30dgTBVDfO'),
    (20,b'1','Rafael','rafael','ROLE_ATENDENTE','$2a$10$Dclrzkc4rlegBvK6dtzCguKDDFUbjWAfzrkZ2ycwW6czxbvl1Kl5u');

SET SESSION FOREIGN_KEY_CHECKS=1;
