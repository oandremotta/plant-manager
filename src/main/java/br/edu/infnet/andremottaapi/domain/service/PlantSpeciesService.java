package br.edu.infnet.andremottaapi.domain.service;

import br.edu.infnet.andremottaapi.interfaces.CrudService;
import br.edu.infnet.andremottaapi.domain.PlantSpecies;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class PlantSpeciesService implements CrudService<PlantSpecies, Long> {
    private final Map<Long, PlantSpecies> map = new ConcurrentHashMap<>();

    @Override
    public PlantSpecies create(PlantSpecies entity) {
        map.put(entity.getId(), entity);
        return entity;
    }

    @Override
    public PlantSpecies update(PlantSpecies entity) {
        map.put(entity.getId(), entity);
        return entity;
    }

    @Override
    public void delete(Long aLong) {
        map.remove(aLong);
    }

    @Override
    public PlantSpecies findById(Long aLong) {
        map.put(aLong, map.get(aLong));
        return map.get(aLong);
    }

    @Override
    public List<PlantSpecies> findAll() {
        return new ArrayList<PlantSpecies>(map.values());
    }
}
