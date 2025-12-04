package models;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class GrupoTrabalho implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    
    private String nome;
    private Boolean disponivel;

    private Integer coordenadorId; 

    @ElementCollection
    private List<Integer> membrosIds;

    @JsonIgnore
    @OneToMany(mappedBy = "grupo")
    private List<Projeto> projetos;

    public GrupoTrabalho() {}

    public GrupoTrabalho(Integer id, String nome, Boolean disponivel, Integer coordenadorId) {
        this.id = id;
        this.nome = nome;
        this.disponivel = disponivel;
        this.coordenadorId = coordenadorId;
        this.membrosIds = new ArrayList<>();
    }
    
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public Boolean getDisponivel() { return disponivel; }
    public void setDisponivel(Boolean disponivel) { this.disponivel = disponivel; }
    public Integer getCoordenadorId() { return coordenadorId; }
    public void setCoordenadorId(Integer coordenadorId) { this.coordenadorId = coordenadorId; }
    
    public List<Integer> getMembrosIds() { 
        return membrosIds != null ? new ArrayList<>(membrosIds) : new ArrayList<>(); 
    }
    public void setMembrosIds(List<Integer> membrosIds) { 
        this.membrosIds = (membrosIds != null) ? new ArrayList<>(membrosIds) : null; 
    }
    
    public List<Projeto> getProjetos() { 
        return projetos != null ? new ArrayList<>(projetos) : new ArrayList<>(); 
    }
    public void setProjetos(List<Projeto> projetos) { 
        this.projetos = (projetos != null) ? new ArrayList<>(projetos) : null; 
    }
}
