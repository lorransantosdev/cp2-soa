# Class Meeting - API de Gerenciamento de Salas e Reservas

Projeto em Java Spring Boot para gerenciar salas de reunião e reservas com autenticação JWT, H2 em memória, Swagger, cache e testes.

Nome: <SEU_NOME_AQUI>
RM: <SEU_RM_AQUI>

## Tecnologias
- Java 17+
- Spring Boot
- Spring Security (JWT)
- H2 Database (em memória)
- Spring Data JPA
- Spring Cache
- Springdoc / Swagger UI
- JJWT

## Como executar

1. Build com Maven:

```powershell
mvn clean package
```

2. Rodar a aplicação:

```powershell
mvn spring-boot:run
```

A aplicação roda por padrão em `http://localhost:8080`.

## Endpoints principais

- POST /auth/login
  - body: { "username": "admin", "password": "admin123" }
  - retorna token JWT

- Rooms (/v1/room)
  - POST /v1/room — criar sala
  - GET /v1/room?page=0&size=10 — listar salas paginado
  - GET /v1/room/{id} — buscar por id
  - PUT /v1/room/{id} — atualizar
  - DELETE /v1/room/{id} — remover

- Reserves (/v1/reserve)
  - POST /v1/reserve — criar reserva
  - GET /v1/reserve?page=0&size=10 — listar reservas
  - DELETE /v1/reserve/{id} — cancelar reserva
  - GET /v1/reserve/by-room/{roomId} — listar por sala

## Credenciais de teste (in-memory)
- professor / 123456 (ROLE_PROF)
- admin / admin123 (ROLE_ADMIN)

## Swagger
A UI do Swagger está disponível em: `http://localhost:8080/swagger-ui/index.html`

## H2 Console
Console do H2: `http://localhost:8080/h2-console` (JDBC URL: `jdbc:h2:mem:reserva`)

## Testes
Rode os testes com:

```powershell
mvn test
```

## Observações
- Substitua `Nome` e `RM` no topo do README pelos seus dados.
- Token JWT deve ser enviado no header `Authorization: Bearer <token>` para acessar endpoints protegidos.

***

Boa sorte! Se quiser, eu posso também criar um repositório no GitHub e enviar os arquivos para lá (preciso de permissão/URL).
