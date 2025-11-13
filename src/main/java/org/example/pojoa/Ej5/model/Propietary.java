package org.example.pojoa.Ej5.model;

import java.util.Objects;

public class Propietary {
    private String nif;
    private String name;
    private String surName;

    public Propietary(String nif, String name, String surName) {
        this.nif = nif;
        this.name = name;
        this.surName = surName;
    }

    public String getNif() {
        return nif;
    }

    public void setNif(String nif) {
        this.nif = nif;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurName() {
        return surName;
    }

    public void setSurName(String surName) {
        this.surName = surName;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Propietary that = (Propietary) o;
        return Objects.equals(nif, that.nif) && Objects.equals(name, that.name) && Objects.equals(surName, that.surName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nif, name, surName);
    }

    @Override
    public String toString() {
        return "Propietary{" +
                "nif='" + nif + '\'' +
                ", name='" + name + '\'' +
                ", surName='" + surName + '\'' +
                '}';
    }
}
