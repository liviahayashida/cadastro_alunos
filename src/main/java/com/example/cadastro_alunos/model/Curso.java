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
@Table(name="cursos")
public class Curso {
    
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name="nome", nullable=false)
    private String nome;
    @Column(name="descricao")
    private String descricao;
    @Column (name="cargaHoraria")
    private int cargaHoraria;

    @OneToMany (mappedBy = "cursos")
    private List<Aluno> alunos;
    
    public Long getId(){
        return id;
    }
    
    public String getNome(){
        return nome;
    }

    public void setNome(String nome){
        this.nome=nome;
    }

    public String getDescricao(){
        return descricao;
    }

    public void setDescricao(String descricao){
        this.descricao=descricao;
    }
    
    public int getCargaHoraria(){
        return cargaHoraria;
    }

    public void setCargaHoraria(int cargaHoraria){
        this.cargaHoraria=cargaHoraria;
    }
}
