package services;

import java.util.Arrays;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import models.Usuario;
import repositories.UsuarioRepository;

@Service
public class DBService {

    @Autowired
    private UsuarioRepository usuarioRepository;
    
    @Autowired
    private BCryptPasswordEncoder encoder;

    public void instanciaDB() {
        Usuario a1 = new Usuario(null, "João Silva", "joao@email.com", encoder.encode("123"), Usuario.Role.ALUNO);
        Usuario a2 = new Usuario(null, "Maria Souza", "maria@email.com", encoder.encode("123"), Usuario.Role.ALUNO);
        
        Usuario p1 = new Usuario(null, "Prof. Xavier", "xavier@email.com", encoder.encode("123"), Usuario.Role.PROFESSOR);
        
        Usuario adm1 = new Usuario(null, "Admin Chefe", "admin@email.com", encoder.encode("123"), Usuario.Role.ADMIN);

        usuarioRepository.saveAll(Arrays.asList(a1, a2, p1, adm1));
    }
}
