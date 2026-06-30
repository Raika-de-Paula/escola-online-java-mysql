package com.escola.model;

public class Curso {
    private int idCurso;
    private String nome;
    private String descricao;
    private int cargaHoraria;
    private int idProfessor;

    public Curso() {}

    public Curso(int idCurso, String nome, String descricao, int cargaHoraria, int idProfessor) {
        this.idCurso = idCurso;
        this.nome = nome;
        this.descricao = descricao;
        this.cargaHoraria = cargaHoraria;
        this.idProfessor = idProfessor;
    }

    public int getIdCurso() { return idCurso; }
    public void setIdCurso(int idCurso) { this.idCurso = idCurso; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public int getCargaHoraria() { return cargaHoraria; }
    public void setCargaHoraria(int cargaHoraria) { this.cargaHoraria = cargaHoraria; }

    public int getIdProfessor() { return idProfessor; }
    public void setIdProfessor(int idProfessor) { this.idProfessor = idProfessor; }

    @Override
    public String toString() {
        return "Curso{id=" + idCurso + ", nome='" + nome + "', cargaHoraria=" + cargaHoraria +
               ", idProfessor=" + idProfessor + "}";
    }
}
