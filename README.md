# 🎬 Casa Cultural — Sistema de Filmes e Análises

<div align="center">

![Java](https://img.shields.io/badge/Java-17-orange?style=for-the-badge&logo=java)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.5.14-brightgreen?style=for-the-badge&logo=springboot)
![MySQL](https://img.shields.io/badge/MySQL-8.0-blue?style=for-the-badge&logo=mysql)
![Maven](https://img.shields.io/badge/Maven-3.x-red?style=for-the-badge&logo=apachemaven)
![Thymeleaf](https://img.shields.io/badge/Thymeleaf-3.x-green?style=for-the-badge&logo=thymeleaf)
![jQuery](https://img.shields.io/badge/jQuery-3.7.1-blue?style=for-the-badge&logo=jquery)

**Sistema web completo para cadastro e avaliação de filmes, desenvolvido com Spring MVC, API REST e integração com banco de dados MySQL.**

</div>

---

## 📋 Sobre o Projeto

A **Casa Cultural** é uma plataforma web que permite aos usuários registrar filmes assistidos e compartilhar suas análises e avaliações. O projeto foi desenvolvido seguindo a arquitetura **MVC em duas camadas**, com foco em boas práticas de desenvolvimento web em Java.

### ✨ Funcionalidades

- 🎬 **Cadastrar filmes** com título, sinopse, gênero e ano de lançamento
- 📋 **Listar filmes** em cards responsivos com média de notas
- 🔍 **Ver detalhes** completos de cada filme
- ⭐ **Adicionar análises** com texto e nota de 1 a 10
- ✏️ **Editar** filmes cadastrados
- 🗑️ **Excluir** filmes e análises
- 🌙 **Dark/Light Mode** com persistência via cookies
- 📱 **Design responsivo** para mobile, tablet e desktop
- 🔌 **API REST completa** para integração com outros sistemas

---

## 🏗️ Arquitetura

```
┌─────────────────────────────────────────────────┐
│                    VIEW                          │
│          Thymeleaf + HTML5 + CSS3                │
│      lista / cadastro / detalhes / editar        │
└──────────────────┬──────────────────────────────┘
                   │ HTTP Request/Response
┌──────────────────▼──────────────────────────────┐
│                CONTROLLER                        │
│      FilmeController (MVC)                       │
│      FilmeRestController (API REST)              │
│      HomeController                              │
└──────────────────┬──────────────────────────────┘
                   │
┌──────────────────▼──────────────────────────────┐
│            MODEL + REPOSITORY                    │
│      Filme.java / Analise.java                   │
│      FilmeRepository / AnaliseRepository         │
│         Spring Data JPA + MySQL                  │
└─────────────────────────────────────────────────┘
```

---

## 🛠️ Tecnologias

| Tecnologia | Versão | Uso |
|---|---|---|
| Java | 17 | Linguagem principal |
| Spring Boot | 3.5.14 | Framework principal |
| Spring MVC | 6.x | Arquitetura web MVC |
| Spring Data JPA | 3.x | Persistência de dados |
| Thymeleaf | 3.x | Template engine |
| MySQL | 8.0 | Banco de dados |
| Hibernate | 6.x | ORM |
| jQuery | 3.7.1 | Integração front-end/back-end |
| Maven | 3.x | Gerenciador de dependências |
| HTML5 + CSS3 | — | Interface do usuário |
| Google Fonts | — | Montserrat + Inter |

---

## 📁 Estrutura do Projeto

```
cinema/
├── src/
│   ├── main/
│   │   ├── java/com/casacultural/cinema/
│   │   │   ├── CinemaApplication.java
│   │   │   ├── ServeletInitializer.java
│   │   │   ├── controller/
│   │   │   │   ├── FilmeController.java      # Rotas MVC
│   │   │   │   ├── FilmeRestController.java  # API REST
│   │   │   │   └── HomeController.java
│   │   │   ├── model/
│   │   │   │   ├── Filme.java
│   │   │   │   └── Analise.java
│   │   │   └── repository/
│   │   │       ├── FilmeRepository.java
│   │   │       └── AnaliseRepository.java
│   │   └── resources/
│   │       ├── static/
│   │       │   ├── css/
│   │       │   │   └── style.css
│   │       │   └── js/
│   │       │       └── cinema.js
│   │       ├── templates/
│   │       │   └── filmes/
│   │       │       ├── lista.html
│   │       │       ├── cadastro.html
│   │       │       ├── detalhes.html
│   │       │       └── editar.html
│   │       └── application.properties
└── pom.xml
```

---

## 🔌 API REST

Base URL: `http://localhost:8080/api`

### Filmes

| Método | Endpoint | Descrição |
|---|---|---|
| `GET` | `/filmes` | Lista todos os filmes |
| `GET` | `/filmes/{id}` | Busca filme por ID |
| `POST` | `/filmes` | Cadastra novo filme |
| `PUT` | `/filmes/{id}` | Atualiza filme |
| `DELETE` | `/filmes/{id}` | Remove filme |

### Análises

| Método | Endpoint | Descrição |
|---|---|---|
| `GET` | `/filmes/{id}/analises` | Lista análises do filme |
| `POST` | `/filmes/{id}/analises` | Adiciona análise |
| `PUT` | `/analises/{id}` | Atualiza análise |
| `DELETE` | `/analises/{id}` | Remove análise |

### Exemplo de Request (POST /api/filmes)

```json
{
    "titulo": "A Origem",
    "sinopse": "Um ladrão especialista em roubar segredos do subconsciente recebe a missão de plantar uma ideia na mente de um executivo.",
    "genero": "Ficção Científica",
    "anoLancamento": 2010
}
```

---

## 🚀 Como Rodar o Projeto

### Pré-requisitos

- ☕ Java 17+
- 🗄️ MySQL 8.0+
- 🔧 NetBeans 13+ ou IntelliJ IDEA
- 📦 Maven 3.x

### Passo a Passo

**1. Clone o repositório**
```bash
git clone https://github.com/seu-usuario/casa-cultural.git
cd casa-cultural
```

**2. Configure o banco de dados**
```sql
CREATE DATABASE casacultural
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;
```

**3. Configure o `application.properties`**
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/casacultural
spring.datasource.username=root
spring.datasource.password=sua_senha
```

**4. Rode o projeto**
```bash
mvn spring-boot:run
```

**5. Acesse no navegador**
```
http://localhost:8080
```

---

## 🗺️ Rotas da Aplicação Web

| Método | Rota | Descrição |
|---|---|---|
| `GET` | `/` | Redireciona para `/filmes` |
| `GET` | `/filmes` | Lista todos os filmes |
| `GET` | `/filmes/novo` | Formulário de cadastro |
| `POST` | `/filmes/salvar` | Salva novo filme |
| `GET` | `/filmes/{id}` | Detalhes do filme |
| `POST` | `/filmes/{id}/analise` | Adiciona análise |
| `GET` | `/filmes/{id}/editar` | Formulário de edição |
| `POST` | `/filmes/{id}/editar` | Salva edição |

---

## 🌙 Dark / Light Mode

O sistema possui alternância de tema implementada com **cookies JavaScript**, garantindo que a preferência do usuário seja salva e aplicada em todas as páginas automaticamente.

```javascript
// Salva preferência em cookie por 30 dias
setCookie('tema', 'light', 30);
```

---

## 📦 Deploy

Para gerar o arquivo WAR para deploy em servidor:

```bash
mvn clean package
```

O arquivo será gerado em:
```
target/cinema-0.0.1-SNAPSHOT.war
```

---

## 👨‍💻 Autor

<div align="center">

**Ângelo Neves**

[![LinkedIn](https://img.shields.io/badge/LinkedIn-Ângelo%20Neves-blue?style=for-the-badge&logo=linkedin)](https://www.linkedin.com/in/angelo-neves/)
[![GitHub](https://img.shields.io/badge/GitHub-seu--usuario-black?style=for-the-badge&logo=github)](https://github.com/angeloneves19)

</div>

---

## 📄 Licença

Este projeto está sob a licença MIT.

---

<div align="center">

Desenvolvido com ☕ Java + 🍃 Spring Boot

</div>
