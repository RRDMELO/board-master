#!/bin/bash

echo "Iniciando banco de dados MySQL..."
docker-compose up -d

echo "Aguardando o banco ficar disponível..."
sleep 10

echo "Executando migrações do Liquibase..."
./gradlew liquibaseUpdate

echo ""
echo "========================================"
echo "Ambiente configurado com sucesso!"
echo "========================================"
echo "Banco de dados: jdbc:mysql://localhost:3306/board"
echo "Usuário: board"
echo "Senha: board"
echo "========================================"
