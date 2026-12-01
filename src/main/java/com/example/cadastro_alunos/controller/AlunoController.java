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

import com.example.cadastro_alunos.model.Aluno;
import com.example.cadastro_alunos.service.AlunoService;

@RestController 
@RequestMapping("/alunos")
public class AlunoController {
    private AlunoService alunoService;
    public AlunoController(AlunoService alunoService){
    this.alunoService=alunoService;
}

@PostMapping 
public Aluno cadastrar( @RequestBody Aluno aluno){
    return alunoService.cadastrar(aluno);
}

@GetMapping 
public List<Aluno> listarTodos(){
    return alunoService.listarTodos();
}

@GetMapping ("/{id}")
public Aluno buscarPorId (@PathVariable Long id){
    return alunoService.buscarPorId(id);
}

@PutMapping("/{id}")
public Aluno atualizar( @PathVariable Long id, @RequestBody Aluno alunoNovosDados){
    return alunoService.atualizar(id, alunoNovosDados);
}

@DeleteMapping("/{id}")
public void deletarAluno (@PathVariable Long id){
    alunoService.excluirPorId(id);
}
}
