package com.example.cadastro_alunos.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.cadastro_alunos.model.Curso;
import com.example.cadastro_alunos.repository.CursoRepository;

@Service
public class CursoService {
    private CursoRepository cursoRepository;
    public CursoService(CursoRepository cursoRepository){
        this.cursoRepository=cursoRepository;
    }

    public Curso cadastrar(Curso curso){
        return this.cursoRepository.save(curso);
    }

    public List<Curso> listarCursos(){
        return this.cursoRepository.findAll();
    }

    public Curso buscarPorId(Long id){
        return this.cursoRepository.findById(id).orElse(null);
    }

    public void deletarCurso(Long id){
        this.cursoRepository.deleteById(id);
    }

    public Curso atualizaCurso(Long id, Curso cursoNovosDados){
        Curso cursoExistente =cursoRepository.findById(id).orElse(null);
        if (cursoExistente!=null){
            cursoExistente.setNome(cursoNovosDados.getNome());
            cursoExistente.setDescricao(cursoNovosDados.getDescricao());
            cursoExistente.setCargaHoraria(cursoNovosDados.getCargaHoraria());
            return cursoRepository.save(cursoExistente);
        }
        return null;
        
    }

}
