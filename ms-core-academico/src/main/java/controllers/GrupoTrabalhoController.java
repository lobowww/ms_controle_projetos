package controllers;

import java.net.URI;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import dtos.GrupoTrabalhoDTO;
import jakarta.validation.Valid;
import models.GrupoTrabalho;
import services.GrupoTrabalhoService;

@RestController
@RequestMapping(value = "/grupos")
public class GrupoTrabalhoController {

    @Autowired
    private GrupoTrabalhoService service;

    @GetMapping
    public ResponseEntity<List<GrupoTrabalhoDTO>> findAll() {
        List<GrupoTrabalho> list = service.findAll();
        List<GrupoTrabalhoDTO> listDTO = list.stream()
                                             .map(GrupoTrabalhoDTO::new)
                                             .collect(Collectors.toList());
        return ResponseEntity.ok().body(listDTO);
    }

    @PostMapping
    public ResponseEntity<GrupoTrabalhoDTO> create(@Valid @RequestBody GrupoTrabalhoDTO objDTO) {
        GrupoTrabalho newObj = service.create(objDTO);
        URI uri = ServletUriComponentsBuilder
                  .fromCurrentRequest()
                  .path("/{id}")
                  .buildAndExpand(newObj.getId())
                  .toUri();
        GrupoTrabalhoDTO newObjDTO = new GrupoTrabalhoDTO(newObj);
        return ResponseEntity.created(uri).body(newObjDTO);
    }
}
