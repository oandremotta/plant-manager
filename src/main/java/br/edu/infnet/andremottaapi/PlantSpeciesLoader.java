package br.edu.infnet.andremottaapi;

import br.edu.infnet.andremottaapi.domain.PlantSpecies;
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

    public PlantSpeciesLoader(PlantSpeciesService plantSpeciesService) {
        this.plantSpeciesService = plantSpeciesService;
    }

    @Override
    public void run(ApplicationArguments args) throws Exception {

        try (BufferedReader reader = new BufferedReader(
                new FileReader("plants-species-data.csv", StandardCharsets.UTF_8))) {

            String line = reader.readLine();
            line = reader.readLine();

            while (line != null) {
                String[] fields = line.split(";");

                if (fields.length < 9) {
                    System.out.println("⚠️ Linha inválida: " + line);
                    line = reader.readLine();
                    continue;
                }

                PlantSpecies plantSpecies = new PlantSpecies(
                        Long.parseLong(fields[0].trim()),      // id
                        fields[1].trim(),                      // scientificName
                        fields[2].trim(),                      // commonName
                        fields[3].trim(),                      // family
                        fields[4].trim(),                      // genus
                        fields[5].trim(),                      // soilType
                        fields[6].trim(),                      // origin
                        fields[7].trim(),                      // floweringPeriod
                        LocalDate.now(),                       // createdAt
                        fields[8].trim()                       // description
                );

                this.plantSpeciesService.create(plantSpecies);

                line = reader.readLine();
            }

            System.out.println(this.plantSpeciesService.findAll());

            System.out.println("✅ PlantSpeciesLoader concluído!");
        }
    }
}
