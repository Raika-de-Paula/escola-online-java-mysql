package com.escola.model;

import java.time.LocalDate;

public class Avaliacao {
    private int idAvaliacao;
    private LocalDate dataAvaliacao;
    private double nota;
    private int idAluno;
    private int idCurso;

    public Avaliacao() {}

    public Avaliacao(int idAvaliacao, LocalDate dataAvaliacao, double nota, int idAluno, int idCurso) {
        this.idAvaliacao = idAvaliacao;
        this.dataAvaliacao = dataAvaliacao;
        this.nota = nota;
        this.idAluno = idAluno;
        this.idCurso = idCurso;
    }

    public int getIdAvaliacao() { return idAvaliacao; }
    public void setIdAvaliacao(int idAvaliacao) { this.idAvaliacao = idAvaliacao; }

    public LocalDate getDataAvaliacao() { return dataAvaliacao; }
    public void setDataAvaliacao(LocalDate dataAvaliacao) { this.dataAvaliacao = dataAvaliacao; }

    public double getNota() { return nota; }
    public void setNota(double nota) { this.nota = nota; }

    public int getIdAluno() { return idAluno; }
    public void setIdAluno(int idAluno) { this.idAluno = idAluno; }

    public int getIdCurso() { return idCurso; }
    public void setIdCurso(int idCurso) { this.idCurso = idCurso; }

    @Override
    public String toString() {
        return "Avaliacao{id=" + idAvaliacao + ", nota=" + nota + ", aluno=" + idAluno +
               ", curso=" + idCurso + "}";
    }
}
