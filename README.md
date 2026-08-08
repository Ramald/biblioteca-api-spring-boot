# API de Biblioteca

API REST desenvolvida com Java e Spring Boot para gerenciamento de livros.

## Tecnologias utilizadas

- Java 21
- Spring Boot
- Spring Web
- Spring Data JPA
- Hibernate
- PostgreSQL
- Maven
- Postman

## Arquitetura

O projeto foi organizado em camadas:

- Controller: responsável por receber as requisições HTTP.
- Service: responsável pela lógica da aplicação.
- Repository: responsável pelo acesso aos dados.
- Model: representa a entidade Livro.

Fluxo principal:

Cliente → Controller → Service → Repository → PostgreSQL

## Funcionalidades

- Cadastrar livro
- Listar todos os livros
- Buscar livro por ID
- Atualizar livro
- Remover livro

## Endpoints

| Método | Endpoint | Descrição |
|---|---|---|
| POST | `/v1/livros` | Cadastra um livro |
| GET | `/v1/livros` | Lista todos os livros |
| GET | `/v1/livros/{id}` | Busca um livro por ID |
| PUT | `/v1/livros/{id}` | Atualiza um livro |
| DELETE | `/v1/livros/{id}` | Remove um livro |

## Configuração do banco de dados

A aplicação utiliza variáveis de ambiente para acessar o PostgreSQL:

```text
DB_URL
DB_USERNAME
DB_PASSWORD