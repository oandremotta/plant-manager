//package br.edu.infnet.andremottaapi;
//
//import br.edu.infnet.andremottaapi.domain.Address;
//import br.edu.infnet.andremottaapi.domain.AddressType;
//import br.edu.infnet.andremottaapi.domain.JobTitle;
//import br.edu.infnet.andremottaapi.domain.Researcher;
//import br.edu.infnet.andremottaapi.domain.service.AddressService;
//import br.edu.infnet.andremottaapi.domain.service.ResearcherService;
//import org.springframework.boot.ApplicationArguments;
//import org.springframework.boot.ApplicationRunner;
//import org.springframework.stereotype.Component;
//
//import java.io.BufferedReader;
//import java.io.FileReader;
//import java.math.BigDecimal;
//import java.nio.charset.StandardCharsets;
//import java.time.LocalDate;
//import java.util.HashMap;
//import java.util.Map;
//
//@Component
//public class ResearcherLoader implements ApplicationRunner {
//
//    private final ResearcherService researcherService;
//    private final AddressService addressService;
//
//    public ResearcherLoader(ResearcherService researcherService, AddressService addressService) {
//        this.researcherService = researcherService;
//        this.addressService = addressService;
//    }
//
//    @Override
//    public void run(ApplicationArguments args) throws Exception {
//        Map<String, Researcher> cacheByEmail = new HashMap<>();
//
//        try (BufferedReader reader = new BufferedReader(
//                new FileReader("researchers-data.csv", StandardCharsets.UTF_8))) {
//
//            String line = reader.readLine();
//            line = reader.readLine();
//
//            while (line != null) {
//                String[] f = line.split(";");
//                if (f.length < 16) {
//                    line = reader.readLine();
//                    continue;
//                }
//
//                String idStr = f[0].trim();
//                String name = f[1].trim();
//                String email = f[2].trim();
//                String institution = f[3].trim();
//                String country = f[4].trim();
//                String specialization = f[5].trim();
//                String orcid = f[6].trim();
//                String salaryStr = f[7].trim();
//                String jobTitleStr = f[8].trim();
//                String hireDateStr = f[9].trim();
//
//                String addrTypeStr = f[10].trim();
//                String street = f[11].trim();
//                String number = f[12].trim();
//                String complement = f[13].trim();
//                String district = f[14].trim();
//                String city = f[15].trim();
//                String state = f.length > 16 ? f[16].trim() : "";
//                String countryAddr = f.length > 17 ? f[17].trim() : "";
//                String zip = f.length > 18 ? f[18].trim() : "";
//
//                Researcher r = cacheByEmail.get(email);
//                if (r == null) {
//                    r = new Researcher();
//                    if (!idStr.isBlank()) {
//                        try {
//                            r.setId(Long.parseLong(idStr));
//                        } catch (NumberFormatException ignored) {
//                        }
//                    }
//                    r.setName(name);
//                    r.setEmail(email);
//                    r.setInstitution(institution.isEmpty() ? null : institution);
//                    r.setCountry(country.isEmpty() ? null : country);
//                    r.setSpecialization(specialization.isEmpty() ? null : specialization);
//                    r.setOrcid(orcid.isEmpty() ? null : orcid);
//
//                    if (!salaryStr.isBlank()) {
//                        try {
//                            r.setSalary(new BigDecimal(salaryStr.replace(",", ".")));
//                        } catch (Exception ignored) {
//                        }
//                    }
//
//                    JobTitle jobTitle = null;
//                    if (!jobTitleStr.isBlank()) {
//                        try {
//                            jobTitle = JobTitle.valueOf(jobTitleStr.trim().toUpperCase());
//                        } catch (IllegalArgumentException ignored) {
//                        }
//                    }
//                    r.setJobTitle(jobTitle);
//
//                    if (!hireDateStr.isBlank()) {
//                        try {
//                            r.setHireDate(LocalDate.parse(hireDateStr));
//                        } catch (Exception ignored) {
//                        }
//                    }
//
//                    r = researcherService.create(r);
//                    cacheByEmail.put(email, r);
//                }
//
//                AddressType addrType = AddressType.OUTRO;
//                if (!addrTypeStr.isBlank()) {
//                    try {
//                        addrType = AddressType.valueOf(addrTypeStr.trim().toUpperCase());
//                    } catch (IllegalArgumentException ignored) {
//                    }
//                }
//
//                Address addr = new Address();
//                addr.setType(addrType);
//                addr.setStreet(street.isEmpty() ? null : street);
//                addr.setNumber(number.isEmpty() ? null : number);
//                addr.setComplement(complement.isEmpty() ? null : complement);
//                addr.setDistrict(district.isEmpty() ? null : district);
//                addr.setCity(city.isEmpty() ? null : city);
//                addr.setState(state.isEmpty() ? null : state);
//                addr.setCountry(countryAddr.isEmpty() ? null : countryAddr);
//                addr.setZipCode(zip.isEmpty() ? null : zip);
//                addr.setResearcher(r);
//
//                addressService.create(addr);
//
//                line = reader.readLine();
//            }
//        }
//    }
//}
