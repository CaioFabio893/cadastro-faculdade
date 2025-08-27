package com.example.senac.cadastroFaculdade.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import java.util.Date;

@Entity
@Table(name = "pessoas_fisicas")
public class PessoaFisica extends Pessoa {

    private String cpf;
    private String rg;

    public PessoaFisica() { }

    public PessoaFisica(Date dataNascimento, String endereco, Integer id, String nome, String sexo, String telefone, String cpf, String rg) {
        super(dataNascimento, endereco, id, nome, sexo, telefone);
        this.cpf = cpf;
        this.rg = rg;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getRg() {
        return rg;
    }

    public void setRg(String rg) {
        this.rg = rg;
    }
}
