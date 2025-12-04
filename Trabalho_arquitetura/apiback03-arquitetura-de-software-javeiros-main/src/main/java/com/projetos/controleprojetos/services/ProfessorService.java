package com.projetos.msusuarios.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.projetos.msusuarios.models.Professor;
import com.projetos.msusuarios.models.Usuario;
import com.projetos.msusuarios.models.dtos.ProfessorDTO;
import com.projetos.msusuarios.repositories.ProfessorRepository;
import com.projetos.msusuarios.repositories.UsuarioRepository;
import com.projetos.msusuarios.services.exceptions.DataIntegrityViolationException;
import com.projetos.msusuarios.services.exceptions.ObjectNotFoundException;

import jakarta.validation.Valid;

@Service
public class ProfessorService {

    @Autowired
    private ProfessorRepository repository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    public Professor findById(Integer id) {
        Optional<Professor> obj = repository.findById(id);
        return obj.orElseThrow(() -> new ObjectNotFoundException("Objeto não encontrado! Id: " + id));
    }

    public List<Professor> findAll() {
        return repository.findAll();
    }

    public Professor create(ProfessorDTO objDTO) {
        objDTO.setId(null);
        validaPorEmail(objDTO);
        Professor newObj = new Professor(objDTO);
        return repository.save(newObj);
    }

    public Professor update(Integer id, @Valid ProfessorDTO objDTO) {
        objDTO.setId(id);
        Professor oldObj = findById(id);
        validaPorEmail(objDTO);
        oldObj = new Professor(objDTO);
        return repository.save(oldObj);
    }

    public void delete(Integer id) {
        Professor obj = findById(id);
        // Regra de integridade: Não deletar Professor se ele estiver em grupos
        if (obj.getProjetos().size() > 0) {
            throw new DataIntegrityViolationException("Professor possui projetos vinculados e não pode ser deletado!");
        }
        repository.deleteById(id);
    }

    private void validaPorEmail(ProfessorDTO objDTO) {
        Optional<Usuario> obj = usuarioRepository.findByEmail(objDTO.getEmail());
        if (obj.isPresent() && obj.get().getId() != objDTO.getId()) {
            throw new DataIntegrityViolationException("E-mail já cadastrado no sistema!");
        }
    }
}