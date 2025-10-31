package br.edu.infnet.andremottaapi.controllers;

import br.edu.infnet.andremottaapi.domain.PlantFamily;
import br.edu.infnet.andremottaapi.domain.service.PlantFamiliesService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping(value = "/api/plants-families", produces = "application/json")
public class PlantFamilyController {

    private final PlantFamiliesService service;

    public PlantFamilyController(PlantFamiliesService service) {
        this.service = service;
    }

    @GetMapping
    public List<PlantFamily> findAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public PlantFamily findById(@PathVariable Long id) {
        PlantFamily found = service.findById(id);
        if (found == null) throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        return found;
    }

    @PostMapping(consumes = "application/json")
    public ResponseEntity<PlantFamily> create(@Valid @RequestBody PlantFamily body) {
        PlantFamily created = service.create(body);
        return ResponseEntity.created(URI.create("/api/plants-families/" + created.getId())).body(created);
    }

    @PutMapping("/{id}")
    public PlantFamily update(@PathVariable Long id, @Valid @RequestBody PlantFamily body) {
        PlantFamily exists = service.findById(id);
        if (exists == null) throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        body.setId(id);
        return service.update(body);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        PlantFamily exists = service.findById(id);
        if (exists == null) throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
