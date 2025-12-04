package com.projetos.msusuarios.controllers;

import java.net.URI;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize; // IMPORT NOVO
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.projetos.msusuarios.models.Projeto;
import com.projetos.msusuarios.models.dtos.ProjetoDTO;
import com.projetos.msusuarios.services.ProjetoService;

import jakarta.validation.Valid;

@RestController
@RequestMapping(value = "/projetos")
public class ProjetoController {
    
    @Autowired
    private ProjetoService service;
    
    @GetMapping(value = "/{id}")
    public ResponseEntity<ProjetoDTO> findById(@PathVariable Integer id){
        Projeto obj = service.findById(id);
        return ResponseEntity.ok().body(new ProjetoDTO(obj));
    }
    
    @GetMapping
    public ResponseEntity<List<ProjetoDTO>> findAll(){
        List<Projeto> list = service.findAll();
        List<ProjetoDTO> listDTO = list.stream().map(obj -> new ProjetoDTO(obj)).collect(Collectors.toList());
        return ResponseEntity.ok().body(listDTO);
    }

    @PreAuthorize("hasAnyRole('PROFESSOR', 'ADMIN')") 
    @PostMapping
    public ResponseEntity<ProjetoDTO> create(@Valid @RequestBody ProjetoDTO objDTO){
        Projeto obj = service.create(objDTO);
        URI uri = ServletUriComponentsBuilder.
                fromCurrentRequestUri().path("/{id}").buildAndExpand(obj.getId()).toUri();
        return ResponseEntity.created(uri).build();
    }
    
    @PreAuthorize("hasRole('ADMIN')") 
    @PutMapping(value = "/{id}")
    public ResponseEntity<ProjetoDTO> update(@PathVariable Integer id, @Valid @RequestBody ProjetoDTO objDTO){
        Projeto newObj = service.update(id, objDTO);
        return ResponseEntity.ok().body(new ProjetoDTO(newObj));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping(value = "/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        return ResponseEntity.noContent().build();
    }
}