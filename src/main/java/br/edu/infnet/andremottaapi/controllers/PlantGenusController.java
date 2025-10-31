package br.edu.infnet.andremottaapi.controllers;

import br.edu.infnet.andremottaapi.domain.PlantGenus;
import br.edu.infnet.andremottaapi.domain.service.PlantGeneraService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping(value = "/api/plants-genera", produces = "application/json")
public class PlantGenusController {

    private final PlantGeneraService service;

    public PlantGenusController(PlantGeneraService service) {
        this.service = service;
    }

    @GetMapping
    public List<PlantGenus> findAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public PlantGenus findById(@PathVariable Long id) {
        PlantGenus found = service.findById(id);
        if (found == null) throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        return found;
    }

    @PostMapping(consumes = "application/json")
    public ResponseEntity<PlantGenus> create(@Valid @RequestBody PlantGenus body) {
        PlantGenus created = service.create(body);
        return ResponseEntity.created(URI.create("/api/plants-genera/" + created.getId())).body(created);
    }

    @PutMapping("/{id}")
    public PlantGenus update(@PathVariable Long id, @Valid @RequestBody PlantGenus body) {
        PlantGenus exists = service.findById(id);
        if (exists == null) throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        body.setId(id);
        return service.update(body);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        PlantGenus exists = service.findById(id);
        if (exists == null) throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
