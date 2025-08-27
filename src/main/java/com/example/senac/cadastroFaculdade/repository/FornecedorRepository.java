package com.example.senac.cadastroFaculdade.repository;

import com.example.senac.cadastroFaculdade.entities.Fornecedor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FornecedorRepository extends JpaRepository<Fornecedor, Integer> {
}