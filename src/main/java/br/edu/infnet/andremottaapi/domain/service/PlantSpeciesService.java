package br.edu.infnet.andremottaapi.domain.service;

import br.edu.infnet.andremottaapi.domain.PlantSpecie;
import br.edu.infnet.andremottaapi.exceptions.PlantSpecieException.PlantSpecieException;
import br.edu.infnet.andremottaapi.interfaces.CrudService;
import br.edu.infnet.andremottaapi.repository.PlantSpecieRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.util.List;

@Service
public class PlantSpeciesService implements CrudService<PlantSpecie, Long> {

    private final PlantSpecieRepository repository;

    public PlantSpeciesService(PlantSpecieRepository repository) {
        this.repository = repository;
    }

    @Override
    @Transactional
    public PlantSpecie create(PlantSpecie entity) {
        if (entity == null) {
            throw new IllegalArgumentException("A espécie de planta não pode estar nula.");
        }
        if (!StringUtils.hasText(entity.getCommonName())) {
            throw new PlantSpecieException("O nome comum da espécie é obrigatório.");
        }
        if (!StringUtils.hasText(entity.getScientificName())) {
            throw new PlantSpecieException("O nome científico da espécie é obrigatório.");
        }
        String sci = entity.getScientificName().trim();
        entity.setScientificName(sci);
        if (repository.existsByScientificNameIgnoreCase(sci)) {
            throw new PlantSpecieException("Já existe uma espécie com o nome científico informado.");
        }
        return repository.save(entity);
    }

    @Override
    @Transactional
    public PlantSpecie update(PlantSpecie entity) {
        if (entity == null || entity.getId() == null) {
            throw new IllegalArgumentException("ID da espécie é obrigatório para atualizar.");
        }
        PlantSpecie current = repository.findById(entity.getId()).orElse(null);
        if (current == null) {
            throw new PlantSpecieException("Espécie não encontrada para atualização.");
        }
        if (!StringUtils.hasText(entity.getCommonName())) {
            throw new PlantSpecieException("O nome comum da espécie é obrigatório.");
        }
        if (!StringUtils.hasText(entity.getScientificName())) {
            throw new PlantSpecieException("O nome científico da espécie é obrigatório.");
        }
        String sci = entity.getScientificName().trim();
        entity.setScientificName(sci);
        if (repository.existsByScientificNameIgnoreCaseAndIdNot(sci, entity.getId())) {
            throw new PlantSpecieException("Já existe outra espécie com o mesmo nome científico.");
        }
        return repository.save(entity);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        repository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public PlantSpecie findById(Long id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    @Transactional(readOnly = true)
    public List<PlantSpecie> findAll() {
        return repository.findAll();
    }
}
