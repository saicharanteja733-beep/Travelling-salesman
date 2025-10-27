package com.Mroads.Travelling.Salesman.model;

public class City {
    private int id;
    private double x;
    private double y;

    public City(int id, double x, double y) {
        this.id = id;
        this.x = x;
        this.y = y;
    }

    public double distanceTo(City city) {
        double dx = this.x - city.x;
        double dy = this.y - city.y;
        return Math.sqrt(dx*dx + dy*dy);
    }

    public int getId() {
        return id;
    }
}
