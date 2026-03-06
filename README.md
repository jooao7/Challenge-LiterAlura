# 📚 LiterAlura - Challenge Oracle Next Education

![Java](https://img.shields.io/badge/java-%23ED8B00.svg?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring](https://img.shields.io/badge/spring-%236DB33F.svg?style=for-the-badge&logo=spring&logoColor=white)
![Postgres](https://img.shields.io/badge/postgres-%23316192.svg?style=for-the-badge&logo=postgresql&logoColor=white)

O **LiterAlura** é um catálogo de livros que consome a API [Gutendex](https://gutendex.com/) para buscar obras literárias clássicas, permitindo o armazenamento e a gestão dessas informações em um banco de dados relacional.

## 🛠️ Funcionalidades

1. **Buscar livro pelo título**: Consulta a API externa e salva o livro e seu autor no banco de dados.
2. **Listar livros registrados**: Exibe todos os livros armazenados localmente.
3. **Listar autores registrados**: Lista todos os autores salvos no sistema.
4. **Listar autores vivos em determinado ano**: Filtra autores que estavam vivos em um ano específico.
5. **Listar livros por idioma**: Filtra as obras por sigla (ex: `en`, `es`, `fr`, `pt`).
6. **Estatísticas**: Exibe dados sobre o número de downloads (máximo, mínimo, média e soma).

## 🚀 Tecnologias Utilizadas

* **Java 17**
* **Spring Boot 3**
* **Spring Data JPA**
* **PostgreSQL**
* **Jackson** (para manipulação de JSON)

## 📋 Como rodar o projeto

### 1. Pré-requisitos
* Ter o **PostgreSQL** instalado e um banco de dados criado chamado `literalura`.
* JDK 17 ou superior.

### 2. Configuração de Segurança
Este projeto utiliza **variáveis de ambiente** para proteger as credenciais do banco de dados. No seu terminal ou IDE, configure a seguinte variável:
* `DB_PASSWORD`: Sua senha do PostgreSQL.

No arquivo `src/main/resources/application.properties`, a configuração deve estar assim:
```properties
spring.datasource.password=${DB_PASSWORD}
```
### 3. Execução
Execute a classe LiterAluraApplication e utilize o menu interativo no console.

⚠️ Observação sobre buscas
A API Gutendex foca em livros de domínio público. Para testar, utilize títulos clássicos em inglês, como:
```
Don Quixote

Dracula

Pride and Prejudice
```

Desenvolvido por João Gomes como parte do desafio Java + Spring da Alura.
