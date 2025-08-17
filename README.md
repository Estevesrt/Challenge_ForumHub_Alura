# ForumHub (Spring Boot)

Challenge da Alura
API REST de tópicos com CRUD, MySQL, JPA, Flyway, validação e autenticação JWT.

## Requisitos
- Java 17+
- Maven 3.9+
- MySQL 8+

## Configuração
Edite `src/main/resources/application.properties` com URL/usuário/senha do seu MySQL e ajuste `jwt.secret`.

Crie o schema no MySQL:
```sql
CREATE DATABASE forumhub CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

## Executar
```bash
mvn spring-boot:run
```

## Autenticação
Usuário de teste (seed via Flyway):
- username: **admin**
- password: **admin123**

Obtenha o token:
```bash
curl -X POST http://localhost:8080/login -H "Content-Type: application/json" -d '{"username":"admin","password":"admin123"}'
```
Use o token nas demais requisições:
```
Authorization: Bearer SEU_TOKEN
```

## Endpoints principais
- POST `/topicos` – cria tópico
- GET `/topicos` – lista tópicos
- GET `/topicos/{id}` – detalha tópico
- PUT `/topicos/{id}` – atualiza tópico
- DELETE `/topicos/{id}` – exclui tópico
