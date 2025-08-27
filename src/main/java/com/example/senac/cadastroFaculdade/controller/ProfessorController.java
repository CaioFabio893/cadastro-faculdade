package com.example.senac.cadastroFaculdade.controller;


import com.example.senac.cadastroFaculdade.entities.Professor;
import com.example.senac.cadastroFaculdade.repository.ProfessorRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/professores")
public class ProfessorController {

    private final ProfessorRepository professorRepository;

    public ProfessorController(ProfessorRepository professorRepository) {
        this.professorRepository = professorRepository;
    }

    @GetMapping
    public List<Professor> getAll() {
        return professorRepository.findAll();
    }

    @GetMapping("/{id}")
    public Professor getById(@PathVariable Integer id) {
        return professorRepository.findById(id).orElse(null);
    }

    @PostMapping
    public Professor create(@RequestBody Professor professor) {
        return professorRepository.save(professor);
    }

    @PutMapping("/{id}")
    public Professor update(@PathVariable Integer id, @RequestBody Professor professorDetails) {
        return professorRepository.findById(id).map(professor -> {
            professor.setNome(professorDetails.getNome());
            professor.setDataNascimento(professorDetails.getDataNascimento());
            professor.setEndereco(professorDetails.getEndereco());
            professor.setSexo(professorDetails.getSexo());
            professor.setTelefone(professorDetails.getTelefone());
            professor.setCpf(professorDetails.getCpf());
            professor.setRg(professorDetails.getRg());
            professor.setSiape(professorDetails.getSiape());
            professor.setDepartamento(professorDetails.getDepartamento());
            professor.setSalario(professorDetails.getSalario());
            return professorRepository.save(professor);
        }).orElse(null);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        professorRepository.deleteById(id);
    }
}