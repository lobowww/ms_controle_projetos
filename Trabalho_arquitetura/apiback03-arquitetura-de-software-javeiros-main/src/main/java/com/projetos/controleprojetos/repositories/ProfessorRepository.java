package com.projetos.msusuarios.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import com.projetos.msusuarios.models.Professor;

public interface ProfessorRepository extends JpaRepository<Professor, Integer> {
}