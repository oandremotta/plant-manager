package br.edu.infnet.andremottaapi.domain;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "plant_family")
public class PlantFamily {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "O nome da família é obrigatório.")
    @Size(max = 100, message = "O nome da família deve ter no máximo 100 caracteres.")
    @Column(unique = true, nullable = false, length = 100)
    private String name;

    @Size(max = 150, message = "O autor deve ter no máximo 150 caracteres.")
    @Column(length = 150)
    private String author;

    private Integer yearDescribed;

    @Size(max = 255, message = "A descrição deve ter no máximo 255 caracteres.")
    @Column(length = 255)
    private String description;

    @Column(nullable = false, updatable = false)
    private LocalDate createdAt;

    @OneToMany(mappedBy = "family", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference("family-genera")
    private List<PlantGenus> genera;

    @PrePersist
    public void onCreate() {
        if (createdAt == null) {
            createdAt = LocalDate.now();
        }
    }

    public PlantFamily() {}

    public PlantFamily(Long id, String name, String author, Integer yearDescribed, String description) {
        this.id = id;
        this.name = name;
        this.author = author;
        this.yearDescribed = yearDescribed;
        this.description = description;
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

    public LocalDate getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDate createdAt) { this.createdAt = createdAt; }

    public List<PlantGenus> getGenera() { return genera; }
    public void setGenera(List<PlantGenus> genera) { this.genera = genera; }

    @Override
    public String toString() {
        return String.format(
                "Id: %d | Family: %s | Author: %s | Year: %d | Description: %s",
                id, name, author, yearDescribed, description
        );
    }
}
