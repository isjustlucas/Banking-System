# Banking System — Versão 1

API REST desenvolvida com Java e Spring Boot para gerenciamento básico de contas bancárias.

## Funcionalidades

- Criar uma conta informando o nome do titular.
- Consultar os dados e o saldo de uma conta pelo ID.
- Atualizar o nome do titular de uma conta existente.
- Depositar valores em uma conta existente.
- Sacar valores de uma conta existente.
- Excluir uma conta pelo ID (quando o saldo for zero).
- Retornar erros apropriados para operações inválidas.

## Tecnologias

- Java 25
- Spring Boot 4.2.0
- Spring Web
- Spring Data JPA
- Spring Boot Actuator
- Springdoc OpenAPI (Swagger UI)
- Lombok
- H2 Database
- Maven

## Arquitetura

O projeto utiliza as seguintes camadas:

- `entity`: representa a conta bancária e suas regras financeiras.
- `repository`: realiza a comunicação entre a aplicação e o banco de dados.
- `service`: centraliza as operações do sistema.
- `controller`: expõe os endpoints da API.
- `dto`: representa os dados recebidos nas requisições.
- `exceptions`: contém exceções de negócio e o tratamento global de erros.

- UML
  <img width="2060" height="2440" alt="UML" src="https://github.com/user-attachments/assets/3906450a-6603-476e-af36-c48892a3d33d" />


## Regras de negócio

### Criação da conta

- O nome do titular é obrigatório.
- Cada nova conta recebe um ID gerado automaticamente.
- O saldo inicial é `0.00`.

### Atualização da conta

- O novo nome do titular é obrigatório (não pode ser vazio ou em branco).
- A conta precisa existir.

### Depósito

- O valor deve ser maior que zero.
- A conta precisa existir.

### Saque

- O valor deve ser maior que zero.
- A conta precisa existir.
- O valor não pode superar o saldo disponível.

### Exclusão da conta

- A conta precisa existir.
- O saldo da conta deve ser igual a zero.

## Executando o projeto

Na raiz do projeto, execute no Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

A API ficará disponível em:

```text
http://localhost:8080
```

A documentação interativa (Swagger UI) pode ser acessada em:

```text
http://localhost:8080/swagger-ui/index.html
```

## Endpoints

### Criar conta

```http
POST /accounts
Content-Type: application/json

{
  "holder": "Lucas"
}
```

Resposta esperada: `201 Created`.

### Consultar conta

```http
GET /accounts/{id}
```

Substitua `{id}` pelo identificador da conta.

Resposta esperada: `200 OK`.

### Realizar depósito

```http
POST /accounts/{id}/deposit
Content-Type: application/json

{
  "amount": 100.00
}
```

Resposta esperada: `200 OK`.

### Realizar saque

```http
POST /accounts/{id}/withdraw
Content-Type: application/json

{
  "amount": 50.00
}
```

Resposta esperada: `200 OK`.

### Atualizar conta

```http
PUT /accounts/{id}
Content-Type: application/json

{
  "holder": "Lucas Silva"
}
```

Resposta esperada: `200 OK`.

### Excluir conta

```http
DELETE /accounts/{id}
```

Resposta esperada: `204 No Content`.

## Respostas de erro

| Situação | Status HTTP |
|---|---|
| Valor inválido ou menor/igual a zero | `400 Bad Request` |
| Conta não encontrada | `404 Not Found` |
| Saldo insuficiente | `422 Unprocessable Entity` |
| Exclusão de conta com saldo positivo | `422 Unprocessable Entity` |

## Limitações desta versão

Esta versão não implementa:

- Login e autenticação.
- Transferências entre contas.
- Histórico ou consulta de extrato.
