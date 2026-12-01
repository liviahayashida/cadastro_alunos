package com.example.cadastro_alunos.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.cadastro_alunos.model.Professor;
import com.example.cadastro_alunos.service.ProfessorService;

@RestController 
@RequestMapping ("/professor")
public class ProfessorController {
    private ProfessorService professorService;
    public ProfessorController (ProfessorService professorService){
        this.professorService=professorService;
    }

    @PostMapping
    public Professor cadastrarProfessor(@RequestBody Professor professor){
        return professorService.cadastrarProfessor(professor);
    }

    @GetMapping ("/{id}")
    public Professor buscarProfessor(@PathVariable Long id){
        return professorService.buscarPorId(id);
    }

    @GetMapping 
    public List<Professor> listarProfessores(){
        return professorService.listarProfessores();
    }

    @PutMapping ("/{id}")
    public Professor atualizarProfessor(@RequestBody Professor professorNovosDados, @PathVariable  Long id){
        return professorService.atualizaProfessor(id, professorNovosDados);
    }

    @DeleteMapping ("/{id}")
    public void deletarProfesor( @PathVariable Long id){
        professorService.deletarPorId(id);
    }
}
