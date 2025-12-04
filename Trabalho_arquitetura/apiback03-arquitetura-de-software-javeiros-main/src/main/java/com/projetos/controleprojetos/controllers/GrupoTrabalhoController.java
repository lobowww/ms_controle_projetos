package com.projetos.msusuarios.controllers;

import java.net.URI;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.projetos.msusuarios.models.GrupoTrabalho;
import com.projetos.msusuarios.models.dtos.GrupoTrabalhoDTO;
import com.projetos.msusuarios.services.GrupoTrabalhoService;

import jakarta.validation.Valid;

@RestController
@RequestMapping(value = "/grupos")
public class GrupoTrabalhoController {

    @Autowired
    private GrupoTrabalhoService service;

    @GetMapping(value = "/{id}")
    public ResponseEntity<GrupoTrabalhoDTO> findById(@PathVariable Integer id) {
        GrupoTrabalho obj = service.findById(id);
        return ResponseEntity.ok().body(new GrupoTrabalhoDTO(obj));
    }

    @GetMapping
    public ResponseEntity<List<GrupoTrabalhoDTO>> findAll() {
        List<GrupoTrabalho> list = service.findAll();
        List<GrupoTrabalhoDTO> listDTO = list.stream().map(obj -> new GrupoTrabalhoDTO(obj)).collect(Collectors.toList());
        return ResponseEntity.ok().body(listDTO);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public ResponseEntity<GrupoTrabalhoDTO> create(@Valid @RequestBody GrupoTrabalhoDTO objDTO) {
        GrupoTrabalho newObj = service.create(objDTO);
        URI uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(newObj.getId()).toUri();
        return ResponseEntity.created(uri).build();
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping(value = "/{id}")
    public ResponseEntity<GrupoTrabalhoDTO> update(@PathVariable Integer id, @Valid @RequestBody GrupoTrabalhoDTO objDTO) {
        GrupoTrabalho obj = service.update(id, objDTO);
        return ResponseEntity.ok().body(new GrupoTrabalhoDTO(obj));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping(value = "/{id}")
    public ResponseEntity<GrupoTrabalhoDTO> delete(@PathVariable Integer id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}