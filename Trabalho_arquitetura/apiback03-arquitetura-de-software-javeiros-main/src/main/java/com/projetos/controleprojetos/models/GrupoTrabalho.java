package com.projetos.msusuarios.models;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;

@Entity
public class GrupoTrabalho implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String nome;
    private Boolean disponivel;

    @ManyToOne
    @JoinColumn(name = "coordenador_id")
    private Professor coordenador;

    @ManyToMany
    @JoinTable(name = "GRUPO_MEMBROS", 
               joinColumns = @JoinColumn(name = "grupo_id"), 
               inverseJoinColumns = @JoinColumn(name = "aluno_id"))
    private List<Aluno> membros = new ArrayList<>();

    @JsonIgnore
    @OneToMany(mappedBy = "grupo")
    private List<Projeto> projetos = new ArrayList<>();

    public GrupoTrabalho() {
        super();
    }

    public GrupoTrabalho(Integer id, String nome, Boolean disponivel, Professor coordenador) {
        super();
        this.id = id;
        this.nome = nome;
        this.disponivel = disponivel;
        this.coordenador = coordenador;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public Boolean getDisponivel() { return disponivel; }
    public void setDisponivel(Boolean disponivel) { this.disponivel = disponivel; }
    
    public Professor getCoordenador() { return coordenador; }
    public void setCoordenador(Professor coordenador) { this.coordenador = coordenador; }

    public List<Aluno> getMembros() { return membros; }
    public void setMembros(List<Aluno> membros) { this.membros = membros; }
    public List<Projeto> getProjetos() { return projetos; }
    public void setProjetos(List<Projeto> projetos) { this.projetos = projetos; }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((id == null) ? 0 : id.hashCode());
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null) return false;
        if (getClass() != obj.getClass()) return false;
        GrupoTrabalho other = (GrupoTrabalho) obj;
        if (id == null) {
            if (other.id != null) return false;
        } else if (!id.equals(other.id)) return false;
        return true;
    }
}