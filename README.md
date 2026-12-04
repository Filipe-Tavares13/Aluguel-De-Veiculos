# Sistema de Locação de Veículos

## Sobre o projeto
Sistema desenvolvido em Java para gerenciamento de uma locadora de veículos, permitindo o cadastro e gerenciamento de clientes, veículos e locações.

O sistema utiliza banco de dados MySQL para armazenar as informações e a API ViaCEP para consultar endereços através do CEP.

## Tecnologias utilizadas

- Java 25
- Maven
- MySQL 8
- JDBC
- Gson
- Dotenv
- API ViaCEP

## Funcionalidades

### Clientes
- Cadastrar clientes
- Listar clientes
- Atualizar clientes
- Excluir clientes
- Consultar endereço pelo CEP

### Veículos
- Cadastrar veículos
- Listar veículos
- Atualizar veículos
- Excluir veículos

### Locações
- Cadastrar locações
- Listar locações
- Atualizar locações
- Excluir locações
- Calcular automaticamente o valor total
- Controlar a disponibilidade dos veículos

## Requisitos para execução

- Java JDK 25
- MySQL Server 8.0 ou superior
- IntelliJ IDEA ou outra IDE compatível com Maven

## Configuração do banco de dados

1. Instale e inicie o MySQL Server.
2. Abra o MySQL Workbench utilizando uma conexão administrativa.
3. Abra o arquivo `banco_de_dados.sql`.
4. Execute todo o script para criar o banco, as tabelas e o usuário da aplicação.
5. O usuário utilizado pelo sistema é `locadora`, sem senha.

## Configuração do projeto

1. Abra o projeto no IntelliJ IDEA.
2. Aguarde o Maven baixar as dependências.
3. Na pasta principal, copie o arquivo `.env.example` e crie uma cópia chamada `.env`.
4. Confira se as configurações estão assim:

   DB_URL=jdbc:mysql://localhost:3306/locadora_veiculos

   DB_USER=locadora

   DB_PASSWORD=

## Execução

Execute a classe `Main.java`, localizada no pacote:

`br.edu.poo.m0016`

O sistema apresentará um menu interativo no terminal.

## API externa

O projeto utiliza a API pública ViaCEP para consultar informações de endereço a partir de um CEP.

É necessária uma conexão com a internet para utilizar essa funcionalidade.

## Desenvolvido para fins acadêmicos

Projeto desenvolvido como atividade acadêmica da disciplina de Programação Orientada a Objetos.