
```markdown
# Cadastro de Faculdade 🎓

Este projeto foi desenvolvido em **Java com Spring Boot** e tem como objetivo criar uma aplicação simples para gerenciamento de cadastros relacionados a uma faculdade. Ele utiliza **MySQL** como banco de dados relacional e segue boas práticas de organização de código.

---

## 🚀 Tecnologias Utilizadas

- **Java 17+**
- **Spring Boot**
- **Spring Data JPA**
- **MySQL**
- **Maven**
- **IntelliJ IDEA**

---

## ⚙️ Funcionalidades

- Cadastro de alunos
- Cadastro de cursos
- Cadastro de professores
- Relacionamentos entre entidades (Aluno, Curso, Professor)
- Persistência dos dados no MySQL

---

## 📂 Estrutura do Projeto

cadastro-faculdade/
├── pom.xml
├── src/
├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── example/
│   │   │           └── cadastrofaculdade/
│   │   │               ├── controller/
│   │   │               ├── entities/
│   │   │               ├── repository/
│   │   │               └── CadastroFaculdadeApplication.java
│   │   └── resources/
│   │       ├── application.properties
│   │       └── static/
│   └── test/
│       └── java/
│           └── com/
│               └── example/
│                   └── cadastrofaculdade/

````

---

## 🛠️ Como Executar o Projeto

1. Clone o repositório:

   ```bash
   git clone https://github.com/CaioFabio893/cadastro-faculdade.git
````

2. Abra o projeto no **IntelliJ IDEA**.

3. Configure o banco de dados no arquivo `application.properties`:

   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/cadastro_faculdade?useSSL=false&serverTimezone=UTC
   spring.datasource.username=seu_usuario
   spring.datasource.password=sua_senha

   spring.jpa.hibernate.ddl-auto=update
   spring.jpa.show-sql=true
   spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQL8Dialect
   ```

4. Crie o banco de dados no MySQL:

   ```sql
   CREATE DATABASE cadastro_faculdade;
   ```

5. Execute a aplicação pelo IntelliJ ou pelo terminal:

   ```bash
   mvn spring-boot:run
   ```

---

## 📌 Endpoints (Exemplo)

* `POST /alunos` → Cadastrar aluno
* `GET /alunos` → Listar alunos
* `GET /alunos/{id}` → Buscar aluno por ID
* `PUT /alunos/{id}` → Atualizar dados de um aluno
* `DELETE /alunos/{id}` → Excluir aluno

*(Os endpoints podem variar conforme sua implementação nos controllers.)*

---

## 👨‍💻 Autor

**Caio Fábio de Souza Santos**
📌 Desenvolvedor em formação | ADS
🔗 [LinkedIn](www.linkedin.com/in/caio-fabio-souza)
📂 [GitHub](https://github.com/CaioFabio893)

---



