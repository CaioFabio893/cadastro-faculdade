package com.example.senac.cadastroFaculdade.controller;

import com.example.senac.cadastroFaculdade.entities.Fornecedor;
import com.example.senac.cadastroFaculdade.repository.FornecedorRepository;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/fornecedores")
public class FornecedorController {

    private final FornecedorRepository fornecedorRepository;

    public FornecedorController(FornecedorRepository fornecedorRepository) {
        this.fornecedorRepository = fornecedorRepository;
    }

    @GetMapping
    public List<Fornecedor> getAll() {
        return fornecedorRepository.findAll();
    }

    @GetMapping("/{id}")
    public Fornecedor getById(@PathVariable Integer id) {
        return fornecedorRepository.findById(id).orElse(null);
    }

    @PostMapping
    public Fornecedor create(@RequestBody Fornecedor fornecedor) {
        return fornecedorRepository.save(fornecedor);
    }

    @PutMapping("/{id}")
    public Fornecedor update(@PathVariable Integer id, @RequestBody Fornecedor fornecedorDetails) {
        return fornecedorRepository.findById(id).map(fornecedor -> {
            fornecedor.setNome(fornecedorDetails.getNome());
            fornecedor.setDataNascimento(fornecedorDetails.getDataNascimento());
            fornecedor.setEndereco(fornecedorDetails.getEndereco());
            fornecedor.setSexo(fornecedorDetails.getSexo());
            fornecedor.setTelefone(fornecedorDetails.getTelefone());
            fornecedor.setCnpj(fornecedorDetails.getCnpj());
            fornecedor.setInscricaoEstadual(fornecedorDetails.getInscricaoEstadual());
            fornecedor.setRazaoSocial(fornecedorDetails.getRazaoSocial());
            fornecedor.setCodigoFornecedor(fornecedorDetails.getCodigoFornecedor());
            fornecedor.setTipoServico(fornecedorDetails.getTipoServico());
            return fornecedorRepository.save(fornecedor);
        }).orElse(null);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        fornecedorRepository.deleteById(id);
    }
}
