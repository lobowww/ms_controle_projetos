package services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import models.Usuario;
import repositories.UsuarioRepository;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository repository;

    public List<Usuario> findAll() {
        return repository.findAll();
    }

    public Optional<Usuario> findById(Integer id) {
        return repository.findById(id);
    }

    public Usuario create(Usuario usuario) {
        return repository.save(usuario);
    }

    public Usuario update(Integer id, Usuario usuario) {
        Optional<Usuario> optional = repository.findById(id);
        if (optional.isPresent()) {
            Usuario existing = optional.get();
            existing.setNome(usuario.getNome());
            existing.setEmail(usuario.getEmail());
            existing.setSenha(usuario.getSenha());
            existing.setRole(usuario.getRole());
            return repository.save(existing);
        } else {
            throw new RuntimeException("Usuário não encontrado: " + id);
        }
    }

    public void delete(Integer id) {
        repository.deleteById(id);
    }
}
