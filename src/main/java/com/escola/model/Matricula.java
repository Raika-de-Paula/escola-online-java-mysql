package com.escola.model;

import java.time.LocalDate;

public class Matricula {
    private int idMatricula;
    private String status;
    private LocalDate dataMatricula;
    private int idAluno;
    private int idCurso;

    public Matricula() {}

    public Matricula(int idMatricula, String status, LocalDate dataMatricula, int idAluno, int idCurso) {
        this.idMatricula = idMatricula;
        this.status = status;
        this.dataMatricula = dataMatricula;
        this.idAluno = idAluno;
        this.idCurso = idCurso;
    }

    public int getIdMatricula() { return idMatricula; }
    public void setIdMatricula(int idMatricula) { this.idMatricula = idMatricula; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public LocalDate getDataMatricula() { return dataMatricula; }
    public void setDataMatricula(LocalDate dataMatricula) { this.dataMatricula = dataMatricula; }

    public int getIdAluno() { return idAluno; }
    public void setIdAluno(int idAluno) { this.idAluno = idAluno; }

    public int getIdCurso() { return idCurso; }
    public void setIdCurso(int idCurso) { this.idCurso = idCurso; }

    @Override
    public String toString() {
        return "Matricula{id=" + idMatricula + ", status='" + status + "', aluno=" + idAluno +
               ", curso=" + idCurso + "}";
    }
}
