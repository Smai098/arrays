package org.example.pojoa.Ej5.model;

import java.util.Arrays;
import java.util.Objects;

public class Building {
    private String direction;
    private String municipality;
    private Apartment[] apartmens;

    public Building(String direction, String municipality, Apartment[] apartmens) {
        this.direction = direction;
        this.municipality = municipality;
        this.apartmens = apartmens;
    }

    public String getDirection() {
        return direction;
    }

    public void setDirection(String direction) {
        this.direction = direction;
    }

    public String getMunicipality() {
        return municipality;
    }

    public void setMunicipality(String municipality) {
        this.municipality = municipality;
    }

    @Override
    public String toString() {
        return "Building{" +
                "direction='" + direction + '\'' +
                ", municipality='" + municipality + '\'' +
                ", apartmens=" + Arrays.toString(apartmens) +
                '}';
    }

    public Apartment[] getApartmens() {
        return apartmens;
    }

    public void setApartmens(Apartment[] apartmens) {
        this.apartmens = apartmens;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Building building = (Building) o;
        return Objects.equals(direction, building.direction) && Objects.equals(municipality, building.municipality) && Objects.deepEquals(apartmens, building.apartmens);
    }

    @Override
    public int hashCode() {
        return Objects.hash(direction, municipality, Arrays.hashCode(apartmens));
    }
}
