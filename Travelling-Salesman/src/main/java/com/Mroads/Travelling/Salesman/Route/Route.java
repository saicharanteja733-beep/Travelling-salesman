package com.Mroads.Travelling.Salesman.Route;


import java.util.*;

import com.Mroads.Travelling.Salesman.model.City;

public class Route {
    private List<City> cities;
    private double distance;

    public Route(List<City> cities) {
        this.cities = new ArrayList<>(cities);
        Collections.shuffle(this.cities); // random initial route
        calculateDistance();
    }

    public Route(List<City> cities, boolean shuffle) {
        this.cities = new ArrayList<>(cities);
        if (shuffle) Collections.shuffle(this.cities);
        calculateDistance();
    }

    public void calculateDistance() {
        distance = 0;
        for (int i = 0; i < cities.size() - 1; i++) {
            distance += cities.get(i).distanceTo(cities.get(i + 1));
        }
        distance += cities.get(cities.size() - 1).distanceTo(cities.get(0)); // return to start
    }

    public double getDistance() {
        return distance;
    }

    public List<City> getCities() {
        return cities;
    }

    public static Route crossover(Route parent1, Route parent2) {
        int size = parent1.cities.size();
        Random rand = new Random();
        int start = rand.nextInt(size);
        int end = rand.nextInt(size - start) + start;

        List<City> childCities = new ArrayList<>(Collections.nCopies(size, null));
        for (int i = start; i <= end; i++)
            childCities.set(i, parent1.cities.get(i));

        int currentIndex = 0;
        for (City c : parent2.cities) {
            if (!childCities.contains(c)) {
                while (childCities.get(currentIndex) != null) currentIndex++;
                childCities.set(currentIndex, c);
            }
        }

        return new Route(childCities, false);
    }
    // Swap mutation
    public void mutate() {
        Random rand = new Random();
        int i = rand.nextInt(cities.size());
        int j = rand.nextInt(cities.size());
        Collections.swap(cities, i, j);
        calculateDistance();
    }
}
