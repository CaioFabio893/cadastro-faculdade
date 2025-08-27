package com.example.senac.cadastroFaculdade.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import java.util.Date;

@Entity
@Table(name = "professores")
public class Professor extends PessoaFisica {

    private String siape;
    private String departamento;
    private Double salario;

    public Professor() { }

    public Professor(Date dataNascimento, String endereco, Integer id, String nome, String sexo,
                     String telefone, String cpf, String rg, String siape, String departamento, Double salario) {
        super(dataNascimento, endereco, id, nome, sexo, telefone, cpf, rg);
        this.siape = siape;
        this.departamento = departamento;
        this.salario = salario;
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    public Double getSalario() {
        return salario;
    }

    public void setSalario(Double salario) {
        this.salario = salario;
    }

    public String getSiape() {
        return siape;
    }

    public void setSiape(String siape) {
        this.siape = siape;
    }
}