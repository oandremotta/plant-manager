package br.edu.infnet.andremottaapi.controllers.mappers;

import br.edu.infnet.andremottaapi.controllers.dto.PlantGenusRequestDTO;
import br.edu.infnet.andremottaapi.controllers.dto.PlantGenusResponseDTO;
import br.edu.infnet.andremottaapi.domain.PlantFamily;
import br.edu.infnet.andremottaapi.domain.PlantGenus;
import org.springframework.stereotype.Component;

@Component
public class PlantGenusMapper {

    public PlantGenus toEntity(PlantGenusRequestDTO dto, PlantFamily family) {
        PlantGenus e = new PlantGenus();
        e.setName(dto.getName());
        e.setAuthor(dto.getAuthor());
        e.setYearDescribed(dto.getYearDescribed());
        e.setDescription(dto.getDescription());
        e.setFamily(family); // required
        return e;
    }

    public void merge(PlantGenus target, PlantGenusRequestDTO dto, PlantFamily family) {
        target.setName(dto.getName());
        target.setAuthor(dto.getAuthor());
        target.setYearDescribed(dto.getYearDescribed());
        target.setDescription(dto.getDescription());
        target.setFamily(family); // mantém o vínculo de família de forma segura
    }

    public PlantGenusResponseDTO toResponse(PlantGenus e) {
        PlantGenusResponseDTO out = new PlantGenusResponseDTO();
        out.setId(e.getId());
        out.setName(e.getName());
        out.setAuthor(e.getAuthor());
        out.setYearDescribed(e.getYearDescribed());
        out.setDescription(e.getDescription());
        out.setCreatedAt(e.getCreatedAt());
        if (e.getFamily() != null) {
            out.setFamilyId(e.getFamily().getId());
            out.setFamilyName(e.getFamily().getName());
        }
        return out;
    }
}
