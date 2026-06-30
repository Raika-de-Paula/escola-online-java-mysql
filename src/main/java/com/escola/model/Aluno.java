package com.escola.model;

import java.time.LocalDate;

public class Aluno {
    private int idAluno;
    private String nome;
    private String cpf;
    private LocalDate dataNascimento;

    public Aluno() {}

    public Aluno(int idAluno, String nome, String cpf, LocalDate dataNascimento) {
        this.idAluno = idAluno;
        this.nome = nome;
        this.cpf = cpf;
        this.dataNascimento = dataNascimento;
    }

    public int getIdAluno() { return idAluno; }
    public void setIdAluno(int idAluno) { this.idAluno = idAluno; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { this.cpf = cpf; }

    public LocalDate getDataNascimento() { return dataNascimento; }
    public void setDataNascimento(LocalDate dataNascimento) { this.dataNascimento = dataNascimento; }

    @Override
    public String toString() {
        return "Aluno{id=" + idAluno + ", nome='" + nome + "', cpf='" + cpf +
               "', nascimento=" + dataNascimento + "}";
    }
}
