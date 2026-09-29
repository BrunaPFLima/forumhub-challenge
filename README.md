<p align="center">
  <img width="100%" src="https://capsule-render.vercel.app/api?type=waving&color=0:3C1361,50:6A0DAD,100:C77DFF&height=180&section=header&text=ForumHub&fontSize=52&fontColor=ffffff&fontAlignY=36&desc=API%20REST%20de%20f%C3%B3rum%20com%20Spring%20Boot%20%2B%20JWT&descSize=17&descAlignY=58&animation=fadeIn" />
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-17-6A0DAD?style=for-the-badge&logo=openjdk&logoColor=white" />
  <img src="https://img.shields.io/badge/Spring%20Boot-3.3-9D4EDD?style=for-the-badge&logo=springboot&logoColor=white" />
  <img src="https://img.shields.io/badge/Spring%20Security-JWT-9D4EDD?style=for-the-badge&logo=springsecurity&logoColor=white" />
  <img src="https://img.shields.io/badge/MySQL-Flyway-C77DFF?style=for-the-badge&logo=mysql&logoColor=white" />
  <img src="https://img.shields.io/badge/Swagger-OpenAPI-C77DFF?style=for-the-badge&logo=swagger&logoColor=white" />
</p>

<p align="center">
  <a href="#-sobre">Sobre</a> •
  <a href="#-funcionalidades">Funcionalidades</a> •
  <a href="#-endpoints">Endpoints</a> •
  <a href="#-como-rodar">Como rodar</a> •
  <a href="#-estrutura">Estrutura</a>
</p>

---

## 💜 Sobre

O **ForumHub** é uma API REST para gerenciar um fórum de dúvidas, inspirada no fórum da Alura. Usuários autenticados podem abrir tópicos ligados a cursos, responder, e acompanhar o status de cada discussão.

Projeto desenvolvido como **desafio final da formação Back-end do programa Oracle Next Education (ONE)**, da Alura com a Oracle.

## ✨ Funcionalidades

- 🔐 **Autenticação com JWT**: login retorna um token, exigido em todas as outras rotas
- 📝 **Tópicos**: criar, listar, excluir e alterar o status (`aberto`, `fechado`, `pendente`, `resolvido`)
- 💬 **Respostas**: responder tópicos e marcar resposta como solução
- 🎓 **Cursos**: cadastro de cursos com categoria
- 👤 **Usuários**: cadastro, listagem, atualização e exclusão
- ✅ **Validação** dos dados de entrada e **tratamento de erros** centralizado
- 🗄️ **Migrations com Flyway** para versionar o banco
- 📖 **Documentação interativa** com Swagger

## 🔗 Endpoints

> Todas as rotas, exceto `/login` e o Swagger, exigem o header `Authorization: Bearer <token>`.

| Método | Rota | Descrição |
|---|---|---|
| `POST` | `/login` | Autentica e devolve o token JWT |
| `GET` | `/topico` | Lista os tópicos |
| `POST` | `/topico` | Cria um tópico |
| `PUT` | `/topico/status` | Atualiza o status de um tópico |
| `DELETE` | `/topico/{id}` | Exclui um tópico |
| `GET` | `/resposta` | Lista as respostas |
| `POST` | `/resposta` | Responde um tópico |
| `DELETE` | `/resposta/{id}` | Exclui uma resposta |
| `GET` | `/curso` | Lista os cursos |
| `POST` | `/curso` | Cadastra um curso |
| `DELETE` | `/curso/{id}` | Exclui um curso |
| `GET` | `/usuario` | Lista os usuários |
| `POST` | `/usuario` | Cadastra um usuário |
| `PUT` | `/usuario` | Atualiza um usuário |
| `DELETE` | `/usuario/{id}` | Exclui um usuário |

## 🚀 Como rodar

**Pré-requisitos:** Java 17 e MySQL.

```bash
# 1. Clone o repositório
git clone https://github.com/BrunaPFLima/forumhub-challenge.git
cd forumhub-challenge/Challenge-ForumHub-main

# 2. Crie o banco no MySQL
mysql -u root -p -e "CREATE DATABASE forum_hub;"

# 3. (opcional) Defina a chave do JWT
export JWT_SECRET=sua-chave-secreta

# 4. Rode a aplicação — o Flyway cria as tabelas sozinho
./mvnw spring-boot:run
```

Ajuste usuário e senha do banco em `src/main/resources/application.properties`, se precisar.

A API sobe em `http://localhost:8080` e a documentação fica em **`http://localhost:8080/swagger-ui.html`** 💜

## 🗂️ Estrutura

```
src/main/java/br/com/desafio/forumhub
├── controller/          # Rotas: Topico, Resposta, Curso, Usuario, Autenticacao
├── domain/              # Entidades, DTOs (records), services e repositories
│   ├── topico/
│   ├── resposta/
│   ├── curso/
│   └── usuario/
└── infraestrutura/
    ├── security/        # Filtro JWT, TokenService e configuração do Spring Security
    ├── exception/       # Tratamento centralizado de erros
    └── springDoc/       # Configuração do Swagger
```

## 🗄️ Modelo de dados

```mermaid
erDiagram
    USUARIOS ||--o{ TOPICOS : escreve
    USUARIOS ||--o{ RESPOSTAS : escreve
    CURSOS ||--o{ TOPICOS : agrupa
    TOPICOS ||--o{ RESPOSTAS : recebe
    USUARIOS { bigint id string nome string email string senha boolean status }
    CURSOS { bigint id string nome string categoria }
    TOPICOS { bigint id string titulo text mensagem timestamp data_criacao enum status }
    RESPOSTAS { bigint id text mensagem timestamp data_criacao boolean solucao }
```

---

<p align="center">
  Feito com 💜 por <a href="https://github.com/BrunaPFLima">Bruna Lima</a> ·
  <a href="https://www.linkedin.com/in/bruna-lima-205360144/">LinkedIn</a>
</p>

<p align="center">
  <img width="100%" src="https://capsule-render.vercel.app/api?type=waving&color=0:C77DFF,50:6A0DAD,100:3C1361&height=90&section=footer" />
</p>
