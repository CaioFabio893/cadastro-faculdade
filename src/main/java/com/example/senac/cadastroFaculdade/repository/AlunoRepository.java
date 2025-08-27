package com.example.senac.cadastroFaculdade.repository;

import com.example.senac.cadastroFaculdade.entities.Aluno;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AlunoRepository extends JpaRepository<Aluno, Integer> {
}
