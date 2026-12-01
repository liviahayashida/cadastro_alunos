package com.example.cadastro_alunos.model;

import java.util.List;

import org.hibernate.annotations.ManyToAny;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table (name="alunos")
public class Aluno {

    @Id 
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    @Column (name="nome", nullable = false)
    private String nome;
    @Column (name="email", nullable = false)
    private String email;
    @ManyToOne
    @JoinColumn(name="curso_id")
    private Curso curso;

    public String getNome(){
        return nome;
    }
    public void setNome(String nome){
        this.nome=nome;
    }

    public String getEmail(){
        return email;
    }

    public void setEmail(String email){
        this.email=email;
    }

    public Curso getCurso(){
        return curso;
    }

    public Curso setCurso(Curso curso){
        return this.curso=curso;
    }
    
}

