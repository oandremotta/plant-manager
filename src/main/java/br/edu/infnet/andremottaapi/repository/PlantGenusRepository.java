package br.edu.infnet.andremottaapi.repository;

import br.edu.infnet.andremottaapi.domain.PlantGenus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PlantGenusRepository extends JpaRepository<PlantGenus, Long> {
    Optional<PlantGenus> findByNameIgnoreCase(String name);
}
