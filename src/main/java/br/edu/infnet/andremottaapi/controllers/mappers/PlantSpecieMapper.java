package br.edu.infnet.andremottaapi.controllers.mappers;

import br.edu.infnet.andremottaapi.controllers.dto.PlantSpecieRequestDTO;
import br.edu.infnet.andremottaapi.controllers.dto.PlantSpecieResponseDTO;
import br.edu.infnet.andremottaapi.domain.PlantFamily;
import br.edu.infnet.andremottaapi.domain.PlantGenus;
import br.edu.infnet.andremottaapi.domain.PlantSpecie;
import br.edu.infnet.andremottaapi.domain.Researcher;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class PlantSpecieMapper {

    public PlantSpecie toEntity(PlantSpecieRequestDTO dto, PlantFamily family, PlantGenus genus, Researcher author) {
        PlantSpecie e = new PlantSpecie();
        e.setScientificName(dto.getScientificName());
        e.setCommonName(dto.getCommonName());
        e.setSoilType(dto.getSoilType());
        e.setOrigin(dto.getOrigin());
        e.setFloweringPeriod(dto.getFloweringPeriod());
        e.setCreatedAt(dto.getCreatedAt() != null ? dto.getCreatedAt() : LocalDate.now());
        e.setDescription(dto.getDescription());
        e.setFamily(family);
        e.setGenus(genus);
        e.setAuthor(author);
        return e;
    }

    public void merge(PlantSpecie target, PlantSpecieRequestDTO dto, PlantFamily family, PlantGenus genus, Researcher author) {
        target.setScientificName(dto.getScientificName());
        target.setCommonName(dto.getCommonName());
        target.setSoilType(dto.getSoilType());
        target.setOrigin(dto.getOrigin());
        target.setFloweringPeriod(dto.getFloweringPeriod());
        target.setDescription(dto.getDescription());
        if (dto.getCreatedAt() != null) target.setCreatedAt(dto.getCreatedAt());
        target.setFamily(family);
        target.setGenus(genus);
        target.setAuthor(author);
    }

    public PlantSpecieResponseDTO toResponse(PlantSpecie e) {
        PlantSpecieResponseDTO out = new PlantSpecieResponseDTO();
        out.setId(e.getId());
        out.setScientificName(e.getScientificName());
        out.setCommonName(e.getCommonName());
        out.setSoilType(e.getSoilType());
        out.setOrigin(e.getOrigin());
        out.setFloweringPeriod(e.getFloweringPeriod());
        out.setCreatedAt(e.getCreatedAt());
        out.setDescription(e.getDescription());
        if (e.getFamily() != null) {
            out.setFamilyId(e.getFamily().getId());
            out.setFamilyName(e.getFamily().getName());
        }
        if (e.getGenus() != null) {
            out.setGenusId(e.getGenus().getId());
            out.setGenusName(e.getGenus().getName());
        }
        if (e.getAuthor() != null) {
            out.setAuthorId(e.getAuthor().getId());
            out.setAuthorName(e.getAuthor().getName());
        }
        return out;
    }
}
