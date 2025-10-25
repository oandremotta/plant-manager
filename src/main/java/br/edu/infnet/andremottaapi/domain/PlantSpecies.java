package br.edu.infnet.andremottaapi.domain;

import java.time.LocalDate;

public class PlantSpecies {
    private Long id;
    private String scientificName;
    private String commonName;
    private String family;
    private String genus;


    public PlantSpecies() {
    }

    public PlantSpecies(Long id, String scientificName, String commonName, String family, String genus,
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


    public String getSoilType() {
        return soilType;
    }

    public void setSoilType(String soilType) {
        this.soilType = soilType;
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

    //    private SunlightRequirement sunlightRequirement;
//    private WaterRequirement waterRequirement;
    private String soilType;
    private String origin;
    private String floweringPeriod;
    private LocalDate createdAt = LocalDate.now();
    private String description;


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
