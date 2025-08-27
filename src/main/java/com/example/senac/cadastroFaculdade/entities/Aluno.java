package com.example.senac.cadastroFaculdade.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import java.util.Date;

@Entity
@Table(name = "alunos")
public class Aluno extends PessoaFisica {

    private String matricula;
    private String curso;

    public Aluno() { }

    public Aluno(Date dataNascimento, String endereco, Integer id, String nome, String sexo,
                 String telefone, String cpf, String rg,
                 String matricula, String curso) {
        super(dataNascimento, endereco, id, nome, sexo, telefone, cpf, rg);
        this.matricula = matricula;
        this.curso = curso;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }
}