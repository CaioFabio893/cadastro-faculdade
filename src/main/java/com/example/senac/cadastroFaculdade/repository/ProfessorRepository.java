package com.example.senac.cadastroFaculdade.repository;

import com.example.senac.cadastroFaculdade.entities.Professor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProfessorRepository extends JpaRepository<Professor, Integer> {
}