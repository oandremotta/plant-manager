package br.edu.infnet.andremottaapi.domain.service;

import br.edu.infnet.andremottaapi.domain.Researcher;
import br.edu.infnet.andremottaapi.repository.ResearcherRepository;
import br.edu.infnet.andremottaapi.interfaces.CrudService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ResearcherService implements CrudService<Researcher, Long> {

    private final ResearcherRepository repository;

    public ResearcherService(ResearcherRepository repository) {
        this.repository = repository;
    }

    @Override
    public Researcher create(Researcher entity) {
        if (entity.getEmail() != null && repository.existsByEmailIgnoreCase(entity.getEmail())) throw new IllegalArgumentException("email em uso");
        if (entity.getOrcid() != null && !entity.getOrcid().isBlank() && repository.existsByOrcid(entity.getOrcid())) throw new IllegalArgumentException("orcid em uso");
        return repository.save(entity);
    }

    @Override
    public Researcher update(Researcher entity) {
        return repository.save(entity);
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }

    @Override
    public Researcher findById(Long id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public List<Researcher> findAll() {
        return repository.findAll();
    }
}
