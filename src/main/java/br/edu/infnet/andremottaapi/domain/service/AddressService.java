package br.edu.infnet.andremottaapi.domain.service;

import br.edu.infnet.andremottaapi.domain.Address;
import br.edu.infnet.andremottaapi.domain.AddressType;
import br.edu.infnet.andremottaapi.domain.Researcher;
import br.edu.infnet.andremottaapi.repository.AddressRepository;
import br.edu.infnet.andremottaapi.repository.ResearcherRepository;
import br.edu.infnet.andremottaapi.interfaces.CrudService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AddressService implements CrudService<Address, Long> {

    private final AddressRepository repository;
    private final ResearcherRepository researcherRepository;

    public AddressService(AddressRepository repository, ResearcherRepository researcherRepository) {
        this.repository = repository;
        this.researcherRepository = researcherRepository;
    }

    @Override
    public Address create(Address entity) {
        if (entity.getResearcher() == null || entity.getResearcher().getId() == null)
            throw new IllegalArgumentException("researcher inválido");
        Researcher r = researcherRepository.findById(entity.getResearcher().getId()).orElseThrow(() -> new IllegalArgumentException("researcher não encontrado"));
        entity.setResearcher(r);
        return repository.save(entity);
    }

    @Override
    public Address update(Address entity) {
        if (entity.getId() == null) throw new IllegalArgumentException("id obrigatório");
        return repository.save(entity);
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }

    @Override
    public Address findById(Long id) {
        return repository.findById(id).orElseThrow();
    }

    @Override
    public List<Address> findAll() {
        return repository.findAll();
    }

    public List<Address> findByResearcher(Long researcherId) {
        return repository.findByResearcherId(researcherId);
    }

    public List<Address> findByResearcherAndType(Long researcherId, AddressType type) {
        Researcher r = researcherRepository.findById(researcherId).orElseThrow(() -> new IllegalArgumentException("researcher não encontrado"));
        return repository.findByResearcherAndType(r, type);
    }
}
