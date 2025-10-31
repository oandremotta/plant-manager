package br.edu.infnet.andremottaapi.repository;

import br.edu.infnet.andremottaapi.domain.Address;
import br.edu.infnet.andremottaapi.domain.AddressType;
import br.edu.infnet.andremottaapi.domain.Researcher;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AddressRepository extends JpaRepository<Address, Long> {
    List<Address> findByResearcherId(Long researcherId);

    List<Address> findByResearcherAndType(Researcher researcher, AddressType type);
}
