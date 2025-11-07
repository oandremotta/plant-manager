package br.edu.infnet.andremottaapi.controllers.dto;

import java.time.LocalDate;

public class PlantSpecieResponseDTO {

    private Long id;
    private String scientificName;
    private String commonName;
    private String soilType;
    private String origin;
    private String floweringPeriod;
    private LocalDate createdAt;
    private String description;

    private Long familyId;
    private String familyName;

    private Long genusId;
    private String genusName;

    private Long authorId;
    private String authorName;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getScientificName() { return scientificName; }
    public void setScientificName(String scientificName) { this.scientificName = scientificName; }
    public String getCommonName() { return commonName; }
    public void setCommonName(String commonName) { this.commonName = commonName; }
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
    public Long getFamilyId() { return familyId; }
    public void setFamilyId(Long familyId) { this.familyId = familyId; }
    public String getFamilyName() { return familyName; }
    public void setFamilyName(String familyName) { this.familyName = familyName; }
    public Long getGenusId() { return genusId; }
    public void setGenusId(Long genusId) { this.genusId = genusId; }
    public String getGenusName() { return genusName; }
    public void setGenusName(String genusName) { this.genusName = genusName; }
    public Long getAuthorId() { return authorId; }
    public void setAuthorId(Long authorId) { this.authorId = authorId; }
    public String getAuthorName() { return authorName; }
    public void setAuthorName(String authorName) { this.authorName = authorName; }
}
