-- Script de inicialização do banco de dados board
-- Este script será executado automaticamente quando o container MySQL for criado

USE board;

-- Definir timezone
SET time_zone = '-03:00';

-- Configurações de charset
ALTER DATABASE board CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

-- Log de inicialização
SELECT 'Database board inicializado com sucesso!' as status;
