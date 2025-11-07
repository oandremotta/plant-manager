package br.edu.infnet.andremottaapi.controllers.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;

public class PlantSpecieRequestDTO {

    @NotBlank(message = "O nome científico é obrigatório.")
    @Size(max = 100, message = "O nome científico deve ter no máximo 100 caracteres.")
    private String scientificName;

    @NotBlank(message = "O nome comum é obrigatório.")
    @Size(max = 100, message = "O nome comum deve ter no máximo 100 caracteres.")
    private String commonName;

    @NotNull(message = "A família é obrigatória.")
    private Long familyId;

    @NotNull(message = "O gênero é obrigatório.")
    private Long genusId;

    private String soilType;
    private String origin;
    private String floweringPeriod;
    private LocalDate createdAt;         // opcional (default hoje)
    private String description;

    private Long authorId;               // opcional

    public String getScientificName() { return scientificName; }
    public void setScientificName(String scientificName) { this.scientificName = scientificName; }
    public String getCommonName() { return commonName; }
    public void setCommonName(String commonName) { this.commonName = commonName; }
    public Long getFamilyId() { return familyId; }
    public void setFamilyId(Long familyId) { this.familyId = familyId; }
    public Long getGenusId() { return genusId; }
    public void setGenusId(Long genusId) { this.genusId = genusId; }
    public String getSoilType() { return soilType; }
    public void setSoilType(String soilType) { this.soilType = soilType; }
    public String getOrigin() { return origin; }
    public void setOrigin(String origin) { this.origin = origin; }
    public String getFloweringPeriod() { return floweringPeriod; }
    public void setFloweringPeriod(String floweringPeriod) { this.floweringPeriod = floweringPeriod; }
    public LocalDate getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDate createdAt) { this.createdAt = createdAt; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public Long getAuthorId() { return authorId; }
    public void setAuthorId(Long authorId) { this.authorId = authorId; }
}
