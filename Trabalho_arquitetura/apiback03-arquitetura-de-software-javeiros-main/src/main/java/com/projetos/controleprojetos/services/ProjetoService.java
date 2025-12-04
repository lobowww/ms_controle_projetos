package com.projetos.msusuarios.services;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.projetos.msusuarios.models.Admin;
import com.projetos.msusuarios.models.GrupoTrabalho;
import com.projetos.msusuarios.models.Professor;
import com.projetos.msusuarios.models.Projeto;
import com.projetos.msusuarios.models.dtos.ProjetoDTO;
import com.projetos.msusuarios.models.enums.StatusProjeto;
import com.projetos.msusuarios.repositories.ProjetoRepository;
import com.projetos.msusuarios.services.exceptions.DataIntegrityViolationException;
import com.projetos.msusuarios.services.exceptions.ObjectNotFoundException;

import jakarta.validation.Valid;

@Service
public class ProjetoService {

    @Autowired
    private ProjetoRepository repository;

    @Autowired
    private ProfessorService professorService;

    @Autowired
    private AdminService adminService;

    @Autowired
    private GrupoTrabalhoService grupoService;

    public Projeto findById(Integer id) {
        Optional<Projeto> obj = repository.findById(id);
        return obj.orElseThrow(() -> new ObjectNotFoundException("Projeto não encontrado! ID: " + id));
    }

    public List<Projeto> findAll() {
        return repository.findAll();
    }

    public Projeto create(@Valid ProjetoDTO objDTO) {
        if (repository.existsByTitulo(objDTO.getTitulo())) {
            throw new DataIntegrityViolationException("Já existe um projeto cadastrado com este título. A solicitação foi cancelada.");
        }

        return repository.save(newProjeto(objDTO, true));
    }

    public Projeto update(Integer id, @Valid ProjetoDTO objDTO) {
        objDTO.setId(id);
        Projeto oldObj = findById(id);
        
        Projeto newObj = newProjeto(objDTO, false);        
        return repository.save(newObj);
    }

    private Projeto newProjeto(ProjetoDTO obj, boolean isCreate) {
        Professor professor = professorService.findById(obj.getProfessor());
        
        GrupoTrabalho grupo = null;
        if (!isCreate && obj.getGrupo() != null) {
            grupo = grupoService.findById(obj.getGrupo());
        }
        
        Admin admin = null;
        if(obj.getAdmin() != null) {
            admin = adminService.findById(obj.getAdmin());
        }

        Projeto projeto = new Projeto();
        if(obj.getId() != null) {
            projeto.setId(obj.getId());
        }

        if (isCreate) {
            projeto.setStatus(StatusProjeto.AGUARDANDO);
        } else {
            if(obj.getStatus() != null) {
                projeto.setStatus(StatusProjeto.toEnum(obj.getStatus()));
            }
            
            if(projeto.getStatus().equals(StatusProjeto.FINALIZADO)) {
                projeto.setDataFinalizacao(LocalDate.now());
            }
        }
        projeto.setProfessor(professor);
        projeto.setGrupo(grupo);
        projeto.setAdmin(admin);
        
        projeto.setTitulo(obj.getTitulo());
        projeto.setObjetivo(obj.getObjetivo());
        projeto.setEscopo(obj.getEscopo());
        projeto.setPublicoAlvo(obj.getPublicoAlvo());
        
        if (obj.getDataInicioPrevista() != null) {
            projeto.setDataInicioPrevista(obj.getDataInicioPrevista());
        }
        
        return projeto;
    }
}