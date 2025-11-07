package br.edu.infnet.andremottaapi;

import br.edu.infnet.andremottaapi.clients.ViaCepFeignClient;
import br.edu.infnet.andremottaapi.clients.ViaCepResponse;
import br.edu.infnet.andremottaapi.domain.Address;
import br.edu.infnet.andremottaapi.domain.AddressType;
import br.edu.infnet.andremottaapi.domain.JobTitle;
import br.edu.infnet.andremottaapi.domain.Researcher;
import br.edu.infnet.andremottaapi.domain.service.AddressService;
import br.edu.infnet.andremottaapi.domain.service.ResearcherService;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import java.io.BufferedReader;
import java.io.FileReader;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;

@Component
public class ResearcherLoader implements ApplicationRunner {

    private final ResearcherService researcherService;
    private final AddressService addressService;
    private final ViaCepFeignClient viaCepFeignClient;

    public ResearcherLoader(ResearcherService researcherService,
                            AddressService addressService,
                            ViaCepFeignClient viaCepFeignClient) {
        this.researcherService = researcherService;
        this.addressService = addressService;
        this.viaCepFeignClient = viaCepFeignClient;
    }

    @Override
    public void run(ApplicationArguments args) throws Exception {
        Map<String, Researcher> cacheByEmail = new HashMap<>();
        try (BufferedReader reader = new BufferedReader(new FileReader("researchers-data.csv", StandardCharsets.UTF_8))) {
            String line = reader.readLine();
            line = reader.readLine();
            while (line != null) {
                String[] f = line.split(";");
                if (f.length < 16) {
                    line = reader.readLine();
                    continue;
                }

                String idStr = safe(f, 0);
                String name = safe(f, 1);
                String email = safe(f, 2);
                String institution = safe(f, 3);
                String nationality = safe(f, 4);
                String specialization = safe(f, 5);
                String orcid = safe(f, 6);
                String salaryStr = safe(f, 7);
                String jobTitleStr = safe(f, 8);
                String hireDateStr = safe(f, 9);

                String addrTypeStr = safe(f, 10);
                String addrNumber = safe(f, 11);
                String complement = safe(f, 12);
                String stateCsv = safe(f, 13);
                String countryCsv = safe(f, 14);
                String zipCsv = safe(f, 15);

                Researcher r = cacheByEmail.get(email);
                if (r == null) {
                    r = new Researcher();
                    if (!idStr.isBlank()) {
                        try {
                            r.setId(Long.parseLong(idStr));
                        } catch (Exception ignored) {
                        }
                    }
                    r.setName(name);
                    r.setEmail(email);
                    r.setInstitution(institution.isEmpty() ? null : institution);
                    r.setNationality(nationality.isEmpty() ? null : nationality);
                    r.setSpecialization(specialization.isEmpty() ? null : specialization);
                    r.setOrcid(orcid.isEmpty() ? null : orcid);
                    if (!salaryStr.isBlank()) {
                        try {
                            r.setSalary(new BigDecimal(salaryStr.replace(".", "").replace(",", ".")));
                        } catch (Exception ignored) {
                        }
                    }
                    JobTitle jobTitle = null;
                    if (!jobTitleStr.isBlank()) {
                        try {
                            jobTitle = JobTitle.valueOf(jobTitleStr.trim().toUpperCase());
                        } catch (Exception ignored) {
                        }
                    }
                    r.setJobTitle(jobTitle);
                    if (!hireDateStr.isBlank()) {
                        LocalDate parsed = tryParseDate(hireDateStr);
                        if (parsed != null) r.setHireDate(parsed);
                    }
                    r = researcherService.create(r);
                    cacheByEmail.put(email, r);
                }

                AddressType addrType = AddressType.OUTRO;
                if (!addrTypeStr.isBlank()) {
                    try {
                        addrType = AddressType.valueOf(addrTypeStr.trim().toUpperCase());
                    } catch (Exception ignored) {
                    }
                }

                Address addr = new Address();
                addr.setType(addrType);
                addr.setNumber(emptyAsNull(addrNumber));
                addr.setComplement(emptyAsNull(complement));
                addr.setState(emptyAsNull(stateCsv));
                addr.setCountry(emptyAsNull(countryCsv));
                addr.setZipCode(emptyAsNull(zipCsv));
                addr.setResearcher(r);

                if (!isNullOrBlank(addr.getZipCode())) {
                    String cep = onlyDigits(addr.getZipCode());
                    if (cep.length() == 8) {
                        ViaCepResponse v = viaCepFeignClient.findByCep(cep);
                        if (v != null) {
                            addr.setStreet(emptyAsNull(v.getLogradouro()));
                            if (isNullOrBlank(addr.getComplement()))
                                addr.setComplement(emptyAsNull(v.getComplemento()));
                            addr.setDistrict(emptyAsNull(v.getBairro()));
                            addr.setCity(emptyAsNull(v.getLocalidade()));
                            addr.setState(emptyAsNull(v.getUf()));
                            if (isNullOrBlank(addr.getCountry())) addr.setCountry("Brasil");
                            if (!isNullOrBlank(v.getCep())) addr.setZipCode(v.getCep());
                        }
                    }
                }

                addressService.create(addr);
                line = reader.readLine();
            }
        }
    }

    private static String safe(String[] a, int i) {
        if (a == null || i < 0 || i >= a.length) return "";
        String v = a[i];
        return v == null ? "" : v.trim();
    }

    private static boolean isNullOrBlank(String s) {
        return s == null || s.isBlank();
    }

    private static String emptyAsNull(String s) {
        return isNullOrBlank(s) ? null : s.trim();
    }

    private static String onlyDigits(String s) {
        return s == null ? "" : s.replaceAll("\\D", "");
    }

    private static LocalDate tryParseDate(String value) {
        String v = value.trim();
        try {
            return LocalDate.parse(v);
        } catch (Exception ignored) {
        }
        try {
            return LocalDate.parse(v, DateTimeFormatter.ofPattern("dd/MM/uuuu"));
        } catch (Exception ignored) {
        }
        try {
            return LocalDate.parse(v, DateTimeFormatter.ofPattern("dd-MM-uuuu"));
        } catch (Exception ignored) {
        }
        return null;
    }
}
