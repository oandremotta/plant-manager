package br.edu.infnet.andremottaapi.controllers;

import br.edu.infnet.andremottaapi.controllers.dto.PlantGenusRequestDTO;
import br.edu.infnet.andremottaapi.controllers.dto.PlantGenusResponseDTO;
import br.edu.infnet.andremottaapi.controllers.mappers.PlantGenusMapper;
import br.edu.infnet.andremottaapi.domain.PlantFamily;
import br.edu.infnet.andremottaapi.domain.PlantGenus;
import br.edu.infnet.andremottaapi.domain.service.PlantGenusService;
import br.edu.infnet.andremottaapi.repository.PlantFamilyRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping(value = "/api/plants-genus", produces = "application/json")
public class PlantGenusController {

    private final PlantGenusService service;
    private final PlantFamilyRepository familyRepository;
    private final PlantGenusMapper mapper;

    public PlantGenusController(PlantGenusService service,
                                PlantFamilyRepository familyRepository,
                                PlantGenusMapper mapper) {
        this.service = service;
        this.familyRepository = familyRepository;
        this.mapper = mapper;
    }

    @GetMapping
    public List<PlantGenus> findAll() {
        // manter como entidade para listagem simples; se quiser, pode trocar para List<PlantGenusResponseDTO>
        return service.findAll();
    }

    @GetMapping("/{id}")
    public PlantGenusResponseDTO findById(@PathVariable Long id) {
        PlantGenus found = service.findById(id);
        if (found == null) throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        return mapper.toResponse(found);
    }

    @PostMapping(consumes = "application/json")
    public ResponseEntity<PlantGenusResponseDTO> create(@Valid @RequestBody PlantGenusRequestDTO body) {
        PlantFamily family = familyRepository.findById(body.getFamilyId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Família não encontrada: id=" + body.getFamilyId()));

        PlantGenus entity = mapper.toEntity(body, family);
        PlantGenus created = service.create(entity);

        PlantGenusResponseDTO resp = mapper.toResponse(created);
        return ResponseEntity.created(URI.create("/api/plants-genus/" + created.getId())).body(resp);
    }

    @PutMapping("/{id}")
    public PlantGenusResponseDTO update(@PathVariable Long id, @Valid @RequestBody PlantGenusRequestDTO body) {
        PlantGenus exists = service.findById(id);
        if (exists == null) throw new ResponseStatusException(HttpStatus.NOT_FOUND);

        PlantFamily family = familyRepository.findById(body.getFamilyId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Família não encontrada: id=" + body.getFamilyId()));

        mapper.merge(exists, body, family);
        PlantGenus saved = service.update(exists);
        return mapper.toResponse(saved);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        PlantGenus exists = service.findById(id);
        if (exists == null) throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
