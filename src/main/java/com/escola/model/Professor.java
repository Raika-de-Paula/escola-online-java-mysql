package com.escola.model;

import java.time.LocalDate;

public class Professor {
    private int idProfessor;
    private String nome;
    private String cpf;
    private LocalDate dataNascimento;
    private String titulacao;
    private String biografia;

    public Professor() {}

    public Professor(int idProfessor, String nome, String cpf, LocalDate dataNascimento,
                      String titulacao, String biografia) {
        this.idProfessor = idProfessor;
        this.nome = nome;
        this.cpf = cpf;
        this.dataNascimento = dataNascimento;
        this.titulacao = titulacao;
        this.biografia = biografia;
    }

    public int getIdProfessor() { return idProfessor; }
    public void setIdProfessor(int idProfessor) { this.idProfessor = idProfessor; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { this.cpf = cpf; }

    public LocalDate getDataNascimento() { return dataNascimento; }
    public void setDataNascimento(LocalDate dataNascimento) { this.dataNascimento = dataNascimento; }

    public String getTitulacao() { return titulacao; }
    public void setTitulacao(String titulacao) { this.titulacao = titulacao; }

    public String getBiografia() { return biografia; }
    public void setBiografia(String biografia) { this.biografia = biografia; }

    @Override
    public String toString() {
        return "Professor{id=" + idProfessor + ", nome='" + nome + "', titulacao='" + titulacao + "'}";
    }
}
