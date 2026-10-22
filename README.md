# Clínica Odontológica

Sistema desktop de gerenciamento de uma clínica odontológica, feito em Java com interface Swing e banco MySQL. Projeto da disciplina de Programação Orientada a Objetos (PUC Goiás).

## Funcionalidades

- Login com senha armazenada em hash (SHA-256) e suporte a dois idiomas (pt-BR e en-US) na tela de login
- Cadastro, edição, exclusão e busca de **dentistas** (nome, e-mail, CPF, CRO, valor da consulta e especialidade)
- Cadastro, edição, exclusão e busca de **especialidades**
- Validação de campos obrigatórios, CPF com 11 dígitos e bloqueio de CPF/CRO duplicados

## Tecnologias

- Java 21
- Swing
- MySQL e JDBC (MySQL Connector/J 9.5.0)
- Maven

## Estrutura

```
src/main/java/
  Database/      conexão com o MySQL
  Entidade/      classes Dentista e Especialidade
  Repositorio/   acesso ao banco (DAO)
  Interface/     telas (login, menu, dentistas, especialidades)
src/main/resources/   textos dos idiomas (messages_*.properties)
database/             script SQL do banco
```

## Como executar

**Requisitos:** JDK 21, Maven e MySQL instalados.

1. Clone o repositório:
   ```
   git clone https://github.com/mths-machado/clinica-odontologica-crud.git
   cd clinica-odontologica-crud
   ```
2. Crie o banco rodando o script (ele cria o banco `clinicaodontologica`, as tabelas, um usuário do MySQL e dados de exemplo):
   ```
   mysql -u root -p < database/clinicaodontologica.sql
   ```
3. Execute o projeto:
   ```
   mvn compile exec:java
   ```

**Login de teste:** usuário `admin` e senha `123456`.

> O script cria o usuário de banco `oprojeto_user`, que é o mesmo configurado em `src/main/java/Database/DatabaseConnector.java`. Os dados de acesso são apenas para uso local de desenvolvimento.

## Autor

Matheus Machado Oliveira — [LinkedIn](https://www.linkedin.com/in/mths-dev) · [GitHub](https://github.com/mths-machado)
