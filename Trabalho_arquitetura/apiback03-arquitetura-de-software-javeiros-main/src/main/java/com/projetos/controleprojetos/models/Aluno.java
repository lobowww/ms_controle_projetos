package com.projetos.msusuarios.models;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.projetos.msusuarios.models.dtos.AlunoDTO;
import com.projetos.msusuarios.models.enums.Perfil;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToMany;

@Entity
public class Aluno extends Usuario {
    private static final long serialVersionUID = 1L;

    @JsonIgnore
    @ManyToMany(mappedBy = "membros")
    private List<GrupoTrabalho> grupos = new ArrayList<>();

    public Aluno() {
        super();
        addPerfil(Perfil.ALUNO);
    }

    public Aluno(Integer id, String nome, String email, String senha) {
        super(id, nome, email, senha);
        addPerfil(Perfil.ALUNO);
    }

    // Construtor para conversão DTO -> Entity
    public Aluno(AlunoDTO obj) {
        super();
        this.id = obj.getId();
        this.nome = obj.getNome();
        this.email = obj.getEmail();
        this.senha = obj.getSenha();
        this.perfis = obj.getPerfis().stream().map(x -> x.getCodigo()).collect(Collectors.toSet());
        this.dataCriacao = obj.getDataCriacao();
    }

    public List<GrupoTrabalho> getGrupos() {
        return grupos;
    }

    public void setGrupos(List<GrupoTrabalho> grupos) {
        this.grupos = grupos;
    }
}