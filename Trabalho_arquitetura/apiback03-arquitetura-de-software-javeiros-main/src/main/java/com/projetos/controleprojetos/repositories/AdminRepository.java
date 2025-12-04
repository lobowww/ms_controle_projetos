package com.projetos.msusuarios.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import com.projetos.msusuarios.models.Admin;

public interface AdminRepository extends JpaRepository<Admin, Integer> {
}