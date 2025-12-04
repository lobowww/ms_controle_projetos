package com.projetos.msusuarios.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.projetos.msusuarios.models.Admin;
import com.projetos.msusuarios.models.Usuario;
import com.projetos.msusuarios.models.dtos.AdminDTO;
import com.projetos.msusuarios.repositories.AdminRepository;
import com.projetos.msusuarios.repositories.UsuarioRepository;
import com.projetos.msusuarios.services.exceptions.DataIntegrityViolationException;
import com.projetos.msusuarios.services.exceptions.ObjectNotFoundException;

import jakarta.validation.Valid;

@Service
public class AdminService {

    @Autowired
    private AdminRepository repository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    public Admin findById(Integer id) {
        Optional<Admin> obj = repository.findById(id);
        return obj.orElseThrow(() -> new ObjectNotFoundException("Objeto não encontrado! Id: " + id));
    }

    public List<Admin> findAll() {
        return repository.findAll();
    }

    public Admin create(AdminDTO objDTO) {
        objDTO.setId(null);
        validaPorEmail(objDTO);
        Admin newObj = new Admin(objDTO);
        return repository.save(newObj);
    }

    public Admin update(Integer id, @Valid AdminDTO objDTO) {
        objDTO.setId(id);
        Admin oldObj = findById(id);
        validaPorEmail(objDTO);
        oldObj = new Admin(objDTO);
        return repository.save(oldObj);
    }

    public void delete(Integer id) {
        Admin obj = findById(id);
        // Regra de integridade: Não deletar Admin se ele estiver em grupos
        if (obj.getProjetos().size() > 0) {
            throw new DataIntegrityViolationException("Admin possui projetos vinculados e não pode ser deletado!");
        }
        repository.deleteById(id);
    }

    private void validaPorEmail(AdminDTO objDTO) {
        Optional<Usuario> obj = usuarioRepository.findByEmail(objDTO.getEmail());
        if (obj.isPresent() && obj.get().getId() != objDTO.getId()) {
            throw new DataIntegrityViolationException("E-mail já cadastrado no sistema!");
        }
    }
}