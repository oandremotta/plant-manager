package br.edu.infnet.andremottaapi.domain.service;

import br.edu.infnet.andremottaapi.domain.Address;
import br.edu.infnet.andremottaapi.domain.Researcher;
import br.edu.infnet.andremottaapi.exceptions.Research.EmailAlreadyUsedException;
import br.edu.infnet.andremottaapi.exceptions.Research.OrcidAlreadyUsedException;
import br.edu.infnet.andremottaapi.interfaces.CrudService;
import br.edu.infnet.andremottaapi.repository.ResearcherRepository;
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
        if (entity.getEmail() != null) {
            String email = entity.getEmail().trim();
            entity.setEmail(email);
            if (!email.isEmpty() && repository.existsByEmailIgnoreCase(email)) {
                throw new EmailAlreadyUsedException(email);
            }
        }
        if (entity.getOrcid() != null) {
            String orcid = entity.getOrcid().trim();
            entity.setOrcid(orcid);
            if (!orcid.isEmpty() && repository.existsByOrcid(orcid)) {
                throw new OrcidAlreadyUsedException(orcid);
            }
        }

        // Amarra o lado dono do relacionamento (Address -> Researcher)
        if (entity.getAddresses() != null && !entity.getAddresses().isEmpty()) {
            for (Address addr : entity.getAddresses()) {
                if (addr != null) {
                    addr.setResearcher(entity);
                }
            }
        }

        return repository.save(entity);
    }

    @Override
    public Researcher update(Researcher entity) {
        // garante a amarração também no update quando vier lista de endereços
        if (entity.getAddresses() != null && !entity.getAddresses().isEmpty()) {
            for (Address addr : entity.getAddresses()) {
                if (addr != null) {
                    addr.setResearcher(entity);
                }
            }
        }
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
