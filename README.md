# 🖥️ DevDash — Dashboard Pessoal do Estudante Java

Seu organizador pessoal construído com **Spring Boot + H2 Database**.

---

## 📦 Tecnologias Usadas

| Tecnologia | Por quê? |
|---|---|
| **Java 17** | Versão LTS moderna |
| **Spring Boot 3.2** | Framework web mais usado no mercado Java |
| **Spring Data JPA** | Facilita acesso ao banco de dados |
| **H2 Database** | Banco de dados local persistente (arquivo) |
| **HTML/CSS/JS** | Frontend simples servido pelo próprio Spring |

---

## 🚀 Como Rodar

### Pré-requisitos
- Java 17+ instalado (`java -version`)
- Maven instalado (`mvn -version`)

### Passos

```bash
# 1. Clone ou extraia o projeto
cd meu-dashboard

# 2. Compile e rode
mvn spring-boot:run

# 3. Acesse no navegador
# Dashboard: http://localhost:8080
# Console H2 (banco): http://localhost:8080/h2-console
```

> **H2 Console** — URL JDBC: `jdbc:h2:file:./data/dashboard` | User: `sa` | Senha: (vazia)

---

## 📁 Estrutura do Projeto

```
src/main/java/com/dev/dashboard/
├── DashboardApplication.java     ← Ponto de entrada
├── model/                        ← Entidades (tabelas do banco)
│   ├── Todo.java
│   ├── Agendamento.java
│   ├── Livro.java
│   ├── Filme.java
│   ├── Link.java
│   └── Anotacao.java
├── repository/                   ← Acesso ao banco (Spring Data JPA)
│   └── *Repository.java
└── controller/                   ← REST API (endpoints HTTP)
    └── *Controller.java

src/main/resources/
├── application.properties        ← Configurações
└── static/
    └── index.html                ← Frontend
```

---

## 🛠️ Endpoints da API REST

| Método | URL | Ação |
|---|---|---|
| GET | `/api/todos` | Lista todos |
| POST | `/api/todos` | Cria novo |
| PUT | `/api/todos/{id}` | Atualiza |
| DELETE | `/api/todos/{id}` | Remove |
| PATCH | `/api/todos/{id}/toggle` | Marca como concluído |

*Os mesmos padrões se aplicam a `/api/agendamentos`, `/api/livros`, `/api/filmes`, `/api/links`, `/api/anotacoes`.*

---

## 📚 O Que Você Aprende Aqui

- ✅ **Spring Boot** — como uma aplicação Java web funciona
- ✅ **REST API** — GET, POST, PUT, DELETE, PATCH
- ✅ **JPA/Hibernate** — mapeamento objeto-relacional
- ✅ **Spring Data** — `JpaRepository` e seus métodos mágicos
- ✅ **Injeção de dependência** — `@Autowired` via construtor
- ✅ **Anotações** — `@Entity`, `@RestController`, `@GetMapping`, etc.
- ✅ **Maven** — gerenciamento de dependências

---

## 🌱 Próximos Passos para Evoluir o Projeto

1. Adicionar **Lombok** para reduzir boilerplate nos models
2. Adicionar **Spring Security** para proteger com login/senha
3. Trocar H2 por **PostgreSQL** para produção
4. Adicionar **testes unitários** com JUnit 5
5. Criar um **React frontend** separado
6. Fazer **deploy** em um servidor Linux

---

*Bons estudos! 🚀*
