package com.Mroads.Travelling.Salesman.controller;


import org.springframework.web.bind.annotation.*;
import java.util.*;
import java.util.stream.Collectors;

import com.Mroads.Travelling.Salesman.dto.GAResultDTO;
import com.Mroads.Travelling.Salesman.Route.Route;
import com.Mroads.Travelling.Salesman.model.City;

@RestController
@RequestMapping("/api/tsp")
@CrossOrigin(origins = "*")

public class TSPController {

    @PostMapping("/solve")
    public Map<String, Object> solveTSP(@RequestBody GAResultDTO request) {

        // Convert DTO to City model
        List<City> cities = request.getCities().stream()
                .map(c -> new City(c.getId(), c.getX(), c.getY()))
                .collect(Collectors.toList());

        // GA parameters
        int populationSize = 50;
        double mutationRate = 0.05;
        int generations = 100;

        List<Map<String, Object>> history = new ArrayList<>();
        Route best = null;

        List<Route> population = new ArrayList<>();
        for (int i = 0; i < populationSize; i++)
            population.add(new Route(cities));

        best = population.get(0);

        for (int gen = 1; gen <= generations; gen++) {
            population.sort(Comparator.comparingDouble(Route::getDistance));
            if (population.get(0).getDistance() < best.getDistance())
                best = population.get(0);

            // Save generation history
            Map<String, Object> gh = new HashMap<>();
            gh.put("generation", gen);
            gh.put("route", population.get(0).getCities().stream().map(City::getId).collect(Collectors.toList()));
            gh.put("distance", population.get(0).getDistance());
            history.add(gh);

            // Create new population
            List<Route> newPopulation = new ArrayList<>();
            newPopulation.add(best); // elitism

            Random rand = new Random();
            while (newPopulation.size() < populationSize) {
                Route parent1 = population.get(rand.nextInt(populationSize / 2));
                Route parent2 = population.get(rand.nextInt(populationSize / 2));
                Route child = Route.crossover(parent1, parent2);
                if (rand.nextDouble() < mutationRate)
                    child.mutate();
                newPopulation.add(child);
            }
            population = newPopulation;
        }

        // Prepare result
        Map<String, Object> result = new HashMap<>();
        Map<String, Object> bestMap = new HashMap<>();
        bestMap.put("generation", generations);
        bestMap.put("route", best.getCities().stream().map(City::getId).collect(Collectors.toList()));
        bestMap.put("distance", best.getDistance());

        result.put("best", bestMap);
        result.put("history", history);

        return result;
    }
}
