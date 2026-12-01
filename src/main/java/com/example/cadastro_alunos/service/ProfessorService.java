package com.example.cadastro_alunos.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.cadastro_alunos.model.Professor;
import com.example.cadastro_alunos.repository.ProfessorRepository;

@Service
public class ProfessorService {

    private ProfessorRepository professorRepository;
    public ProfessorService(ProfessorRepository professorRepository){
        this.professorRepository=professorRepository;
    }
    
    public Professor cadastrarProfessor(Professor professor){
        return this.professorRepository.save(professor);
    }

    public Professor buscarPorId(Long id){
        return this.professorRepository.findById(id).orElse(null);
    }

    public List<Professor> listarProfessores(){
        return this.professorRepository.findAll();
    }

    public void deletarPorId(Long id){
        this.professorRepository.deleteById(id);
    }

    public Professor atualizaProfessor(Long id,  Professor professorNovosDados){
        Professor professorExistente=this.professorRepository.findById(id).orElse(null);
        if (professorExistente!=null){
            professorExistente.setNome(professorNovosDados.getNome());
            professorExistente.setEmail(professorNovosDados.getEmail());
            professorExistente.setEspecialidade(professorNovosDados.getEspecialidade());
            professorExistente.setCursos(professorNovosDados.getCursos());
            return professorRepository.save(professorExistente);
        }
        return null;
    } 
}
