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

import com.example.cadastro_alunos.model.Curso;
import com.example.cadastro_alunos.service.CursoService;

@RestController
@RequestMapping ("/curso")
public class CursoController {
    private CursoService cursoService;
    public CursoController(CursoService cursoService){
        this.cursoService=cursoService;
    }

    @PostMapping
    public Curso cadastrar(@RequestBody Curso curso){
    return cursoService.cadastrar(curso);
    }

    @GetMapping ("/{id}")
    public Curso buscaCurso(@PathVariable Long id){
        return cursoService.buscarPorId(id);
    }

    @GetMapping
    public List<Curso> listar(){
        return cursoService.listarCursos();
    }

    @DeleteMapping ("/{id}")
    public void deletarCurso(@PathVariable Long id){
        cursoService.deletarCurso(id);
    }

    @PutMapping ("/{id}")
    public Curso atualizaCurso(@PathVariable Long id, @RequestBody Curso cursoNovosDados){
        return cursoService.atualizaCurso(id, cursoNovosDados);
    }
}
