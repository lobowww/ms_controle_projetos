package services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import dtos.GrupoTrabalhoDTO;
import models.GrupoTrabalho;
import repositories.GrupoTrabalhoRepository;

@Service
public class GrupoTrabalhoService {

    @Autowired
    private GrupoTrabalhoRepository repository;

    public List<GrupoTrabalho> findAll() {
        return repository.findAll();
    }

    public GrupoTrabalho create(GrupoTrabalhoDTO dto) {
        GrupoTrabalho obj = fromDTO(dto);
        return repository.save(obj);
    }

    private GrupoTrabalho fromDTO(GrupoTrabalhoDTO dto) {
        GrupoTrabalho g = new GrupoTrabalho();

        if (dto.getNome() != null) {
            g.setNome(dto.getNome());
        }
        if (dto.getDisponivel() != null) {
            g.setDisponivel(dto.getDisponivel());
        }
        if (dto.getCoordenador() != null) {
            g.setCoordenadorId(dto.getCoordenador());
        }
        if (dto.getAlunosIds() != null) {
            g.setMembrosIds(dto.getAlunosIds());
        }

        return g;
    }
}
