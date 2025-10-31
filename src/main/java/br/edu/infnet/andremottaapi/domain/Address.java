package br.edu.infnet.andremottaapi.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "address")
public class Address {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(length = 20, nullable = false)
    private AddressType type;

    @NotBlank
    @Size(max = 120)
    private String street;

    @Size(max = 20)
    private String number;

    @Size(max = 80)
    private String complement;

    @Size(max = 80)
    private String district;

    @Size(max = 80)
    private String city;

    @Size(max = 2)
    private String state;

    @Size(max = 80)
    private String country;

    @Size(max = 20)
    private String zipCode;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "researcher_id", nullable = false)
    private Researcher researcher;

    public Address() {}

    public Address(Long id, AddressType type, String street, String number, String complement, String district, String city, String state, String country, String zipCode, Researcher researcher) {
        this.id = id;
        this.type = type;
        this.street = street;
        this.number = number;
        this.complement = complement;
        this.district = district;
        this.city = city;
        this.state = state;
        this.country = country;
        this.zipCode = zipCode;
        this.researcher = researcher;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public AddressType getType() { return type; }
    public void setType(AddressType type) { this.type = type; }
    public String getStreet() { return street; }
    public void setStreet(String street) { this.street = street; }
    public String getNumber() { return number; }
    public void setNumber(String number) { this.number = number; }
    public String getComplement() { return complement; }
    public void setComplement(String complement) { this.complement = complement; }
    public String getDistrict() { return district; }
    public void setDistrict(String district) { this.district = district; }
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
    public String getState() { return state; }
    public void setState(String state) { this.state = state; }
    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }
    public String getZipCode() { return zipCode; }
    public void setZipCode(String zipCode) { this.zipCode = zipCode; }
    public Researcher getResearcher() { return researcher; }
    public void setResearcher(Researcher researcher) { this.researcher = researcher; }
}
