package com.example.cadastro_alunos.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.cadastro_alunos.model.Professor;

public interface ProfessorRepository extends JpaRepository<Professor, Long>{
    
}
