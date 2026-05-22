Julia Carolina Ferreira Silva RM558896

Fernando Carlos Colque Huaranca RM558095

# Intellicar Backend

Backend em Java Spring Boot para o projeto Intellicar, focado em Inteligência Competitiva Automotiva.

## Objetivo

A API permite cadastrar, consultar, atualizar e remover veículos concorrentes com especificações técnicas padronizadas , como marca, modelo, versão, motor, potência, torque, transmissão, tração e preço.

## Tecnologias

- Java
- Spring Boot
- Spring Web
- Spring Data JPA
- Bean Validation
- H2 Database
- Swagger/OpenAPI
- Lombok

## Como executar

1. Abra o projeto no IntelliJ IDEA.
2. Aguarde o Maven carregar as dependências.
3. Execute a classe:

```text
IntellicarApplication.java
```

## Swagger

Acesse:

```text
http://localhost:8080/swagger-ui.html
```

ou:

```text
http://localhost:8080/swagger-ui/index.html
```

## H2 Console

Acesse:

```text
http://localhost:8080/h2-console
```

Use:

```text
JDBC URL: jdbc:h2:mem:intellicar
User: sa
Password: deixe vazio
```

## Endpoints principais

| Método | Endpoint | Descrição |
|---|---|---|
| GET | /api/veiculos | Lista todos os veículos |
| GET | /api/veiculos/{id} | Busca veículo por ID |
| POST | /api/veiculos | Cadastra novo veículo |
| PUT | /api/veiculos/{id} | Atualiza veículo |
| DELETE | /api/veiculos/{id} | Remove veículo |
| PATCH | /api/veiculos/{id} | Atualização parcial |

## Exemplo de JSON para POST

```json
{
  "marca": "Ford",
  "modelo": "Ranger",
  "versao": "Raptor",
  "anoModelo": 2025,
  "preco": 499000.0,
  "motor": "V6 3.0L Nano bi turbo",
  "potencia": "397 cv @ 5650 RPM",
  "torque": "583 Nm @ 3500 RPM",
  "transmissao": "Automática de 10 velocidades",
  "tracao": "4WD",
  "combustivel": "Gasolina",
  "aceleracao": "0-100 km/h em 5,8s",
  "rodasPneus": "Rodas 17” com pneus 285/70 R17 AT",
  "farois": "Matrix LED",
  "fonteUrl": "https://www.ford.com.br/",
  "status": "Disponível",
  "observacao": "Veículo utilizado como referência para validação do desafio."
}
```

## Arquitetura em camadas

- Controller: recebe as requisições HTTP.
- Service: concentra regras de negócio.
- Repository: realiza acesso ao banco.
- Model: representa as entidades.
- DTO: transporta dados de entrada.
- Exception: trata erros de forma padronizada.
