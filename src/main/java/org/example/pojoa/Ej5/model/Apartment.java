package org.example.pojoa.Ej5.model;

import java.util.Arrays;
import java.util.Objects;

public class Apartment {

    private int plant;
    private String door;
    private Propietary[] propietaries;

    public Apartment(int plant, Propietary[] propietaries, String door) {
        this.plant = plant;
        this.propietaries = propietaries;
        this.door = door;
    }

    public int getPlant() {
        return plant;
    }

    public void setPlant(int plant) {
        this.plant = plant;
    }

    public String getDoor() {
        return door;
    }

    public void setDoor(String door) {
        this.door = door;
    }

    public Propietary[] getPropietaries() {
        return propietaries;
    }

    public void setPropietaries(Propietary[] propietaries) {
        this.propietaries = propietaries;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Apartment apartment = (Apartment) o;
        return plant == apartment.plant && Objects.equals(door, apartment.door) && Objects.deepEquals(propietaries, apartment.propietaries);
    }

    @Override
    public int hashCode() {
        return Objects.hash(plant, door, Arrays.hashCode(propietaries));
    }

    @Override
    public String toString() {
        return "Apartment{" +
                "plant=" + plant +
                ", door='" + door + '\'' +
                ", propietaries=" + Arrays.toString(propietaries) +
                '}';
    }
}
