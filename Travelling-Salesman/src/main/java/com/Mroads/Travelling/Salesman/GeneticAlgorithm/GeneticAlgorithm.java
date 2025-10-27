package com.Mroads.Travelling.Salesman.GeneticAlgorithm;

import java.util.*;

import com.Mroads.Travelling.Salesman.Route.Route;
import com.Mroads.Travelling.Salesman.model.City;

public class GeneticAlgorithm {
    private List<City> allCities;
    private int populationSize;
    private double mutationRate;
    private int generations;

    public GeneticAlgorithm(List<City> cities, int populationSize, double mutationRate, int generations) {
        this.allCities = cities;
        this.populationSize = populationSize;
        this.mutationRate = mutationRate;
        this.generations = generations;
    }

    public Route run() {
        List<Route> population = new ArrayList<>();
        for (int i = 0; i < populationSize; i++)
            population.add(new Route(allCities));

        Route best = population.get(0);

        for (int gen = 1; gen <= generations; gen++) {
            // sort by distance
            population.sort(Comparator.comparingDouble(Route::getDistance));
            if (population.get(0).getDistance() < best.getDistance())
                best = population.get(0);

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

            System.out.println("Generation " + gen + " Best Distance: " + best.getDistance());
        }

        return best;
    }
}
