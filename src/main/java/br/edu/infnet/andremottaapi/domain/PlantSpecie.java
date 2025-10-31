package br.edu.infnet.andremottaapi.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

@Entity
@Table(name = "plant_specie")
public class PlantSpecie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "O nome científico é obrigatório.")
    @Size(max = 100, message = "O nome científico deve ter no máximo 100 caracteres.")
    @Column(unique = true, nullable = false, length = 100)
    private String scientificName;

    @NotBlank(message = "O nome comum é obrigatório.")
    @Size(max = 100, message = "O nome comum deve ter no máximo 100 caracteres.")
    @Column(nullable = false, length = 100)
    private String commonName;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "family_id")
    private PlantFamily family;

    @NotNull(message = "O gênero é obrigatório.")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "genus_id", nullable = false)
    private PlantGenus genus;

    @Size(max = 80, message = "O tipo de solo deve ter no máximo 80 caracteres.")
    @Column(length = 80)
    private String soilType;

    @Size(max = 80, message = "A origem deve ter no máximo 80 caracteres.")
    @Column(length = 80)
    private String origin;

    @Size(max = 80, message = "O período de floração deve ter no máximo 80 caracteres.")
    @Column(length = 80)
    private String floweringPeriod;

    @NotNull(message = "A data de criação é obrigatória.")
    @PastOrPresent(message = "A data de criação deve ser atual ou anterior à data de hoje.")
    @Column(nullable = false)
    private LocalDate createdAt = LocalDate.now();

    @Size(max = 255, message = "A descrição deve ter no máximo 255 caracteres.")
    @Column(length = 255)
    private String description;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "author_id")
    private Researcher author;

    public PlantSpecie() {
    }

    public PlantSpecie(Long id, String scientificName, String commonName,
                       PlantFamily family, PlantGenus genus,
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

    public PlantFamily getFamily() {
        return family;
    }

    public void setFamily(PlantFamily family) {
        this.family = family;
    }

    public PlantGenus getGenus() {
        return genus;
    }

    public void setGenus(PlantGenus genus) {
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

    public Researcher getAuthor() {
        return author;
    }

    public void setAuthor(Researcher author) {
        this.author = author;
    }

    @Override
    public String toString() {
        return String.format(
                "Id: %d | Scientific Name: %s | Common Name: %s | Family: %s | Genus: %s | Author: %s",
                id,
                scientificName,
                commonName,
                family != null ? family.getName() : "-",
                genus != null ? genus.getName() : "-",
                author != null ? author.getName() : "-"
        );
    }
}
