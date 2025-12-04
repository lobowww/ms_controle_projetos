package dtos;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import jakarta.validation.constraints.NotNull;
import models.GrupoTrabalho;

public class GrupoTrabalhoDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    private Integer id;
    
    @NotNull(message = "O campo NOME é requerido")
    private String nome;
    
    private Boolean disponivel;

    private Integer coordenador; 
    private List<Integer> alunosIds;

    public GrupoTrabalhoDTO() {}

    public GrupoTrabalhoDTO(GrupoTrabalho obj) {
        this.id = obj.getId();
        this.nome = obj.getNome();
        this.disponivel = obj.getDisponivel();
        this.coordenador = obj.getCoordenadorId();
        this.alunosIds = (obj.getMembrosIds() != null) ? new ArrayList<>(obj.getMembrosIds()) : null;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public Boolean getDisponivel() { return disponivel; }
    public void setDisponivel(Boolean disponivel) { this.disponivel = disponivel; }
    public Integer getCoordenador() { return coordenador; }
    public void setCoordenador(Integer coordenador) { this.coordenador = coordenador; }
    public List<Integer> getAlunosIds() { return alunosIds; }
    public void setAlunosIds(List<Integer> alunosIds) { this.alunosIds = alunosIds; }
}
