-- ============================================
-- ScanTech - Script de criação do banco de dados
-- ============================================

CREATE DATABASE IF NOT EXISTS scantech
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE scantech;

-- As tabelas abaixo são criadas automaticamente pelo Hibernate
-- (spring.jpa.hibernate.ddl-auto=update), mas seguem aqui como referência.

CREATE TABLE IF NOT EXISTS usuarios (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE,
    senha VARCHAR(255) NOT NULL,
    perfil VARCHAR(30) NOT NULL
);

CREATE TABLE IF NOT EXISTS equipamentos (
    id INT AUTO_INCREMENT PRIMARY KEY,
    hostname VARCHAR(100) NOT NULL,
    ip VARCHAR(50),
    sistema VARCHAR(50),
    status VARCHAR(30) NOT NULL,
    cpu_uso DOUBLE,
    ram_uso DOUBLE,
    disco_uso DOUBLE
);

CREATE TABLE IF NOT EXISTS alertas (
    id INT AUTO_INCREMENT PRIMARY KEY,
    equipamento_id INT NOT NULL,
    descricao TEXT,
    severidade VARCHAR(20),
    data_alerta DATETIME,
    resolvido BOOLEAN DEFAULT FALSE,
    FOREIGN KEY (equipamento_id) REFERENCES equipamentos(id)
);

-- ============================================
-- Dados de exemplo
-- ============================================

-- Usuário admin (senha: "admin123" -> deve ser cadastrado via /api/auth/registrar
-- para que a senha seja gerada com BCrypt corretamente. O insert abaixo é apenas
-- ilustrativo e NÃO deve ser usado para login, pois o hash não corresponde.)

-- Equipamentos de exemplo
INSERT INTO equipamentos (hostname, ip, sistema, status, cpu_uso, ram_uso, disco_uso) VALUES
('SRV-PRINCIPAL', '192.168.0.10', 'Ubuntu Server 22.04', 'ONLINE', 45.0, 62.0, 78.0),
('PC-RECEPCAO', '192.168.0.21', 'Windows 11', 'ONLINE', 22.0, 40.0, 55.0),
('PC-FINANCEIRO', '192.168.0.22', 'Windows 11', 'ATENCAO', 89.0, 92.0, 98.0),
('IMPRESSORA-01', '192.168.0.30', 'N/A', 'ONLINE', NULL, NULL, NULL),
('SRV-BACKUP', '192.168.0.11', 'Ubuntu Server 22.04', 'OFFLINE', NULL, NULL, NULL);

-- Alertas de exemplo
INSERT INTO alertas (equipamento_id, descricao, severidade, data_alerta, resolvido) VALUES
(3, 'Uso de disco acima de 95%. Risco de falha no sistema.', 'CRITICO', NOW(), FALSE),
(3, 'Uso de memória RAM acima de 90%.', 'ATENCAO', NOW(), FALSE),
(5, 'Servidor de backup não responde ao ping.', 'CRITICO', NOW(), FALSE);
