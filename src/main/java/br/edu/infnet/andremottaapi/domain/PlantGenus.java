package br.edu.infnet.andremottaapi.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;
import java.util.List;

@Entity
public class PlantGenus {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "O nome do gênero é obrigatório.")
    @Size(max = 100, message = "O nome do gênero deve ter no máximo 100 caracteres.")
    @Column(unique = true)
    private String name;

    @Size(max = 150, message = "O autor deve ter no máximo 150 caracteres.")
    private String author;

    private Integer yearDescribed;

    @Size(max = 255, message = "A descrição deve ter no máximo 255 caracteres.")
    private String description;

    @NotNull(message = "A família é obrigatória.")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "family_id")
    private PlantFamily family;

    private LocalDate createdAt = LocalDate.now();

    @OneToMany(mappedBy = "genus", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PlantSpecie> species;

    public PlantGenus() {}

    public PlantGenus(Long id, String name, String author, Integer yearDescribed, String description, PlantFamily family) {
        this.id = id;
        this.name = name;
        this.author = author;
        this.yearDescribed = yearDescribed;
        this.description = description;
        this.family = family;
        this.createdAt = LocalDate.now();
    }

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

    public PlantFamily getFamily() { return family; }

    public void setFamily(PlantFamily family) { this.family = family; }

    public LocalDate getCreatedAt() { return createdAt; }

    public void setCreatedAt(LocalDate createdAt) { this.createdAt = createdAt; }

    public List<PlantSpecie> getSpecies() { return species; }

    public void setSpecies(List<PlantSpecie> species) { this.species = species; }

    @Override
    public String toString() {
        return String.format(
                "Id: %d | Genus: %s | Family: %s | Author: %s | Year: %d | Description: %s",
                id, name, family != null ? family.getName() : "-", author, yearDescribed, description
        );
    }
}
