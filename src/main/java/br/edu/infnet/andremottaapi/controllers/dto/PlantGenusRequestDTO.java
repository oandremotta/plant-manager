package br.edu.infnet.andremottaapi.controllers.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class PlantGenusRequestDTO {

    @NotBlank(message = "O nome do gênero é obrigatório.")
    @Size(max = 100, message = "O nome do gênero deve ter no máximo 100 caracteres.")
    private String name;

    @Size(max = 150, message = "O autor deve ter no máximo 150 caracteres.")
    private String author;

    private Integer yearDescribed;

    @Size(max = 255, message = "A descrição deve ter no máximo 255 caracteres.")
    private String description;

    @NotNull(message = "A família é obrigatória.")
    private Long familyId;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }
    public Integer getYearDescribed() { return yearDescribed; }
    public void setYearDescribed(Integer yearDescribed) { this.yearDescribed = yearDescribed; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public Long getFamilyId() { return familyId; }
    public void setFamilyId(Long familyId) { this.familyId = familyId; }
}
