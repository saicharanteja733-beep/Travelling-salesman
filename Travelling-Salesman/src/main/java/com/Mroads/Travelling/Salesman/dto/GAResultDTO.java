package com.Mroads.Travelling.Salesman.dto;
import java.util.List;

public class GAResultDTO {
    private List<CityInput> cities;

    public List<CityInput> getCities() { return cities; }
    public void setCities(List<CityInput> cities) { this.cities = cities; }

    public static class CityInput {
        private int id;
        private double x;
        private double y;

        public int getId() { return id; }
        public void setId(int id) { this.id = id; }

        public double getX() { return x; }
        public void setX(double x) { this.x = x; }

        public double getY() { return y; }
        public void setY(double y) { this.y = y; }
    }
}
