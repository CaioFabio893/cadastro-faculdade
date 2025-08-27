package com.example.senac.cadastroFaculdade.controller;


import com.example.senac.cadastroFaculdade.entities.Aluno;
import com.example.senac.cadastroFaculdade.repository.AlunoRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/alunos")
public class AlunoController {

    private final AlunoRepository alunoRepository;

    public AlunoController(AlunoRepository alunoRepository) {
        this.alunoRepository = alunoRepository;
    }

    @GetMapping
    public List<Aluno> getAll() {
        return alunoRepository.findAll();
    }

    @GetMapping("/{id}")
    public Aluno getById(@PathVariable Integer id) {
        return alunoRepository.findById(id).orElse(null);
    }

    @PostMapping
    public Aluno create(@RequestBody Aluno aluno) {
        return alunoRepository.save(aluno);
    }

    @PutMapping("/{id}")
    public Aluno update(@PathVariable Integer id, @RequestBody Aluno alunoDetails) {
        return alunoRepository.findById(id).map(aluno -> {
            aluno.setNome(alunoDetails.getNome());
            aluno.setDataNascimento(alunoDetails.getDataNascimento());
            aluno.setEndereco(alunoDetails.getEndereco());
            aluno.setSexo(alunoDetails.getSexo());
            aluno.setTelefone(alunoDetails.getTelefone());
            aluno.setCpf(alunoDetails.getCpf());
            aluno.setRg(alunoDetails.getRg());
            aluno.setMatricula(alunoDetails.getMatricula());
            aluno.setCurso(alunoDetails.getCurso());
            return alunoRepository.save(aluno);
        }).orElse(null);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        alunoRepository.deleteById(id);
    }
}
