package br.edu.infnet.andremottaapi.domain.service;

import br.edu.infnet.andremottaapi.exceptions.PlantSpecieException.PlantSpecieException;
import br.edu.infnet.andremottaapi.interfaces.CrudService;
import br.edu.infnet.andremottaapi.domain.PlantSpecie;
import br.edu.infnet.andremottaapi.repository.PlantSpecieRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class PlantSpeciesService implements CrudService<PlantSpecie, Long> {
    private final Map<Long, PlantSpecie> map = new ConcurrentHashMap<>();
    private final AtomicLong counter = new AtomicLong(1);
    private final PlantSpecieRepository repository;

    public PlantSpeciesService(PlantSpecieRepository repository) {
        this.repository = repository;
    }


    @Override
    public PlantSpecie create(PlantSpecie entity) {
        if (entity == null) {
            throw new IllegalArgumentException("A espécie de planta não pode estar nula.");
        }

        if(entity.getCommonName() == null || entity.getCommonName().trim().isEmpty()) {
            throw new PlantSpecieException("O nome comum da espécie é obrigatório");
        }

        this.repository.save(entity);
//        entity.setId(counter.getAndIncrement());
//        map.put(entity.getId(), entity);
        return entity;
    }

    @Override
    public PlantSpecie update(PlantSpecie entity) {
        map.put(entity.getId(), entity);
        return entity;
    }

    @Override
    public void delete(Long id) {
        map.remove(id);
    }

    @Override
    public PlantSpecie findById(Long id) {
        return map.get(id);
    }

    @Override
    public List<PlantSpecie> findAll() {
        return new ArrayList<>(map.values());
    }

}
