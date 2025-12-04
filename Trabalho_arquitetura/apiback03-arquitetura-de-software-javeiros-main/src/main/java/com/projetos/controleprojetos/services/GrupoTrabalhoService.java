package com.projetos.msusuarios.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.projetos.msusuarios.models.Aluno;
import com.projetos.msusuarios.models.GrupoTrabalho;
import com.projetos.msusuarios.models.Professor;
import com.projetos.msusuarios.models.dtos.GrupoTrabalhoDTO;
import com.projetos.msusuarios.repositories.AlunoRepository;
import com.projetos.msusuarios.repositories.GrupoTrabalhoRepository;
import com.projetos.msusuarios.services.exceptions.DataIntegrityViolationException;
import com.projetos.msusuarios.services.exceptions.ObjectNotFoundException;

import jakarta.validation.Valid;

@Service
public class GrupoTrabalhoService {

    @Autowired
    private GrupoTrabalhoRepository repository;

    @Autowired
    private AlunoRepository alunoRepository; 
    
    @Autowired
    private ProfessorService professorService;

    public GrupoTrabalho findById(Integer id) {
        Optional<GrupoTrabalho> obj = repository.findById(id);
        return obj.orElseThrow(() -> new ObjectNotFoundException("Grupo não encontrado! Id: " + id));
    }

    public List<GrupoTrabalho> findAll() {
        return repository.findAll();
    }

    public GrupoTrabalho create(@Valid GrupoTrabalhoDTO objDTO) {
        objDTO.setId(null);
        return repository.save(newGrupo(objDTO));
    }

    public GrupoTrabalho update(Integer id, @Valid GrupoTrabalhoDTO objDTO) {
        objDTO.setId(id);
        GrupoTrabalho oldObj = findById(id); 
        oldObj = newGrupo(objDTO);
        return repository.save(oldObj);
    }

    public void delete(Integer id) {
        GrupoTrabalho obj = findById(id);
        if (obj.getProjetos().size() > 0) {
            throw new DataIntegrityViolationException("Grupo possui projetos vinculados e não pode ser deletado!");
        }
        repository.deleteById(id);
    }

    private GrupoTrabalho newGrupo(GrupoTrabalhoDTO objDTO) {
        GrupoTrabalho grupo = new GrupoTrabalho();
        
        if (objDTO.getId() != null) {
            grupo.setId(objDTO.getId());
        }
        
        grupo.setNome(objDTO.getNome());
        grupo.setDisponivel(objDTO.getDisponivel());

        if(objDTO.getCoordenador() != null) {
            Professor coord = professorService.findById(objDTO.getCoordenador());
            grupo.setCoordenador(coord);
        }

        if(objDTO.getAlunosIds() != null && !objDTO.getAlunosIds().isEmpty()) {
            List<Aluno> alunos = alunoRepository.findAllById(objDTO.getAlunosIds());
            grupo.setMembros(alunos);
        }

        return grupo;
    }
}