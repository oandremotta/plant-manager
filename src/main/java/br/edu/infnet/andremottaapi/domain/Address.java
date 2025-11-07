package br.edu.infnet.andremottaapi.domain;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "address")
public class Address {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @JsonBackReference
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "researcher_id", nullable = false)
    private Researcher researcher;

    @Enumerated(EnumType.STRING)
    @Column(name = "type", length = 20, nullable = false)
    private AddressType type = AddressType.OUTRO;

    @Size(max = 120)
    @Column(name = "street", length = 120)
    private String street;

    @Size(max = 20)
    @Column(name = "number", length = 20)
    private String number;

    @Size(max = 80)
    @Column(name = "complement", length = 80)
    private String complement;

    @Size(max = 80)
    @Column(name = "district", length = 80)
    private String district;

    @Size(max = 80)
    @Column(name = "city", length = 80)
    private String city;

    @Size(max = 2)
    @Column(name = "state", length = 2)
    private String state;

    @Size(max = 60)
    @Column(name = "country", length = 60)
    private String country;

    @Size(max = 9)
    @Column(name = "zip_code", length = 9)
    private String zipCode;

    public Long getId() { return id; }
    public Researcher getResearcher() { return researcher; }
    public void setResearcher(Researcher researcher) { this.researcher = researcher; }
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
}
