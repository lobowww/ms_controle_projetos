package com.projetos.msusuarios.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.projetos.msusuarios.models.Aluno;
import com.projetos.msusuarios.models.Usuario;
import com.projetos.msusuarios.models.dtos.AlunoDTO;
import com.projetos.msusuarios.repositories.AlunoRepository;
import com.projetos.msusuarios.repositories.UsuarioRepository;
import com.projetos.msusuarios.services.exceptions.DataIntegrityViolationException;
import com.projetos.msusuarios.services.exceptions.ObjectNotFoundException;

import jakarta.validation.Valid;

@Service
public class AlunoService {

    @Autowired
    private AlunoRepository repository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    public Aluno findById(Integer id) {
        Optional<Aluno> obj = repository.findById(id);
        return obj.orElseThrow(() -> new ObjectNotFoundException("Objeto não encontrado! Id: " + id));
    }

    public List<Aluno> findAll() {
        return repository.findAll();
    }

    public Aluno create(AlunoDTO objDTO) {
        objDTO.setId(null);
        validaPorEmail(objDTO);
        Aluno newObj = new Aluno(objDTO);
        return repository.save(newObj);
    }

    public Aluno update(Integer id, @Valid AlunoDTO objDTO) {
        objDTO.setId(id);
        Aluno oldObj = findById(id);
        validaPorEmail(objDTO);
        oldObj = new Aluno(objDTO);
        return repository.save(oldObj);
    }

    public void delete(Integer id) {
        Aluno obj = findById(id);
        // Regra de integridade: Não deletar aluno se ele estiver em grupos
        if (obj.getGrupos().size() > 0) {
            throw new DataIntegrityViolationException("Aluno possui grupos vinculados e não pode ser deletado!");
        }
        repository.deleteById(id);
    }

    private void validaPorEmail(AlunoDTO objDTO) {
        Optional<Usuario> obj = usuarioRepository.findByEmail(objDTO.getEmail());
        if (obj.isPresent() && obj.get().getId() != objDTO.getId()) {
            throw new DataIntegrityViolationException("E-mail já cadastrado no sistema!");
        }
    }
}