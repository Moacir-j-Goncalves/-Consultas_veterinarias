# 🐾 API de Consultas Veterinárias

API REST desenvolvida em **Java e Spring Boot** para gerenciamento de consultas em uma clínica veterinária.

O projeto tem como objetivo organizar e facilitar o gerenciamento de tutores, animais de estimação, veterinários e consultas, utilizando uma arquitetura backend integrada a um banco de dados relacional.

## 🚀 Tecnologias utilizadas

- Java 26.0.2
- Spring Boot 4.1.2
- Spring Data JPA
- MySQL
- Maven
- Swagger / OpenAPI

## 📌 Funcionalidades

- Cadastro e gerenciamento de tutores.
- Cadastro e gerenciamento de pets.
- Cadastro e gerenciamento de veterinários.
- Gerenciamento de consultas veterinárias.
- Integração com banco de dados MySQL.
- Disponibilização de endpoints REST.
- Documentação da API com Swagger.

## 🛠️ Como executar o projeto

### 1. Clone o repositório

```bash
git clone https://github.com/Moacir-j-Goncalves/-Consultas_veterinarias.git
```

### 2. Acesse a pasta do projeto

```bash
cd -Consultas_veterinarias
```

### 3. Configure o banco de dados

Crie um banco de dados MySQL e configure as credenciais no arquivo `application.properties`.

Exemplo:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/pet_clinic
spring.datasource.username=SEU_USUARIO
spring.datasource.password=SUA_SENHA

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

### 4. Execute a aplicação

Utilizando Maven:

```bash
mvn spring-boot
