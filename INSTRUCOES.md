# 🅿️ Parking Management System

Sistema backend para gerenciamento de estacionamento desenvolvido como
desafio técnico para a vaga de Desenvolvedor Backend na **Statement Labs**.

---

## 🏗️ Arquitectura

O projecto segue **Clean Architecture** combinada com **DDD (Domain-Driven Design)**.
As dependências apontam sempre para dentro — o Domain não conhece ninguém.

```
parking/
├── domain/          → Núcleo puro: entidades, value objects, interfaces
├── application/     → Use cases e DTOs de orquestração
├── infrastructure/  → JPA, PostgreSQL, Spring, Docker
└── presentation/    → Controllers REST, DTOs HTTP, Swagger, Error Handler
```

### Fluxo de dependências

```
Presentation  →  Application  →  Domain
Infrastructure →  Application  →  Domain
```

### Decisões arquitecturais relevantes

| Decisão                       | Justificação                                          |
| ----------------------------- | ----------------------------------------------------- |
| Domain sem Spring             | Testável em isolamento, sem contexto Spring           |
| Adapter Pattern               | Infrastructure implementa contratos do Domain         |
| Use Cases sem `@Service`      | Application é Java puro — Spring só na Infrastructure |
| Records para Commands/Results | Imutabilidade garantida, sem boilerplate              |
| Envelope `ApiResponse<T>`     | Respostas HTTP consistentes em toda a API             |

---

## 🛠️ Stack Tecnológica

| Camada          | Tecnologia                      |
| --------------- | ------------------------------- |
| Linguagem       | Java 17                         |
| Framework       | Spring Boot 3.2                 |
| Build           | Gradle                          |
| Persistência    | Spring Data JPA + PostgreSQL 15 |
| Containerização | Docker + Docker Compose         |
| Documentação    | Swagger / SpringDoc OpenAPI 2.x |
| Testes          | JUnit 5 + Mockito               |

---

## ⚙️ Pré-requisitos

- Java 17+
- Docker e Docker Compose
- Gradle (ou usar o wrapper `./gradlew`)

---

## 🚀 Como executar

### 1. Clonar o repositório

```bash
git clone https://github.com/eduardojpanzo/teste-backend-statement-labs.git
cd teste-backend-statement-labs
```

### 2. Criar a .env

criar um arquivo .env na raiz do projecto e segue o modelo do arquivo .env.example

### 3. Iniciar a base de dados

```bash
docker-compose up -d
```

Verifica que o container está activo:

```bash
docker ps
# parking_db   Up
```

### 4. Correr a aplicação

```bash
export DB_NAME=parking_db
export DB_USER=user_name
export DB_PASSWORD=parking_dbpassword
./gradlew bootRun
```

A aplicação estará disponível em:

```bash
http://localhost:8080
```

Na primeira execução, as **50 vagas** são criadas automaticamente. Vês nos logs:

```bash
✅ 50 vagas inicializadas com sucesso.
```

#### Check-in

```bash
curl -X POST http://localhost:8080/api/parking/check-in \
  -H "Content-Type: application/json" \
  -d '{"licensePlate": "ABC-1234"}'
```

#### Check-out por matrícula

```bash
curl -X POST http://localhost:8080/api/parking/check-out \
  -H "Content-Type: application/json" \
  -d '{"identifier": "ABC-1234"}'
```

#### Vagas disponíveis

```bash
curl http://localhost:8080/api/parking/spots/available
```

#### Veículos activos

```bash
curl http://localhost:8080/api/parking/active
```

#### Histórico

```bash
curl http://localhost:8080/api/parking/history
```

### 4. Aceder à documentação Swagger

```bash
http://localhost:8080/swagger-ui.html
```

---

## 🧪 Executar os Testes

```bash
# Todos os testes
./gradlew test

# Com relatório detalhado
./gradlew test --info

# Relatório HTML gerado em:
# build/reports/tests/test/index.html
```

### Cobertura de testes

| Suite                              | Testes | Tipo                 |
| ---------------------------------- | ------ | -------------------- |
| `FareCalculatorTest`               | 8      | Unitário — TDD       |
| `SpotTest`                         | 5      | Unitário — TDD       |
| `TicketTest`                       | 5      | Unitário — TDD       |
| `CheckInUseCaseTest`               | 3      | Unitário — Mockito   |
| `CheckOutUseCaseTest`              | 3      | Unitário — Mockito   |
| `ParkingControllerIntegrationTest` | 7      | Integração — MockMvc |
| **Total**                          | **31** |                      |

---

## 📐 Regras de Negócio

### Cálculo de Tarifa

| Período           | Tarifa                                 |
| ----------------- | -------------------------------------- |
| Primeiras 6 horas | 300 Kz / hora (proporcional)           |
| Após 6 horas      | 200 Kz / hora adicional (proporcional) |

**Exemplos:**

| Tempo      | Cálculo               | Total    |
| ---------- | --------------------- | -------- |
| 1 hora     | 1 × 300               | 300 Kz   |
| 6 horas    | 6 × 300               | 1.800 Kz |
| 8 horas    | (6 × 300) + (2 × 200) | 2.200 Kz |
| 10 horas   | (6 × 300) + (4 × 200) | 2.600 Kz |
| 30 minutos | 0.5 × 300             | 150 Kz   |

### Vagas

- O estacionamento tem **50 vagas fixas** (numeradas de 1 a 50)
- A atribuição de vaga é **automática** no check-in
- A vaga é **libertada automaticamente** no check-out

---

## 🔌 Endpoints da API

| Método | Endpoint                       | Descrição             | Status      |
| ------ | ------------------------------ | --------------------- | ----------- |
| `POST` | `/api/parking/check-in`        | Registar entrada      | 201 Created |
| `POST` | `/api/parking/check-out`       | Registar saída        | 200 OK      |
| `GET`  | `/api/parking/spots`           | Listar todas as vagas | 200 OK      |
| `GET`  | `/api/parking/spots/available` | Vagas disponíveis     | 200 OK      |
| `GET`  | `/api/parking/active`          | Veículos estacionados | 200 OK      |
| `GET`  | `/api/parking/history`         | Histórico de estadias | 200 OK      |

### Códigos de erro

| HTTP Status | Situação                                 |
| ----------- | ---------------------------------------- |
| 400         | Dados de entrada inválidos               |
| 404         | Ticket não encontrado                    |
| 409         | Sem vagas disponíveis / Estado inválido  |
| 500         | Erro interno (sem exposição de detalhes) |

---

## 🐳 Docker

````bash
# Iniciar base de dados
docker-compose up -d

# Parar base de dados
docker-compose down

# Parar e remover volumes (reset total)
docker-compose down -v

# Ver logs da base de dados
docker logs parking_db -f
```
````
