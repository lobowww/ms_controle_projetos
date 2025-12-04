package services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import dtos.ProjetoDTO;
import enums.StatusProjeto;
import models.GrupoTrabalho;
import models.Projeto;
import repositories.GrupoTrabalhoRepository;
import repositories.ProjetoRepository;

@Service
public class ProjetoService {

    @Autowired
    private ProjetoRepository repository;

    @Autowired
    private GrupoTrabalhoRepository grupoRepository;

    public List<Projeto> findAll() {
        return repository.findAll();
    }

    public Projeto create(ProjetoDTO dto) {
        Projeto obj = fromDTO(dto);
        return repository.save(obj);
    }

    public Projeto update(Integer id, ProjetoDTO dto) {
        Projeto existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Projeto não encontrado: " + id));

        updateData(existing, dto);
        return repository.save(existing);
    }

    private Projeto fromDTO(ProjetoDTO dto) {
        Projeto p = new Projeto();

        p.setTitulo(dto.getTitulo());
        p.setObjetivo(dto.getObjetivo());
        p.setEscopo(dto.getEscopo());
        p.setPublicoAlvo(dto.getPublicoAlvo());

        if (dto.getDataSolicitacao() != null) {
            p.setDataSolicitacao(dto.getDataSolicitacao());
        }
        if (dto.getDataInicioPrevista() != null) {
            p.setDataInicioPrevista(dto.getDataInicioPrevista());
        }
        if (dto.getDataFinalizacao() != null) {
            p.setDataFinalizacao(dto.getDataFinalizacao());
        }

        if (dto.getStatus() != null) {
            p.setStatus(StatusProjeto.toEnum(dto.getStatus()));
        }

        if (dto.getProfessor() != null) {
            p.setProfessorId(dto.getProfessor());
        }
        if (dto.getAdmin() != null) {
            p.setAdminId(dto.getAdmin());
        }

        if (dto.getGrupo() != null) {
            Optional<GrupoTrabalho> grupoOpt = grupoRepository.findById(dto.getGrupo());
            if (grupoOpt.isPresent()) {
                p.setGrupo(grupoOpt.get());
            }
        }

        return p;
    }

    private void updateData(Projeto existing, ProjetoDTO dto) {
        if (dto.getTitulo() != null) {
            existing.setTitulo(dto.getTitulo());
        }
        if (dto.getObjetivo() != null) {
            existing.setObjetivo(dto.getObjetivo());
        }
        if (dto.getEscopo() != null) {
            existing.setEscopo(dto.getEscopo());
        }
        if (dto.getPublicoAlvo() != null) {
            existing.setPublicoAlvo(dto.getPublicoAlvo());
        }

        if (dto.getDataSolicitacao() != null) {
            existing.setDataSolicitacao(dto.getDataSolicitacao());
        }
        if (dto.getDataInicioPrevista() != null) {
            existing.setDataInicioPrevista(dto.getDataInicioPrevista());
        }
        if (dto.getDataFinalizacao() != null) {
            existing.setDataFinalizacao(dto.getDataFinalizacao());
        }

        if (dto.getStatus() != null) {
            existing.setStatus(StatusProjeto.toEnum(dto.getStatus()));
        }

        if (dto.getProfessor() != null) {
            existing.setProfessorId(dto.getProfessor());
        }
        if (dto.getAdmin() != null) {
            existing.setAdminId(dto.getAdmin());
        }

        if (dto.getGrupo() != null) {
            Optional<GrupoTrabalho> grupoOpt = grupoRepository.findById(dto.getGrupo());
            if (grupoOpt.isPresent()) {
                existing.setGrupo(grupoOpt.get());
            }
        }
    }
}
