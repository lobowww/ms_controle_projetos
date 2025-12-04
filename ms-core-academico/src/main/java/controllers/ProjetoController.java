package controllers;

import java.net.URI;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import dtos.ProjetoDTO;
import jakarta.validation.Valid;
import models.Projeto;
import services.ProjetoService;

@RestController
@RequestMapping("/projetos")
public class ProjetoController {

    @Autowired
    private ProjetoService service;

    @GetMapping
    public ResponseEntity<List<ProjetoDTO>> findAll() {
        List<ProjetoDTO> listDTO = service.findAll()
                .stream()
                .map(ProjetoDTO::new)
                .collect(Collectors.toList());

        return ResponseEntity.ok(listDTO);
    }

    @PostMapping
    public ResponseEntity<ProjetoDTO> create(@Valid @RequestBody ProjetoDTO objDTO) {
        Projeto obj = service.create(objDTO);

        URI uri = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(obj.getId())
                .toUri();

        return ResponseEntity.created(uri).body(new ProjetoDTO(obj));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProjetoDTO> update(@PathVariable Integer id,
                                             @Valid @RequestBody ProjetoDTO objDTO) {

        Projeto updated = service.update(id, objDTO);
        return ResponseEntity.ok(new ProjetoDTO(updated));
    }
}
