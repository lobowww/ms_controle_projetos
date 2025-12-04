package com.projetos.msusuarios.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import com.projetos.msusuarios.models.Aluno;

public interface AlunoRepository extends JpaRepository<Aluno, Integer> {
}