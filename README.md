# Escola Online — Java + MySQL

## Descrição

Este projeto implementa um sistema de **Escola Online** utilizando **Java**, **JDBC** e **MySQL**, desenvolvido para demonstrar a utilização dos principais recursos estudados na disciplina de Banco de Dados.

O sistema contempla:

* CRUD completo (INSERT, SELECT, UPDATE e DELETE);
* Views;
* Triggers;
* Functions;
* Stored Procedures;
* Transações no MySQL e no Java (JDBC).

---

# Tecnologias utilizadas

* Java JDK 21
* Apache Maven 3.9+
* MySQL 8.0+
* JDBC (MySQL Connector/J)

# Configuração do banco de dados

1. Abra o MySQL Workbench (ou outro cliente MySQL).

2. Execute os scripts na seguinte ordem:

```
01_schema.sql
02_views.sql
03_triggers.sql
04_functions.sql
05_procedures.sql
06_dados_exemplo.sql
```

# Configuração da conexão

Abra o arquivo:

```
src/main/java/com/escola/db/ConnectionFactory.java
```

e ajuste os dados de conexão conforme sua instalação do MySQL:

```java
private static final String URL =
    "jdbc:mysql://localhost:3306/escola_online?useSSL=false&serverTimezone=UTC";

private static final String USER = "root";
private static final String PASS = "sua_senha";
```

---

# Como executar o projeto

Na pasta raiz do projeto execute:

```bash
mvn clean compile
```

Depois execute a aplicação:

```bash
mvn exec:java "-Dexec.mainClass=com.escola.Main"
```

Também é possível abrir o projeto em uma IDE (IntelliJ IDEA, Eclipse ou NetBeans) e executar diretamente a classe:

```
Main.java
```

---

# Funcionalidades implementadas

## Consultas (CRUD)

Todos os DAOs implementam:

* INSERT
* SELECT
* UPDATE
* DELETE

Classes:

* AlunoDAO
* ProfessorDAO
* CursoDAO
* MatriculaDAO
* AvaliacaoDAO

---

## Views

O projeto utiliza as seguintes views:

* vw_aluno
* vw_professor
* vw_curso_detalhado
* vw_matricula_detalhada
* vw_media_aluno_curso


---

## Triggers

Foram implementados os seguintes gatilhos:

* Validação de notas antes da inserção;
* Registro de logs após inserção de avaliações;
* Registro de alterações de matrícula;
* Registro de exclusão de matrícula;
* Bloqueio da exclusão de alunos com matrícula ativa.

---

## Functions

Foram implementadas as funções:

* fn_media_aluno_curso()
* fn_qtd_alunos_curso()
* fn_situacao_aluno()

---

## Procedures

O projeto utiliza os procedimentos armazenados:

* sp_cadastrar_aluno()
* sp_cadastrar_professor()
* sp_matricular_aluno()
* sp_lancar_avaliacao()
* sp_cancelar_matricula()

Todos são executados em Java utilizando `CallableStatement`.

---

## Transações

### No MySQL

As procedures utilizam:

* START TRANSACTION
* COMMIT
* ROLLBACK
* EXIT HANDLER FOR SQLEXCEPTION

### No Java

Também foram implementadas transações JDBC utilizando:

* `setAutoCommit(false)`
* `commit()`
* `rollback()`

nos métodos que exigem atualização de múltiplas tabelas.

---

# Demonstração da aplicação

A classe `Main.java` executa automaticamente uma sequência de operações demonstrando todos os recursos implementados:

1. Cadastro de professor;
2. Cadastro de aluno;
3. Cadastro de curso;
4. Matrícula em curso;
5. Lançamento de avaliações;
6. Consultas utilizando Views;
7. Chamadas de Functions;
8. Atualizações de registros;
9. Demonstração de transações;
10. Exclusões;
11. Tratamento de erros esperados, como:

* matrícula duplicada;
* nota inválida;
* tentativa de excluir aluno com matrícula ativa.

---
