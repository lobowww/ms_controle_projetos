package com.projetos.msusuarios.models;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.projetos.msusuarios.models.dtos.AdminDTO;
import com.projetos.msusuarios.models.enums.Perfil;

import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;

@Entity
public class Admin extends Usuario {
    private static final long serialVersionUID = 1L;

    @JsonIgnore
    @OneToMany(mappedBy = "admin")
    private List<Projeto> projetos = new ArrayList<>();

    public Admin() {
        super();
        addPerfil(Perfil.ADMIN);
    }

    public Admin(Integer id, String nome, String email, String senha) {
        super(id, nome, email, senha);
        addPerfil(Perfil.ADMIN);
    }
    
    public Admin(AdminDTO obj) {
        super();
        this.id = obj.getId();
        this.nome = obj.getNome();
        this.email = obj.getEmail();
        this.senha = obj.getSenha();
        this.perfis = obj.getPerfis().stream().map(x -> x.getCodigo()).collect(Collectors.toSet());
        this.dataCriacao = obj.getDataCriacao();
    }

    public List<Projeto> getProjetos() {
        return projetos;
    }

    public void setProjetos(List<Projeto> projetos) {
        this.projetos = projetos;
    }
}