-- Criação do banco de dados
CREATE DATABASE IF NOT EXISTS locadora_veiculos;

USE locadora_veiculos;

-- Tabela de clientes
CREATE TABLE IF NOT EXISTS clientes (
    id_cliente INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    cpf CHAR(11) NOT NULL UNIQUE,
    telefone VARCHAR(20) NOT NULL,
    cep CHAR(8) NOT NULL,
    logradouro VARCHAR(150),
    numero VARCHAR(10),
    complemento VARCHAR(100),
    bairro VARCHAR(100),
    cidade VARCHAR(100),
    uf CHAR(2)
);

-- Tabela de veículos
CREATE TABLE IF NOT EXISTS veiculos (
    id_veiculo INT AUTO_INCREMENT PRIMARY KEY,
    marca VARCHAR(50) NOT NULL,
    modelo VARCHAR(100) NOT NULL,
    ano INT NOT NULL,
    placa VARCHAR(7) NOT NULL UNIQUE,
    cor VARCHAR(30),
    valor_diaria DECIMAL(10,2) NOT NULL,
    disponivel BOOLEAN NOT NULL DEFAULT TRUE
);

-- Tabela de locações
CREATE TABLE IF NOT EXISTS locacoes (
    id_locacao INT AUTO_INCREMENT PRIMARY KEY,
    id_cliente INT NOT NULL,
    id_veiculo INT NOT NULL,
    data_inicio DATE NOT NULL,
    data_fim DATE NOT NULL,
    valor_total DECIMAL(10,2) NOT NULL,
    status VARCHAR(20) NOT NULL DEFAULT 'ATIVA',

    CONSTRAINT fk_locacao_cliente
        FOREIGN KEY (id_cliente)
        REFERENCES clientes(id_cliente),

    CONSTRAINT fk_locacao_veiculo
        FOREIGN KEY (id_veiculo)
        REFERENCES veiculos(id_veiculo)
);

-- Criação do usuário da aplicação
CREATE USER IF NOT EXISTS 'locadora'@'localhost' IDENTIFIED BY '';

-- Permissões para acessar o banco
GRANT ALL PRIVILEGES ON locadora_veiculos.*
TO 'locadora'@'localhost';

FLUSH PRIVILEGES;