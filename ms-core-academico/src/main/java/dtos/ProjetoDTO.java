package dtos;

import java.io.Serializable;
import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotNull;

import models.Projeto;

public class ProjetoDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    private Integer id;

    @JsonFormat(pattern = "dd/MM/yyyy")
    private LocalDate dataSolicitacao;
    
    @JsonFormat(pattern = "dd/MM/yyyy")
    private LocalDate dataInicioPrevista;
    
    @JsonFormat(pattern = "dd/MM/yyyy")
    private LocalDate dataFinalizacao;

    private Integer status;

    @NotNull(message = "O campo TITULO é requerido")
    private String titulo;
    
    @NotNull(message = "O campo OBJETIVO é requerido")
    private String objetivo;
    
    private String escopo;
    private String publicoAlvo;
    
    @NotNull(message = "O campo PROFESSOR é requerido")
    private Integer professor;
    
    private Integer grupo;
    private Integer admin;

    public ProjetoDTO() {}

    public ProjetoDTO(Projeto obj) {
        this.id = obj.getId();
        this.dataSolicitacao = obj.getDataSolicitacao();
        this.dataInicioPrevista = obj.getDataInicioPrevista();
        this.dataFinalizacao = obj.getDataFinalizacao();
        this.status = (obj.getStatus() != null) ? obj.getStatus().getCodigo() : null;
        this.titulo = obj.getTitulo();
        this.objetivo = obj.getObjetivo();
        this.escopo = obj.getEscopo();
        this.publicoAlvo = obj.getPublicoAlvo();
        
        this.professor = obj.getProfessorId();
        this.grupo = (obj.getGrupo() != null) ? obj.getGrupo().getId() : null;
        this.admin = obj.getAdminId();
    }
    
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public LocalDate getDataSolicitacao() { return dataSolicitacao; }
    public void setDataSolicitacao(LocalDate dataSolicitacao) { this.dataSolicitacao = dataSolicitacao; }
    public LocalDate getDataInicioPrevista() { return dataInicioPrevista; }
    public void setDataInicioPrevista(LocalDate dataInicioPrevista) { this.dataInicioPrevista = dataInicioPrevista; }
    public LocalDate getDataFinalizacao() { return dataFinalizacao; }
    public void setDataFinalizacao(LocalDate dataFinalizacao) { this.dataFinalizacao = dataFinalizacao; }
    public Integer getStatus() { return status; }
    public void setStatus(Integer status) { this.status = status; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public String getObjetivo() { return objetivo; }
    public void setObjetivo(String objetivo) { this.objetivo = objetivo; }
    public String getEscopo() { return escopo; }
    public void setEscopo(String escopo) { this.escopo = escopo; }
    public String getPublicoAlvo() { return publicoAlvo; }
    public void setPublicoAlvo(String publicoAlvo) { this.publicoAlvo = publicoAlvo; }
    public Integer getProfessor() { return professor; }
    public void setProfessor(Integer professor) { this.professor = professor; }
    public Integer getGrupo() { return grupo; }
    public void setGrupo(Integer grupo) { this.grupo = grupo; }
    public Integer getAdmin() { return admin; }
    public void setAdmin(Integer admin) { this.admin = admin; }
}
