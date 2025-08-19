@echo off
echo Iniciando banco de dados MySQL...
docker-compose up -d

echo Aguardando o banco ficar disponível...
timeout /t 10 /nobreak > nul

echo Executando migrações do Liquibase...
gradlew.bat liquibaseUpdate

echo.
echo ========================================
echo Ambiente configurado com sucesso!
echo ========================================
echo Banco de dados: jdbc:mysql://localhost:3306/board
echo Usuário: board
echo Senha: board
echo ========================================
