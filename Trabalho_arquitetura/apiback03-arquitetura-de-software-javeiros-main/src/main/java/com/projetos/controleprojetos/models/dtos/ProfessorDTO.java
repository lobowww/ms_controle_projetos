package com.projetos.msusuarios.models.dtos;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.projetos.msusuarios.models.Professor;
import com.projetos.msusuarios.models.enums.Perfil;

import jakarta.validation.constraints.NotNull;

public class ProfessorDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    protected Integer id;
    
    @NotNull(message = "O campo NOME é requerido")
    protected String nome;
    
    @NotNull(message = "O campo EMAIL é requerido")
    protected String email;
    
    @NotNull(message = "O campo SENHA é requerido")
    protected String senha;
    
    @NotNull(message = "O campo ESCOLA é requerido")
    protected String escola;
    
    protected Set<Integer> perfis = new HashSet<>();

    @JsonFormat(pattern = "dd/MM/yyyy")
    protected LocalDate dataCriacao = LocalDate.now();

    public ProfessorDTO() {
        super();
        addPerfil(Perfil.PROFESSOR);
    }

    public ProfessorDTO(Professor obj) {
        super();
        this.id = obj.getId();
        this.nome = obj.getNome();
        this.email = obj.getEmail();
        this.senha = obj.getSenha();
        this.escola = obj.getEscola();
        this.perfis = obj.getPerfis().stream().map(x -> x.getCodigo()).collect(Collectors.toSet());
        this.dataCriacao = obj.getDataCriacao();
        addPerfil(Perfil.PROFESSOR);
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getSenha() { return senha; }
    public void setSenha(String senha) { this.senha = senha; }
    
    public String getEscola() { return escola; }
    public void setEscola(String escola) { this.escola = escola; }

    public Set<Perfil> getPerfis() {
        return perfis.stream().map(x -> Perfil.toEnum(x)).collect(Collectors.toSet());
    }
    public void addPerfil(Perfil perfil) { this.perfis.add(perfil.getCodigo()); }
    public LocalDate getDataCriacao() { return dataCriacao; }
    public void setDataCriacao(LocalDate dataCriacao) { this.dataCriacao = dataCriacao; }
}