# Board Project - Sistema de Gerenciamento de Quadros Kanban

## 📋 Sobre o Projeto

O Board Project é um sistema de gerenciamento de quadros Kanban desenvolvido em Java que permite criar e gerenciar boards, colunas, cards e bloqueios. O sistema utiliza uma arquitetura em camadas com persistência em banco de dados MySQL e interface de linha de comando.

### 🏗️ Arquitetura do Sistema

O projeto segue uma arquitetura em camadas bem definida:

```
src/main/java/br/com/dio/
├── Main.java                    # Ponto de entrada da aplicação
├── dto/                        # Data Transfer Objects
│   ├── BoardColumnDTO.java     # DTO para colunas do board
│   ├── BoardColumnInfoDTO.java # DTO com informações da coluna
│   ├── BoardDetailsDTO.java    # DTO com detalhes do board
│   └── CardDetailsDTO.java     # DTO com detalhes do card
├── exception/                  # Exceções customizadas
│   ├── CardBlockedException.java    # Card bloqueado
│   ├── CardFinishedException.java   # Card finalizado
│   └── EntityNotFoundException.java # Entidade não encontrada
├── persistence/               # Camada de persistência
│   ├── config/               # Configurações de conexão
│   ├── converter/            # Conversores de dados
│   ├── dao/                  # Data Access Objects
│   ├── entity/               # Entidades do banco
│   └── migration/            # Estratégias de migração
├── service/                  # Regras de negócio
└── ui/                      # Interface do usuário
```

### 🗄️ Modelo de Dados

O sistema possui as seguintes entidades principais:

**BOARDS** - Quadros Kanban
- `id`: Identificador único
- `name`: Nome do board

**BOARDS_COLUMNS** - Colunas dos boards
- `id`: Identificador único
- `name`: Nome da coluna
- `order`: Ordem da coluna no board
- `kind`: Tipo da coluna (TODO, DOING, DONE)
- `board_id`: Referência ao board

**CARDS** - Cards/tarefas
- `id`: Identificador único
- `title`: Título do card
- `description`: Descrição do card
- `board_column_id`: Referência à coluna

**BLOCKS** - Bloqueios de cards
- `id`: Identificador único
- `blocked_at`: Data/hora do bloqueio
- `block_reason`: Motivo do bloqueio
- `unblocked_at`: Data/hora do desbloqueio
- `unblock_reason`: Motivo do desbloqueio
- `card_id`: Referência ao card

### 🚀 Funcionalidades

#### 📊 Gerenciamento de Boards
- ✅ Criar novos boards
- ✅ Listar boards existentes
- ✅ Selecionar board para trabalhar
- ✅ Excluir boards

#### 📝 Gerenciamento de Colunas
- ✅ Criar colunas personalizadas
- ✅ Definir tipos de coluna (TODO, DOING, DONE)
- ✅ Ordenação de colunas
- ✅ Visualizar estrutura do board

#### 🎯 Gerenciamento de Cards
- ✅ Criar cards com título e descrição
- ✅ Mover cards entre colunas
- ✅ Visualizar detalhes dos cards
- ✅ Excluir cards

#### 🚫 Sistema de Bloqueios
- ✅ Bloquear cards com motivo
- ✅ Desbloquear cards
- ✅ Histórico de bloqueios
- ✅ Controle de cards finalizados

## 🛠️ Configuração do Ambiente

### Pré-requisitos
- Docker e Docker Compose instalados
- Java 21
- Gradle

### 🐳 Executando o Banco de Dados

1. **Iniciar o banco de dados MySQL:**
   ```bash
   docker-compose up -d
   ```

2. **Verificar se o container está rodando:**
   ```bash
   docker-compose ps
   ```

3. **Parar o banco de dados:**
   ```bash
   docker-compose down
   ```

4. **Parar e remover volumes (limpar dados):**
   ```bash
   docker-compose down -v
   ```

### 🔄 Executando Migrações do Liquibase

1. **Executar todas as migrações:**
   ```bash
   ./gradlew update
   ```

2. **Ver status das migrações:**
   ```bash
   ./gradlew status
   ```

