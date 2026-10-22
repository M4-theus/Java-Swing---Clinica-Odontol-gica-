-- SCRIPT FINAL: CLINICA ODONTOLOGICA


DROP DATABASE IF EXISTS clinicaodontologica;

-- 1. Criação do Novo Banco
CREATE DATABASE clinicaodontologica CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

-- 2. Configuração do Usuário
DROP USER IF EXISTS 'oprojeto_user'@'localhost';
CREATE USER 'oprojeto_user'@'localhost' IDENTIFIED BY 'OProjeto@2025';
GRANT ALL PRIVILEGES ON clinicaodontologica.* TO 'oprojeto_user'@'localhost';
FLUSH PRIVILEGES;

USE clinicaodontologica;

-- CRIAÇÃO DAS TABELAS

-- Tabela Usuário
CREATE TABLE usuario (
    IdUsuario INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    username VARCHAR(50) NOT NULL UNIQUE,
    senha_hash TEXT NOT NULL, 
    ativo TINYINT(1) NOT NULL DEFAULT 1,
    criado_em TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- Tabela Especialidade
CREATE TABLE especialidade (
    IdEspecialidade INT AUTO_INCREMENT PRIMARY KEY,
    NomeEspecialidade VARCHAR(100) NOT NULL UNIQUE,
    descricao VARCHAR(255)
);

-- Tabela Dentista
CREATE TABLE dentista (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(120) NOT NULL,
    email VARCHAR(100),
    valor_consulta DECIMAL(10,2) NOT NULL,
    cro INT NOT NULL UNIQUE,
    especialidade_id INT NOT NULL,
    cpf VARCHAR(14),
    criado_em TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    
    CONSTRAINT fk_dentista_especialidade FOREIGN KEY (especialidade_id)
    REFERENCES especialidade(IdEspecialidade) ON UPDATE CASCADE ON DELETE RESTRICT
);


-- INSERÇÃO DE DADOS

INSERT INTO usuario (nome, username, senha_hash, ativo) 
VALUES ('Administrador', 'admin', SHA2('123456', 256), 1);

INSERT INTO especialidade (NomeEspecialidade, descricao) VALUES 
('Clínica Geral', 'Procedimentos básicos'),
('Ortodontia', 'Aparelhos e correção'),
('Implantodontia', 'Implantes'),
('Endodontia', 'Canal');

INSERT INTO dentista (nome, email, valor_consulta, cro, especialidade_id, cpf) VALUES 
('Dr. Roberto Carlos', 'roberto@clinica.com', 150.00, 12345, 1, '111.222.333-44'),
('Dra. Fernanda Silva', 'fernanda@clinica.com', 250.00, 54321, 2, '555.666.777-88');

SELECT * FROM dentista;