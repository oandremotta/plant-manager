package br.edu.infnet.andremottaapi;

import br.edu.infnet.andremottaapi.domain.PlantFamily;
import br.edu.infnet.andremottaapi.domain.PlantGenus;
import br.edu.infnet.andremottaapi.domain.PlantSpecie;
import br.edu.infnet.andremottaapi.domain.service.PlantFamiliesService;
import br.edu.infnet.andremottaapi.domain.service.PlantGenusService;
import br.edu.infnet.andremottaapi.domain.service.PlantSpeciesService;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import java.io.BufferedReader;
import java.io.FileReader;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;

@Component
public class PlantSpeciesLoader implements ApplicationRunner {

    private final PlantSpeciesService plantSpeciesService;
    private final PlantFamiliesService plantFamiliesService;
    private final PlantGenusService plantGenusService;

    public PlantSpeciesLoader(PlantSpeciesService plantSpeciesService,
                              PlantFamiliesService plantFamiliesService,
                              PlantGenusService plantGenusService) {
        this.plantSpeciesService = plantSpeciesService;
        this.plantFamiliesService = plantFamiliesService;
        this.plantGenusService = plantGenusService;
    }

    @Override
    public void run(ApplicationArguments args) throws Exception {

        try (BufferedReader reader = new BufferedReader(
                new FileReader("plants-species-data.csv", StandardCharsets.UTF_8))) {

            String line = reader.readLine(); // cabeçalho
            line = reader.readLine();

            while (line != null) {
                String[] fields = line.split(";");

                if (fields.length < 9) {
                    System.out.println("⚠️ Linha inválida: " + line);
                    line = reader.readLine();
                    continue;
                }

                String familyName = fields[3].trim();
                String genusName = fields[4].trim();

                // busca ou cria família
                PlantFamily family = plantFamiliesService
                        .findByName(familyName)
                        .orElseGet(() -> plantFamiliesService.create(
                                new PlantFamily(null, familyName, "Desconhecido", null, null)
                        ));

                // busca ou cria gênero vinculado à família
                PlantGenus genus = plantGenusService
                        .findByName(genusName)
                        .orElseGet(() -> plantGenusService.create(
                                new PlantGenus(null, genusName, "Desconhecido", null, null, family)
                        ));

                // cria espécie
                PlantSpecie plantSpecies = new PlantSpecie(
                        Long.parseLong(fields[0].trim()),      // id
                        fields[1].trim(),                      // scientificName
                        fields[2].trim(),                      // commonName
                        family,
                        genus,
                        fields[5].trim(),                      // soilType
                        fields[6].trim(),                      // origin
                        fields[7].trim(),                      // floweringPeriod
                        LocalDate.now(),                       // createdAt
                        fields[8].trim()                       // description
                );

                plantSpeciesService.create(plantSpecies);

                line = reader.readLine();
            }

            System.out.println("✅ PlantSpeciesLoader finished!");
        }
    }
}
