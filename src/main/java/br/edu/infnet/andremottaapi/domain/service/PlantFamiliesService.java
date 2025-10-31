package br.edu.infnet.andremottaapi.domain.service;

import br.edu.infnet.andremottaapi.domain.PlantFamily;
import br.edu.infnet.andremottaapi.repository.PlantFamilyRepository;
import br.edu.infnet.andremottaapi.interfaces.CrudService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PlantFamiliesService implements CrudService<PlantFamily, Long> {

    private final PlantFamilyRepository repository;

    public PlantFamiliesService(PlantFamilyRepository repository) {
        this.repository = repository;
    }

    @Override
    public PlantFamily create(PlantFamily entity) {
        return repository.save(entity);
    }

    @Override
    public PlantFamily update(PlantFamily entity) {
        return repository.save(entity);
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }

    @Override
    public PlantFamily findById(Long id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public List<PlantFamily> findAll() {
        return repository.findAll();
    }

    public Optional<PlantFamily> findByName(String name) {
        return repository.findByNameIgnoreCase(name);
    }
}
