package com.example.senac.cadastroFaculdade.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import java.util.Date;

@Entity
@Table(name = "fornecedores")
public class Fornecedor extends PessoaJuridica {

    private String codigoFornecedor;
    private String tipoServico;

    public Fornecedor() { }

    public Fornecedor(Date dataNascimento, String endereco, Integer id, String nome, String sexo,
                      String telefone, String cnpj, String inscricaoEstadual, String razaoSocial,
                      String codigoFornecedor, String tipoServico) {
        super(dataNascimento, endereco, id, nome, sexo, telefone, cnpj, inscricaoEstadual, razaoSocial);
        this.codigoFornecedor = codigoFornecedor;
        this.tipoServico = tipoServico;
    }

    public String getCodigoFornecedor() {
        return codigoFornecedor;
    }

    public void setCodigoFornecedor(String codigoFornecedor) {
        this.codigoFornecedor = codigoFornecedor;
    }

    public String getTipoServico() {
        return tipoServico;
    }

    public void setTipoServico(String tipoServico) {
        this.tipoServico = tipoServico;
    }
}
