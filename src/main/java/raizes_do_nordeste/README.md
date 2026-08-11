# Raízes do Nordeste

Projeto desenvolvido como atividade acadêmica para criação de uma API REST para uma rede de lanchonetes.

## Tecnologias utilizadas

- Java 21
- Spring Boot
- Spring Data JPA
- MySQL
- Spring Security
- Swagger/OpenAPI
- Maven
- Postman

## Funcionalidades

- Cadastro e consulta de clientes
- Cadastro e consulta de unidades
- Cadastro e consulta de produtos
- Criação e consulta de pedidos
- Atualização do status dos pedidos

## Banco de dados

O projeto utiliza MySQL.

Banco utilizado:

raizes_nordeste

## Como executar

1. Criar o banco raizes_nordeste no MySQL.
2. Configurar usuário e senha do MySQL no application.properties.
3. Abrir o projeto no VS Code.
4. Executar:

./mvnw spring-boot:run

No Windows:

.\mvnw.cmd spring-boot:run

A aplicação será executada na porta 8080.

## Documentação da API

Com a aplicação rodando, a documentação pode ser acessada pelo Swagger UI.

http://localhost:8080/swagger-ui.html

## Testes

Os endpoints da API foram testados utilizando Postman e Swagger.