package br.edu.infnet.andremottaapi.repository;

import br.edu.infnet.andremottaapi.domain.PlantSpecie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PlantSpecieRepository extends JpaRepository<PlantSpecie, Long> {

    boolean existsByScientificNameIgnoreCase(String scientificName);

    boolean existsByScientificNameIgnoreCaseAndIdNot(String scientificName, Long id);
}
