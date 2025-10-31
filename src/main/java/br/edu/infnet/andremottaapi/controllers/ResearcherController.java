package br.edu.infnet.andremottaapi.controllers;

import br.edu.infnet.andremottaapi.domain.Researcher;
import br.edu.infnet.andremottaapi.domain.service.ResearcherService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping(value = "/api/researchers", produces = "application/json")
public class ResearcherController {

    private final ResearcherService service;

    public ResearcherController(ResearcherService service) {
        this.service = service;
    }

    @GetMapping
    public List<Researcher> findAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Researcher findById(@PathVariable Long id) {
        Researcher r = service.findById(id);
        if (r == null) throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        return r;
    }

    @PostMapping(consumes = "application/json")
    public ResponseEntity<Researcher> create(@Valid @RequestBody Researcher body) {
        body.setId(null);
        Researcher created = service.create(body);
        return ResponseEntity.created(URI.create("/api/researchers/" + created.getId())).body(created);
    }

    @PutMapping("/{id}")
    public Researcher update(@PathVariable Long id, @Valid @RequestBody Researcher body) {
        Researcher exists = service.findById(id);
        if (exists == null) throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        body.setId(id);
        return service.update(body);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        Researcher exists = service.findById(id);
        if (exists == null) throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
