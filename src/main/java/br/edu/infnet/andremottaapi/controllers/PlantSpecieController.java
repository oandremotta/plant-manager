package br.edu.infnet.andremottaapi.controllers;

import br.edu.infnet.andremottaapi.domain.PlantSpecie;
import br.edu.infnet.andremottaapi.domain.service.PlantSpeciesService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping(value = "/api/plants-species", produces = "application/json")
public class PlantSpecieController {

    private final PlantSpeciesService plantSpeciesService;

    public PlantSpecieController(PlantSpeciesService plantSpeciesService) {
        this.plantSpeciesService = plantSpeciesService;
    }

    @GetMapping
    public List<PlantSpecie> findAll(@RequestParam(required = false) String scientificName,
                                     @RequestParam(required = false) String commonName) {
        if (StringUtils.hasText(scientificName)) {
            return plantSpeciesService.findAll().stream()
                    .filter(p -> p.getScientificName() != null && p.getScientificName().toLowerCase().contains(scientificName.toLowerCase()))
                    .toList();
        }
        if (StringUtils.hasText(commonName)) {
            return plantSpeciesService.findAll().stream()
                    .filter(p -> p.getCommonName() != null && p.getCommonName().toLowerCase().contains(commonName.toLowerCase()))
                    .toList();
        }
        return plantSpeciesService.findAll();
    }

    @GetMapping("/{id}")
    public PlantSpecie findById(@PathVariable Long id) {
        PlantSpecie found = plantSpeciesService.findById(id);
        if (found == null) throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        return found;
    }

    @PostMapping(consumes = "application/json")
    public ResponseEntity<PlantSpecie> create(@Valid @RequestBody PlantSpecie body) {
        body.setId(null);
        PlantSpecie created = plantSpeciesService.create(body);
        return ResponseEntity.created(URI.create("/api/plants-species/" + created.getId())).body(created);
    }

    @PutMapping(value = "/{id}", consumes = "application/json")
    public PlantSpecie update(@PathVariable Long id, @Valid @RequestBody PlantSpecie body) {
        PlantSpecie exists = plantSpeciesService.findById(id);
        if (exists == null) throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        body.setId(id);
        return plantSpeciesService.update(body);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        PlantSpecie exists = plantSpeciesService.findById(id);
        if (exists == null) throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        plantSpeciesService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
