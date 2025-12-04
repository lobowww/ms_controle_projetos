package models;

import java.io.Serializable;
import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonFormat;

import enums.StatusProjeto;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Projeto implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @JsonFormat(pattern = "dd/MM/yyyy")
    private LocalDate dataSolicitacao;

    @JsonFormat(pattern = "dd/MM/yyyy")
    private LocalDate dataInicioPrevista;

    @JsonFormat(pattern = "dd/MM/yyyy")
    private LocalDate dataFinalizacao;

    private Integer status;

    private String titulo;
    private String objetivo;
    private String escopo;
    private String publicoAlvo;

    private Integer professorId;
    private Integer adminId;

    @ManyToOne
    @JoinColumn(name = "grupo_id")
    private GrupoTrabalho grupo;

    public Projeto() {
        this.dataSolicitacao = LocalDate.now();
    }

    public Integer getId() { 
        return id; 
    }

    public void setId(Integer id) { 
        this.id = id; 
    }

    public LocalDate getDataSolicitacao() { 
        return dataSolicitacao; 
    }

    public void setDataSolicitacao(LocalDate dataSolicitacao) { 
        this.dataSolicitacao = dataSolicitacao; 
    }

    public LocalDate getDataInicioPrevista() { 
        return dataInicioPrevista; 
    }

    public void setDataInicioPrevista(LocalDate dataInicioPrevista) { 
        this.dataInicioPrevista = dataInicioPrevista; 
    }

    public LocalDate getDataFinalizacao() { 
        return dataFinalizacao; 
    }

    public void setDataFinalizacao(LocalDate dataFinalizacao) { 
        this.dataFinalizacao = dataFinalizacao; 
    }

    public String getTitulo() { 
        return titulo; 
    }

    public void setTitulo(String titulo) { 
        this.titulo = titulo; 
    }

    public String getObjetivo() { 
        return objetivo; 
    }

    public void setObjetivo(String objetivo) { 
        this.objetivo = objetivo; 
    }

    public String getEscopo() { 
        return escopo; 
    }

    public void setEscopo(String escopo) { 
        this.escopo = escopo; 
    }

    public String getPublicoAlvo() { 
        return publicoAlvo; 
    }

    public void setPublicoAlvo(String publicoAlvo) { 
        this.publicoAlvo = publicoAlvo; 
    }

    public Integer getProfessorId() { 
        return professorId; 
    }

    public void setProfessorId(Integer professorId) { 
        this.professorId = professorId; 
    }

    public Integer getAdminId() { 
        return adminId; 
    }

    public void setAdminId(Integer adminId) { 
        this.adminId = adminId; 
    }

    public GrupoTrabalho getGrupo() { 
        return grupo; 
    }

    public void setGrupo(GrupoTrabalho grupo) { 
        this.grupo = grupo; 
    }

    public StatusProjeto getStatus() { 
        return StatusProjeto.toEnum(status); 
    }

    public void setStatus(StatusProjeto status) { 
        this.status = status != null ? status.getCodigo() : null; 
    }
}
