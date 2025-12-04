package services;

import java.util.Arrays;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import enums.StatusProjeto;
import models.GrupoTrabalho;
import models.Projeto;
import repositories.GrupoTrabalhoRepository;
import repositories.ProjetoRepository;

@Service
public class DBService {

    @Autowired
    private GrupoTrabalhoRepository grupoRepository;

    @Autowired
    private ProjetoRepository projetoRepository;

    public void instanciaDB() {

        GrupoTrabalho g1 = new GrupoTrabalho(null, "Grupo Alpha", true, 4);
        g1.setMembrosIds(Arrays.asList(1, 2));
        grupoRepository.save(g1);

        Projeto p1 = new Projeto();
        p1.setTitulo("Projeto Inicial");
        p1.setObjetivo("Teste Microserviços");
        p1.setStatus(StatusProjeto.ANALISE);
        p1.setProfessorId(4);
        // p1.setGrupo(null); // Opcional remover, pois null já é default

        projetoRepository.save(p1);
    }
}
