package com.escola;

import com.escola.dao.*;
import com.escola.model.*;

import java.sql.Date;
import java.time.LocalDate;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        ProfessorDAO professorDAO = new ProfessorDAO();
        AlunoDAO alunoDAO = new AlunoDAO();
        CursoDAO cursoDAO = new CursoDAO();
        MatriculaDAO matriculaDAO = new MatriculaDAO();
        AvaliacaoDAO avaliacaoDAO = new AvaliacaoDAO();

        System.out.println("=== 1) CADASTRO (INSERT via procedure, transacao pessoa+professor) ===");
        int idProfessor = professorDAO.cadastrar("Fernanda Costa", "55566677788",
                Date.valueOf(LocalDate.of(1985, 4, 12)), "Doutora", "Especialista em Spring Boot");
        System.out.println("Professor criado, id=" + idProfessor);

        int idAluno = alunoDAO.cadastrar("Pedro Henrique", "66677788899",
                Date.valueOf(LocalDate.of(2003, 9, 5)));
        System.out.println("Aluno criado, id=" + idAluno);

        System.out.println("\n=== 2) INSERT direto (curso) ===");
        Curso novoCurso = new Curso(0, "Spring Boot Avancado", "API REST com Spring", 50, idProfessor);
        int idCurso = cursoDAO.inserir(novoCurso);
        System.out.println("Curso criado, id=" + idCurso);

        System.out.println("\n=== 3) SELECT (listas e views) ===");
        System.out.println("Alunos:");
        List<Aluno> alunos = alunoDAO.listarTodos();
        alunos.forEach(System.out::println);

        System.out.println("\nCursos detalhados (view):");
        cursoDAO.listarDetalhado();

        System.out.println("\n=== 4) MATRICULA (procedure com validacao + transacao) ===");
        int idMatricula = matriculaDAO.matricular(idAluno, idCurso);
        System.out.println("Matricula criada, id=" + idMatricula);

        try {
            matriculaDAO.matricular(idAluno, idCurso); // deve falhar (duplicado)
        } catch (RuntimeException e) {
            System.out.println("Falha esperada ao duplicar matricula: " + e.getMessage());
        }

        System.out.println("\nMatriculas detalhadas (view):");
        matriculaDAO.listarDetalhado();

        System.out.println("\n=== 5) AVALIACAO (procedure + trigger de validacao de nota) ===");
        avaliacaoDAO.lancar(idAluno, idCurso, 9.0);
        avaliacaoDAO.lancar(idAluno, idCurso, 7.5);

        try {
            avaliacaoDAO.lancar(idAluno, idCurso, 15.0); // nota invalida -> trigger dispara erro
        } catch (RuntimeException e) {
            System.out.println("Falha esperada (nota invalida): " + e.getMessage());
        }

        System.out.println("\nMedias por aluno/curso (view):");
        avaliacaoDAO.listarMedias();

        System.out.println("\n=== 6) FUNCTIONS ===");
        String situacao = avaliacaoDAO.situacaoAluno(idAluno, idCurso);
        System.out.println("Situacao do aluno " + idAluno + " no curso " + idCurso + ": " + situacao);

        int qtdAlunos = cursoDAO.quantidadeAlunosMatriculados(idCurso);
        System.out.println("Quantidade de alunos ativos no curso " + idCurso + ": " + qtdAlunos);

        System.out.println("\n=== 7) UPDATE ===");
        boolean atualizado = cursoDAO.atualizar(
                new Curso(idCurso, "Spring Boot Avancado - Turma 2026", "API REST e seguranca com Spring",
                        60, idProfessor));
        System.out.println("Curso atualizado? " + atualizado);

        System.out.println("\n=== 8) TRANSACAO MANUAL (Java) ===");
        Curso outroCurso = new Curso(0, "Microsservicos", "Arquitetura distribuida", 40, idProfessor);
        int idCurso2 = cursoDAO.inserir(outroCurso);
        matriculaDAO.matricularEmDoisCursos(idAluno, idCurso, idCurso2);

        System.out.println("\n=== 9) DELETE ===");
        boolean excluiu = avaliacaoDAO.excluir(1);
        System.out.println("Avaliacao id=1 excluida? " + excluiu);

        // tentativa de exclusao bloqueada pelo gatilho trg_aluno_before_delete
        try {
            alunoDAO.excluir(idAluno);
        } catch (RuntimeException e) {
            System.out.println("Falha esperada ao excluir aluno com matricula ativa: " + e.getMessage());
        }

        System.out.println("\n=== Fim da demonstracao ===");
    }
}
