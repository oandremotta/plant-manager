package br.edu.infnet.andremottaapi.controllers;

import br.edu.infnet.andremottaapi.controllers.dto.PlantSpecieRequestDTO;
import br.edu.infnet.andremottaapi.controllers.dto.PlantSpecieResponseDTO;
import br.edu.infnet.andremottaapi.controllers.mappers.PlantSpecieMapper;
import br.edu.infnet.andremottaapi.domain.PlantFamily;
import br.edu.infnet.andremottaapi.domain.PlantGenus;
import br.edu.infnet.andremottaapi.domain.PlantSpecie;
import br.edu.infnet.andremottaapi.domain.Researcher;
import br.edu.infnet.andremottaapi.domain.service.PlantSpeciesService;
import br.edu.infnet.andremottaapi.repository.PlantFamilyRepository;
import br.edu.infnet.andremottaapi.repository.PlantGenusRepository;
import br.edu.infnet.andremottaapi.repository.ResearcherRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping(value = "/api/plants-species", produces = "application/json")
public class PlantSpecieController {

    private final PlantSpeciesService service;
    private final PlantFamilyRepository familyRepository;
    private final PlantGenusRepository genusRepository;
    private final ResearcherRepository researcherRepository;
    private final PlantSpecieMapper mapper;

    public PlantSpecieController(PlantSpeciesService service,
                                 PlantFamilyRepository familyRepository,
                                 PlantGenusRepository genusRepository,
                                 ResearcherRepository researcherRepository,
                                 PlantSpecieMapper mapper) {
        this.service = service;
        this.familyRepository = familyRepository;
        this.genusRepository = genusRepository;
        this.researcherRepository = researcherRepository;
        this.mapper = mapper;
    }

    @GetMapping
    @Transactional(readOnly = true)
    public List<PlantSpecieResponseDTO> findAll(@RequestParam(required = false) String scientificName,
                                                @RequestParam(required = false) String commonName) {
        List<PlantSpecie> source = service.findAll();

        if (StringUtils.hasText(scientificName)) {
            source = source.stream()
                    .filter(p -> p.getScientificName() != null
                            && p.getScientificName().toLowerCase().contains(scientificName.toLowerCase()))
                    .toList();
        } else if (StringUtils.hasText(commonName)) {
            source = source.stream()
                    .filter(p -> p.getCommonName() != null
                            && p.getCommonName().toLowerCase().contains(commonName.toLowerCase()))
                    .toList();
        }

        return source.stream().map(mapper::toResponse).toList();
    }

    @GetMapping("/{id}")
    public PlantSpecieResponseDTO findById(@PathVariable Long id) {
        PlantSpecie found = service.findById(id);
        if (found == null) throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        return mapper.toResponse(found);
    }

    @PostMapping(consumes = "application/json")
    public ResponseEntity<PlantSpecieResponseDTO> create(@Valid @RequestBody PlantSpecieRequestDTO body) {
        PlantFamily family = familyRepository.findById(body.getFamilyId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Família não encontrada: id=" + body.getFamilyId()));
        PlantGenus genus = genusRepository.findById(body.getGenusId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Gênero não encontrado: id=" + body.getGenusId()));
        Researcher author = null;
        if (body.getAuthorId() != null) {
            author = researcherRepository.findById(body.getAuthorId())
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Autor não encontrado: id=" + body.getAuthorId()));
        }

        PlantSpecie entity = mapper.toEntity(body, family, genus, author);
        PlantSpecie created = service.create(entity);

        PlantSpecieResponseDTO resp = mapper.toResponse(created);
        return ResponseEntity.created(URI.create("/api/plants-species/" + created.getId())).body(resp);
    }

    @PutMapping(value = "/{id}", consumes = "application/json")
    public PlantSpecieResponseDTO update(@PathVariable Long id, @Valid @RequestBody PlantSpecieRequestDTO body) {
        PlantSpecie exists = service.findById(id);
        if (exists == null) throw new ResponseStatusException(HttpStatus.NOT_FOUND);

        PlantFamily family = familyRepository.findById(body.getFamilyId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Família não encontrada: id=" + body.getFamilyId()));
        PlantGenus genus = genusRepository.findById(body.getGenusId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Gênero não encontrado: id=" + body.getGenusId()));
        Researcher author = null;
        if (body.getAuthorId() != null) {
            author = researcherRepository.findById(body.getAuthorId())
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Autor não encontrado: id=" + body.getAuthorId()));
        }

        mapper.merge(exists, body, family, genus, author);
        PlantSpecie saved = service.update(exists);
        return mapper.toResponse(saved);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        PlantSpecie exists = service.findById(id);
        if (exists == null) throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
