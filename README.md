# 🎬 Casa Cultural — Sistema de Filmes e Análises

Sistema web desenvolvido em **Java 17 + Spring Boot + Spring MVC** para a Casa Cultural,
permitindo o cadastro de filmes e o registro de análises/avaliações.

---

## 📋 Sobre o Projeto

A Casa Cultural deseja um espaço onde as pessoas possam registrar os filmes que assistiram
e avaliar cada um deles. Este sistema foi desenvolvido como parte de um projeto acadêmico
dividido em 4 atividades progressivas.

### Funcionalidades da Atividade 1:
- ✅ Listar todos os filmes cadastrados
- ✅ Cadastrar novos filmes (título, sinopse, gênero, ano)
- ✅ Ver detalhes de um filme
- ✅ Adicionar análises com nota (1 a 10)
- ✅ Cálculo automático da média das notas
- ✅ Armazenamento em memória (sem banco de dados)

---

## 🏗️ Arquitetura

O projeto segue a arquitetura **MVC em duas camadas**:

```
┌─────────────────────────────────────────────┐
│                   VIEW                       │
│         Thymeleaf (HTML + CSS)               │
│   lista.html / cadastro.html / detalhes.html │
└──────────────────┬──────────────────────────┘
                   │ HTTP Request/Response
┌──────────────────▼──────────────────────────┐
│                CONTROLLER                    │
│   FilmeController / HomeController           │
└──────────────────┬──────────────────────────┘
                   │
┌──────────────────▼──────────────────────────┐
│            MODEL + REPOSITORY                │
│   Filme.java / Analise.java                  │
│   FilmeRepository / AnaliseRepository        │
│         (Armazenamento em memória)           │
└─────────────────────────────────────────────┘
```

---

## 🛠️ Tecnologias Utilizadas

| Tecnologia | Versão | Uso |
|---|---|---|
| Java | 17 | Linguagem principal |
| Spring Boot | 3.5.14 | Framework principal |
| Spring MVC | 6.x | Arquitetura web |
| Thymeleaf | 3.x | Template engine (views) |
| Maven | 3.x | Gerenciador de dependências |
| HTML5 + CSS3 | — | Interface do usuário |
| Google Fonts | — | Tipografia (Montserrat + Inter) |

---

## 📁 Estrutura do Projeto

```
cinema/
├── src/
│   ├── main/
│   │   ├── java/com/casacultural/cinema/
│   │   │   ├── CinemaApplication.java       # Classe principal
│   │   │   ├── controller/
│   │   │   │   ├── FilmeController.java     # Rotas dos filmes
│   │   │   │   └── HomeController.java      # Rota raiz
│   │   │   ├── model/
│   │   │   │   ├── Filme.java               # Entidade Filme
│   │   │   │   └── Analise.java             # Entidade Análise
│   │   │   └── repository/
│   │   │       ├── FilmeRepository.java     # CRUD em memória
│   │   │       └── AnaliseRepository.java   # CRUD em memória
│   │   └── resources/
│   │       ├── static/
│   │       │   ├── css/
│   │       │   │   └── style.css            # Estilos globais
│   │       │   └── img/
│   │       │       └── logo.png             # Logo da Casa Cultural
│   │       ├── templates/
│   │       │   └── filmes/
│   │       │       ├── lista.html           # Listagem de filmes
│   │       │       ├── cadastro.html        # Formulário de cadastro
│   │       │       └── detalhes.html        # Detalhes + análises
│   │       └── application.properties      # Configurações
└── pom.xml                                  # Dependências Maven
```

---

## 🚀 Como Rodar o Projeto

### Pré-requisitos
- Java 17 ou superior instalado
- NetBeans 13 ou superior
- Maven (já incluso no NetBeans)

### Passo a Passo

**1. Clone ou descompacte o projeto**
```bash
# Descompacte o arquivo cinema.zip em uma pasta de sua preferência
```

**2. Abra no NetBeans**
```
File → Open Project → selecione a pasta "cinema" → Open Project
```

**3. Aguarde o Maven baixar as dependências**
```
O NetBeans fará isso automaticamente na primeira abertura
```

**4. Rode o projeto**
```
Clique com botão direito no projeto → Run Maven → Goals: spring-boot:run
```

**5. Acesse no navegador**
```
http://localhost:8080
```

---

## 🗺️ Rotas da Aplicação

| Método | Rota | Descrição |
|---|---|---|
| GET | `/` | Redireciona para `/filmes` |
| GET | `/filmes` | Lista todos os filmes |
| GET | `/filmes/novo` | Formulário de cadastro |
| POST | `/filmes/salvar` | Salva novo filme |
| GET | `/filmes/{id}` | Detalhes do filme |
| POST | `/filmes/{id}/analise` | Adiciona análise |

---

## 👨‍💻 Autor

Desenvolvido como atividade acadêmica do curso do senac de **Programação de Aplicativos para Web em Java**.

---

## 📄 Licença

Projeto acadêmico — uso educacional Senac.
