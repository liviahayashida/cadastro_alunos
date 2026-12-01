package com.example.cadastro_alunos.model;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity 
@Table(name="professores")
public class Professor{

    @Id 
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    @Column (name="nome", nullable = false)
    private String nome;

    @Column (name="email")
    private String email;

    @Column (name="especialidade")
    private String especialidade;

    @OneToMany (mappedBy = "curso_id")
    private List<Curso> cursos;
    

    public Long getId(){
        return id;
    }

    public String getNome(){
        return nome;
    }

    public String setNome( String nome){
        return this.nome=nome;
    }

    public String getEmail(){
        return email;
    }

    public String setEmail(String email){
        return this.email=email;
    }

    public String getEspecialidade(){
        return especialidade;
    }

    public String setEspecialidade(String especialidade){
        return this.especialidade=especialidade;
    }

    public List<Curso> getCursos(){
        return cursos;
    }

    public List<Curso> setCursos(List<Curso> cursos){
        return this.cursos=cursos;
    }
}
