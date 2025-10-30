package br.edu.infnet.andremottaapi.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

@Entity
public class PlantSpecie {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @NotBlank(message = "O nome científico não pode estar em branco.")
    @Size(max = 100, message = "O nome científico deve ter no máximo 100 caracteres.")
    private String scientificName;

    @NotBlank(message = "O nome comum é obrigatório.")
    @Size(max = 100, message = "O nome comum deve ter no máximo 100 caracteres.")
    private String commonName;

    @Size(max = 80, message = "A família deve ter no máximo 80 caracteres.")
    private String family;

    @Size(max = 80, message = "O gênero deve ter no máximo 80 caracteres.")
    private String genus;

    @Size(max = 80, message = "O tipo de solo deve ter no máximo 80 caracteres.")
    private String soilType;

    @Size(max = 80, message = "A origem deve ter no máximo 80 caracteres.")
    private String origin;

    @Size(max = 80, message = "O período de floração deve ter no máximo 80 caracteres.")
    private String floweringPeriod;

    @NotNull(message = "A data de criação não pode ser nula.")
    @PastOrPresent(message = "A data de criação deve ser atual ou anterior à data de hoje.")
    private LocalDate createdAt = LocalDate.now();

    @Size(max = 255, message = "A descrição deve ter no máximo 255 caracteres.")
    private String description;

    public PlantSpecie() {
    }

    public PlantSpecie(Long id, String scientificName, String commonName, String family, String genus,
                       String soilType, String origin, String floweringPeriod,
                       LocalDate createdAt, String description) {
        this.id = id;
        this.scientificName = scientificName;
        this.commonName = commonName;
        this.family = family;
        this.genus = genus;
        this.soilType = soilType;
        this.origin = origin;
        this.floweringPeriod = floweringPeriod;
        this.createdAt = createdAt;
        this.description = description;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getScientificName() {
        return scientificName;
    }

    public void setScientificName(String scientificName) {
        this.scientificName = scientificName;
    }

    public String getCommonName() {
        return commonName;
    }

    public void setCommonName(String commonName) {
        this.commonName = commonName;
    }

    public String getFamily() {
        return family;
    }

    public void setFamily(String family) {
        this.family = family;
    }

    public String getGenus() {
        return genus;
    }

    public void setGenus(String genus) {
        this.genus = genus;
    }

    public String getSoilType() {
        return soilType;
    }

    public void setSoilType(String soilType) {
        this.soilType = soilType;
    }

    public String getOrigin() {
        return origin;
    }

    public void setOrigin(String origin) {
        this.origin = origin;
    }

    public String getFloweringPeriod() {
        return floweringPeriod;
    }

    public void setFloweringPeriod(String floweringPeriod) {
        this.floweringPeriod = floweringPeriod;
    }

    public LocalDate getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDate createdAt) {
        this.createdAt = createdAt;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return String.format(
                "Id: %d | Scientific Name: %s | Common Name: %s | Family: %s | Genus: %s | Soil Type: %s | Origin: %s | Flowering Period: %s | Created At: %s | Description: %s",
                id,
                scientificName,
                commonName,
                family,
                genus,
                soilType,
                origin,
                floweringPeriod,
                createdAt,
                description
        );
    }
}
