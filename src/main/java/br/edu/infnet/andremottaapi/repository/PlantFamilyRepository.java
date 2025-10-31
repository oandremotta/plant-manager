package br.edu.infnet.andremottaapi.repository;

import br.edu.infnet.andremottaapi.domain.PlantFamily;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PlantFamilyRepository extends JpaRepository<PlantFamily, Long> {
    Optional<PlantFamily> findByNameIgnoreCase(String name);
}
