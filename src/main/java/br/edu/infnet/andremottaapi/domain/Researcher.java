package br.edu.infnet.andremottaapi.domain;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.LinkedHashSet;
import java.util.Set;

@Entity
@Table(name = "researcher")
public class Researcher extends Person {

    @Size(max = 19)
    @Column(unique = true)
    private String orcid;

    @Size(max = 120)
    private String specialization;

    @Size(max = 160)
    private String institution;

    @Size(max = 80)
    private String nationality;

    @PositiveOrZero
    @Digits(integer = 12, fraction = 2)
    @Column(precision = 14, scale = 2)
    private BigDecimal salary;

    @Enumerated(EnumType.STRING)
    @Column(length = 40)
    private JobTitle jobTitle;

    private LocalDate hireDate = LocalDate.now();

    @JsonManagedReference
    @OneToMany(mappedBy = "researcher", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private Set<Address> addresses = new LinkedHashSet<>();

    @JsonIgnore
    @OneToMany(mappedBy = "author", fetch = FetchType.LAZY)
    private Set<PlantSpecie> authoredSpecies = new LinkedHashSet<>();

    public Researcher() {}

    public Researcher(Long id, String name, String email, String password,
                      String institution, String specialization, String nationality,
                      String orcid, BigDecimal salary, JobTitle jobTitle) {
        super(id, name, email, password);
        this.institution = institution;
        this.specialization = specialization;
        this.nationality = nationality;
        this.orcid = orcid;
        this.salary = salary;
        this.jobTitle = jobTitle;
    }

    public String getOrcid() { return orcid; }
    public void setOrcid(String orcid) { this.orcid = orcid; }
    public String getSpecialization() { return specialization; }
    public void setSpecialization(String specialization) { this.specialization = specialization; }
    public String getInstitution() { return institution; }
    public void setInstitution(String institution) { this.institution = institution; }
    public String getNationality() { return nationality; }
    public void setNationality(String nationality) { this.nationality = nationality; }
    public BigDecimal getSalary() { return salary; }
    public void setSalary(BigDecimal salary) { this.salary = salary; }
    public JobTitle getJobTitle() { return jobTitle; }
    public void setJobTitle(JobTitle jobTitle) { this.jobTitle = jobTitle; }
    public LocalDate getHireDate() { return hireDate; }
    public void setHireDate(LocalDate hireDate) { this.hireDate = hireDate; }
    public Set<Address> getAddresses() { return addresses; }
    public void setAddresses(Set<Address> addresses) { this.addresses = addresses; }
    public Set<PlantSpecie> getAuthoredSpecies() { return authoredSpecies; }
    public void setAuthoredSpecies(Set<PlantSpecie> authoredSpecies) { this.authoredSpecies = authoredSpecies; }

    public void addAddress(Address address) {
        address.setResearcher(this);
        this.addresses.add(address);
    }

    public void removeAddress(Address address) {
        address.setResearcher(null);
        this.addresses.remove(address);
    }

    @Override
    public String toString() {
        return String.format(
                "Researcher: %s | Email: %s | Institution: %s | Job: %s | Salary: %s | ORCID: %s",
                getName(), getEmail(), institution, jobTitle, salary, orcid
        );
    }
}
