package org.example.pojoa.Ej6.model;

import java.util.Arrays;
import java.util.Objects;

public class Aeroline {
    private String name;
    private Flght[] flghts;

    public Aeroline(String name, Flght[] flghts) {
        this.name = name;
        this.flghts = flghts;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Flght[] getFlghts() {
        return flghts;
    }

    public void setFlghts(Flght[] flghts) {
        this.flghts = flghts;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Aeroline aeroline = (Aeroline) o;
        return Objects.equals(name, aeroline.name) && Objects.deepEquals(flghts, aeroline.flghts);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, Arrays.hashCode(flghts));
    }

    @Override
    public String toString() {
        return "Aeroline{" +
                "name='" + name + '\'' +
                ", Flys=" + Arrays.toString(flghts) +
                '}';
    }
}