3. **Fazer rollback:**
   ```bash
   ./gradlew rollbackCount -PliquibaseCommandValue=1
   ```

### ⚙️ Configuração do Banco

- **Host:** localhost
- **Porta:** 3307
- **Banco:** board
- **Usuário:** board
- **Senha:** board
- **Root Password:** root

## 🚀 Como Executar

### Método Rápido (Scripts de Desenvolvimento)

**Windows:**
```bash
# Iniciar ambiente completo
start-dev.bat

# Parar ambiente
stop-dev.bat
```

**Linux/Mac:**
```bash
# Iniciar ambiente completo
chmod +x start-dev.sh
./start-dev.sh

# Parar ambiente
docker-compose down
```

### Método Manual

1. **Inicie o banco de dados:**
   ```bash
   docker-compose up -d
   ```

2. **Execute as migrações:**
   ```bash
   ./gradlew update
   ```

3. **Compile o projeto:**
   ```bash
   ./gradlew build
   ```

4. **Execute a aplicação:**
   ```bash
   ./gradlew run
   ```

## 📱 Como Usar a Aplicação

### Menu Principal
Ao iniciar a aplicação, você verá:
```
Bem vindo ao gerenciador de boards, escolha a opção desejada
1 - Criar um novo board
2 - Selecionar um board existente
3 - Excluir um board
4 - Sair
```

### Fluxo de Trabalho Típico

1. **Criar um Board:**
   - Escolha opção 1
   - Digite um nome para o board
   - O sistema criará automaticamente colunas padrão (TODO, DOING, DONE)

2. **Trabalhar com um Board:**
   - Escolha opção 2
   - Selecione um board da lista
   - No menu do board você pode:
     - Visualizar o board e seus cards
     - Adicionar novos cards
     - Mover cards entre colunas
     - Bloquear/desbloquear cards
     - Finalizar cards

3. **Gerenciar Cards:**
   - Adicione cards com título e descrição
   - Mova cards através das colunas conforme o progresso
   - Bloqueie cards quando necessário (ex: aguardando dependência)
   - Finalize cards na coluna DONE

### Regras de Negócio

- ⚠️ **Cards bloqueados não podem ser movidos**
- ⚠️ **Cards finalizados não podem ser editados**
- ✅ **Apenas a coluna DONE pode finalizar cards**
- ✅ **Cards podem ser desbloqueados a qualquer momento**

## 🔧 Desenvolvimento

### Estrutura de Testes
```bash
# Executar todos os testes
./gradlew test

# Executar testes específicos
./gradlew test --tests "ClassName"
```

### Logs do Sistema

**Logs do banco de dados:**
```bash
docker-compose logs -f mysql
```

**Logs do Liquibase:**
- Arquivo: `liquibase.log`
- Localização: raiz do projeto

### Comandos Úteis do Liquibase

```bash
# Ver SQL que seria executado
./gradlew updateSql

# Gerar documentação do banco
./gradlew dbDoc

# Validar changesets
./gradlew validate
```

## 🧪 Testando a Aplicação

Para testar rapidamente se tudo está funcionando:

1. Execute `start-dev.bat` (Windows) ou `./start-dev.sh` (Linux/Mac)
2. Execute `./gradlew run` em um terminal separado
3. Crie um board de teste
4. Adicione alguns cards
5. Teste o movimento entre colunas

## 🐛 Troubleshooting

### Problemas Comuns

**Docker não inicia:**
- Verifique se o Docker Desktop está rodando
- Verifique se a porta 3307 está disponível

**Erro de conexão com banco:**
- Aguarde alguns segundos após iniciar o container
- Verifique se as migrações foram executadas

**Aplicação não encontra classes:**
- Execute `./gradlew clean build`
- Verifique se está usando Java 21

**Porta 3307 em uso:**
- Altere a porta no `docker-compose.yml`
- Atualize a configuração em `ConnectionConfig.java`
- Atualize a configuração do Liquibase no `build.gradle.kts`

## 📄 Licença

Este projeto foi desenvolvido como parte do bootcamp Santander Backend Java (DIO).

---

**Desenvolvido com ❤️ usando Java, MySQL, Docker e Liquibase**
