package com.projetos.msusuarios.services;

import java.util.Arrays;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.projetos.msusuarios.models.Admin;
import com.projetos.msusuarios.models.Aluno;
import com.projetos.msusuarios.models.GrupoTrabalho;
import com.projetos.msusuarios.models.Professor;
import com.projetos.msusuarios.models.Projeto;
import com.projetos.msusuarios.models.enums.Perfil;
import com.projetos.msusuarios.models.enums.StatusProjeto;
import com.projetos.msusuarios.repositories.AdminRepository;
import com.projetos.msusuarios.repositories.AlunoRepository;
import com.projetos.msusuarios.repositories.GrupoTrabalhoRepository;
import com.projetos.msusuarios.repositories.ProfessorRepository;
import com.projetos.msusuarios.repositories.ProjetoRepository;

@Service
public class DBService {

    @Autowired
    private AlunoRepository alunoRepository;
    @Autowired
    private ProfessorRepository professorRepository;
    @Autowired
    private AdminRepository adminRepository;
    @Autowired
    private GrupoTrabalhoRepository grupoRepository;
    @Autowired
    private ProjetoRepository projetoRepository;
    
    @Autowired
    private BCryptPasswordEncoder encoder;

    public void instanciaDB() {
        Aluno a1 = new Aluno(null, "João Silva", "joao@email.com", encoder.encode("123"));
        Aluno a2 = new Aluno(null, "Maria Souza", "maria@email.com", encoder.encode("123"));
        Aluno a3 = new Aluno(null, "Pedro Santos", "pedro@email.com", encoder.encode("123"));
        
        Professor p1 = new Professor(null, "Prof. Xavier", "xavier@email.com", encoder.encode("123"), "Escola de Tecnologia");
        p1.addPerfil(Perfil.PROFESSOR);
        
        Professor p2 = new Professor(null, "Prof. Snape", "snape@email.com", encoder.encode("123"), "Escola de Ciências");
        p2.addPerfil(Perfil.PROFESSOR);
        
        Professor p3 = new Professor(null, "Prof. Minerva", "minerva@email.com", encoder.encode("123"), "Escola de Artes");
        p3.addPerfil(Perfil.PROFESSOR);

        Admin adm1 = new Admin(null, "Admin Chefe", "admin@email.com", encoder.encode("123"));
        adm1.addPerfil(Perfil.ADMIN);
        
        Admin adm2 = new Admin(null, "Admin Supervisor", "sup@email.com", encoder.encode("123"));
        
        alunoRepository.saveAll(Arrays.asList(a1, a2, a3));
        professorRepository.saveAll(Arrays.asList(p1, p2, p3));
        adminRepository.saveAll(Arrays.asList(adm1, adm2));

        GrupoTrabalho g1 = new GrupoTrabalho(null, "Grupo Alpha", true, p1);

        GrupoTrabalho g2 = new GrupoTrabalho(null, "Grupo Beta", true, p2);
        
        GrupoTrabalho g3 = new GrupoTrabalho(null, "Grupo Gamma", false, p3);

        g1.getMembros().addAll(Arrays.asList(a1, a2));
        g2.getMembros().addAll(Arrays.asList(a2, a3));
        g3.getMembros().addAll(Arrays.asList(a1));

        grupoRepository.saveAll(Arrays.asList(g1, g2, g3));

        Projeto proj1 = new Projeto(null, "Sistema de Gestão", "Criar um ERP", "Escopo fechado", "Empresas", 
                StatusProjeto.EM_ANDAMENTO, p1, g1, adm1);
        
        Projeto proj2 = new Projeto(null, "App Mobile", "App de entrega", "Escopo aberto", "Público Geral", 
                StatusProjeto.AGUARDANDO, p2, null, null); 

        projetoRepository.saveAll(Arrays.asList(proj1, proj2));
    }
}