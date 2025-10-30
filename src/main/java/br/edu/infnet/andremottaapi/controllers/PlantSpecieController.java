package br.edu.infnet.andremottaapi.controllers;

import br.edu.infnet.andremottaapi.domain.PlantSpecie;
import br.edu.infnet.andremottaapi.domain.service.PlantSpeciesService;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/plants-species")
public class PlantSpecieController {

    PlantSpeciesService plantSpeciesService;

    PlantSpecieController(PlantSpeciesService plantSpeciesService) {
        this.plantSpeciesService = plantSpeciesService;
    }

    @GetMapping
    public List<PlantSpecie> findAll(){
        return this.plantSpeciesService.findAll();
    }

    @PostMapping
    public PlantSpecie save(@RequestBody PlantSpecie plantSpecie){
        return this.plantSpeciesService.create(plantSpecie);
    }
}
