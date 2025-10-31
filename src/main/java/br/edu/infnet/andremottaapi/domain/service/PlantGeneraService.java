package br.edu.infnet.andremottaapi.domain.service;

import br.edu.infnet.andremottaapi.domain.PlantGenus;
import br.edu.infnet.andremottaapi.repository.PlantGenusRepository;
import br.edu.infnet.andremottaapi.interfaces.CrudService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PlantGeneraService implements CrudService<PlantGenus, Long> {

    private final PlantGenusRepository repository;

    public PlantGeneraService(PlantGenusRepository repository) {
        this.repository = repository;
    }

    @Override
    public PlantGenus create(PlantGenus entity) {
        return repository.save(entity);
    }

    @Override
    public PlantGenus update(PlantGenus entity) {
        return repository.save(entity);
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }

    @Override
    public PlantGenus findById(Long id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public List<PlantGenus> findAll() {
        return repository.findAll();
    }

    public Optional<PlantGenus> findByName(String name) {
        return repository.findByNameIgnoreCase(name);
    }
}
