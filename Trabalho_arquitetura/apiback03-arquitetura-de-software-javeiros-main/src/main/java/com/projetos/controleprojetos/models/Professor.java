package com.projetos.msusuarios.models;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.projetos.msusuarios.models.dtos.ProfessorDTO;
import com.projetos.msusuarios.models.enums.Perfil;

import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;

@Entity
public class Professor extends Usuario {
    private static final long serialVersionUID = 1L;

    private String escola;

    @JsonIgnore
    @OneToMany(mappedBy = "professor")
    private List<Projeto> projetos = new ArrayList<>();

    public Professor() {
        super();
        addPerfil(Perfil.PROFESSOR);
    }

    public Professor(Integer id, String nome, String email, String senha, String escola) {
        super(id, nome, email, senha);
        this.escola = escola;
        addPerfil(Perfil.PROFESSOR);
    }
    
    public Professor(ProfessorDTO obj) {
        super();
        this.id = obj.getId();
        this.nome = obj.getNome();
        this.email = obj.getEmail();
        this.senha = obj.getSenha();
        this.escola = obj.getEscola();
        this.perfis = obj.getPerfis().stream().map(x -> x.getCodigo()).collect(Collectors.toSet());
        this.dataCriacao = obj.getDataCriacao();
    }

    public String getEscola() {
        return escola;
    }

    public void setEscola(String escola) {
        this.escola = escola;
    }

    public List<Projeto> getProjetos() {
        return projetos;
    }

    public void setProjetos(List<Projeto> projetos) {
        this.projetos = projetos;
    }
}