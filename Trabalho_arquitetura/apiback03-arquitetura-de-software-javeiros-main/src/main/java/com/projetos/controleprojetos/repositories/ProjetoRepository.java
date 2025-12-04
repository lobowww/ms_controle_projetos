package com.projetos.msusuarios.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import com.projetos.msusuarios.models.Projeto;

public interface ProjetoRepository extends JpaRepository<Projeto, Integer> {
    boolean existsByTitulo(String titulo);
}