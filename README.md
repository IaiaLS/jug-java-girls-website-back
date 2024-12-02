# API de Membros

Este projeto é uma API simples para gerenciar membros do JavaGirlsJug. Siga as instruções abaixo para rodar o projeto localmente utilizando Maven e Docker.

## Passos para rodar o projeto

### 1. Clonando o repositório
Clone o repositório para sua máquina local

### 2. Crie o .jar
Após clonar o projeto, entre no diretório do projeto e execute o comando para gerar o arquivo .jar:

```bash
mvn clean install
```

O arquivo .jar será gerado dentro da pasta target.

### 3. Suba o Docker

a) Gerar a imagem pela primeira vez
Se for a primeira vez rodando o projeto, utilize o seguinte comando para gerar a imagem:

```bash
docker-compose up --build
```

b) Rodar a imagem após a construção
Para rodar a imagem já criada, utilize:

```bash
docker-compose up
```

A aplicação estará rodando na URL http://localhost:8080.

## Endpoints
Você pode testar a API usando ferramentas como Postman ou Insomnia.

1. Criar Membro (POST)
URL: http://localhost:8080/api/v1/members
Body:
```bash
{
    "name": "Sandra Rosa",
    "lastname": "Madalena",
    "email": "email@teste.com",
    "phone": "(11) 1234-5678"
}
```

2. Editar Membro (PUT)
URL: http://localhost:8080/api/v1/members/{id}
Body:
```bash
{
    "name": "Sandra Rosa",
    "lastname": "Madalena",
    "phone": "(11) 1234-5678"
}
```

3. Obter Membro por ID (GET)
URL: http://localhost:8080/api/v1/members/{id}

5. Obter Todos os Membros (GET)
URL: http://localhost:8080/api/v1/members

7. Deletar Membro (DELETE)
URL: http://localhost:8080/api/v1/members/{id}




