package com.projetos.msusuarios.models.dtos;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import com.projetos.msusuarios.models.GrupoTrabalho;

import jakarta.validation.constraints.NotNull;

public class GrupoTrabalhoDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    private Integer id;
    
    @NotNull(message = "O campo NOME é requerido")
    private String nome;
    
    private Boolean disponivel;

    private List<Integer> alunosIds = new ArrayList<>();
    
    private List<String> nomesAlunos = new ArrayList<>();

    @NotNull(message = "O campo COORDENADOR é requerido")
    private Integer coordenador;
    private String nomeCoordenador;

    public GrupoTrabalhoDTO() {
        super();
    }

    public GrupoTrabalhoDTO(GrupoTrabalho obj) {
        super();
        this.id = obj.getId();
        this.nome = obj.getNome();
        this.disponivel = obj.getDisponivel();
        
        if(obj.getMembros() != null) {
            this.alunosIds = obj.getMembros().stream().map(x -> x.getId()).collect(Collectors.toList());
            this.nomesAlunos = obj.getMembros().stream().map(x -> x.getNome()).collect(Collectors.toList());
        }
        
        if(obj.getCoordenador() != null) {
            this.coordenador = obj.getCoordenador().getId();
            this.nomeCoordenador = obj.getCoordenador().getNome();
        }
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public Boolean getDisponivel() { return disponivel; }
    public void setDisponivel(Boolean disponivel) { this.disponivel = disponivel; }
    public List<Integer> getAlunosIds() { return alunosIds; }
    public void setAlunosIds(List<Integer> alunosIds) { this.alunosIds = alunosIds; }
    public List<String> getNomesAlunos() { return nomesAlunos; }
    public void setNomesAlunos(List<String> nomesAlunos) { this.nomesAlunos = nomesAlunos; }
    
    public Integer getCoordenador() { return coordenador; }
    public void setCoordenador(Integer coordenador) { this.coordenador = coordenador; }
    public String getNomeCoordenador() { return nomeCoordenador; }
    public void setNomeCoordenador(String nomeCoordenador) { this.nomeCoordenador = nomeCoordenador; }
}