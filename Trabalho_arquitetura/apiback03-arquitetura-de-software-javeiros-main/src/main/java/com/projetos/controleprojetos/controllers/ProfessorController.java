package com.projetos.msusuarios.controllers;

import java.net.URI;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize; // Importante
import org.springframework.web.bind.annotation.*; // Simplifiquei os imports
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.projetos.msusuarios.models.Professor;
import com.projetos.msusuarios.models.dtos.ProfessorDTO;
import com.projetos.msusuarios.services.ProfessorService;

import jakarta.validation.Valid;

@RestController
@RequestMapping(value = "/professores")
public class ProfessorController {

    @Autowired
    private ProfessorService service;

    @GetMapping(value = "/{id}")
    public ResponseEntity<ProfessorDTO> findById(@PathVariable Integer id) {
        Professor obj = service.findById(id);
        return ResponseEntity.ok().body(new ProfessorDTO(obj));
    }

    @GetMapping
    public ResponseEntity<List<ProfessorDTO>> findAll() {
        List<Professor> list = service.findAll();
        List<ProfessorDTO> listDTO = list.stream().map(obj -> new ProfessorDTO(obj)).collect(Collectors.toList());
        return ResponseEntity.ok().body(listDTO);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public ResponseEntity<ProfessorDTO> create(@Valid @RequestBody ProfessorDTO objDTO) {
        Professor newObj = service.create(objDTO);
        URI uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(newObj.getId()).toUri();
        return ResponseEntity.created(uri).build();
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping(value = "/{id}")
    public ResponseEntity<ProfessorDTO> update(@PathVariable Integer id, @Valid @RequestBody ProfessorDTO objDTO) {
        Professor obj = service.update(id, objDTO);
        return ResponseEntity.ok().body(new ProfessorDTO(obj));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping(value = "/{id}")
    public ResponseEntity<ProfessorDTO> delete(@PathVariable Integer id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}