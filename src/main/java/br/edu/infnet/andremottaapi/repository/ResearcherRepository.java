package br.edu.infnet.andremottaapi.repository;

import br.edu.infnet.andremottaapi.domain.Researcher;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ResearcherRepository extends JpaRepository<Researcher, Long> {
    boolean existsByEmailIgnoreCase(String email);
    boolean existsByOrcid(String orcid);
    Optional<Researcher> findByEmailIgnoreCase(String email);
}
