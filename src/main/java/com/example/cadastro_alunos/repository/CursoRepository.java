package com.example.cadastro_alunos.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.cadastro_alunos.model.Curso;

public interface CursoRepository extends JpaRepository<Curso, Long> {
    
}
