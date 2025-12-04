package repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import models.Projeto;

@Repository
public interface ProjetoRepository extends JpaRepository<Projeto, Integer> {
    
    boolean existsByTitulo(String titulo);
}