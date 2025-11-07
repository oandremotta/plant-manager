package br.edu.infnet.andremottaapi.controllers.dto;

import java.time.LocalDate;

public class PlantGenusResponseDTO {

    private Long id;
    private String name;
    private String author;
    private Integer yearDescribed;
    private String description;
    private LocalDate createdAt;

    private Long familyId;
    private String familyName;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }
    public Integer getYearDescribed() { return yearDescribed; }
    public void setYearDescribed(Integer yearDescribed) { this.yearDescribed = yearDescribed; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public LocalDate getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDate createdAt) { this.createdAt = createdAt; }
    public Long getFamilyId() { return familyId; }
    public void setFamilyId(Long familyId) { this.familyId = familyId; }
    public String getFamilyName() { return familyName; }
    public void setFamilyName(String familyName) { this.familyName = familyName; }
}
