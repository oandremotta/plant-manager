package br.edu.infnet.andremottaapi.controllers;

import br.edu.infnet.andremottaapi.domain.Address;
import br.edu.infnet.andremottaapi.domain.AddressType;
import br.edu.infnet.andremottaapi.domain.Researcher;
import br.edu.infnet.andremottaapi.domain.service.AddressService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping(value = "/api/researchers/{researcherId}/addresses", produces = "application/json")
public class AddressController {

    private final AddressService service;

    public AddressController(AddressService service) {
        this.service = service;
    }

    @GetMapping
    public List<Address> list(@PathVariable Long researcherId,
                              @RequestParam(required = false) AddressType type) {
        if (type != null) return service.findByResearcherAndType(researcherId, type);
        return service.findByResearcher(researcherId);
    }

    @GetMapping("/{id}")
    public Address get(@PathVariable Long researcherId, @PathVariable Long id) {
        Address a = service.findById(id);
        if (a == null || a.getResearcher() == null || !a.getResearcher().getId().equals(researcherId)) throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        return a;
    }

    @PostMapping(consumes = "application/json")
    public ResponseEntity<Address> create(@PathVariable Long researcherId, @Valid @RequestBody Address body) {
        body.setId(null);
        body.setResearcher(new Researcher());
        body.getResearcher().setId(researcherId);
        Address created = service.create(body);
        return ResponseEntity.created(URI.create("/api/researchers/" + researcherId + "/addresses/" + created.getId())).body(created);
    }

    @PutMapping("/{id}")
    public Address update(@PathVariable Long researcherId, @PathVariable Long id, @Valid @RequestBody Address body) {
        Address exists = service.findById(id);
        if (exists == null || exists.getResearcher() == null || !exists.getResearcher().getId().equals(researcherId)) throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        body.setId(id);
        body.setResearcher(exists.getResearcher());
        return service.update(body);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long researcherId, @PathVariable Long id) {
        Address exists = service.findById(id);
        if (exists == null || exists.getResearcher() == null || !exists.getResearcher().getId().equals(researcherId)) throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
