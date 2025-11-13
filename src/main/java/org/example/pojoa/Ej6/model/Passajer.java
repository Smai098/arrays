package org.example.pojoa.Ej6.model;

import java.util.Objects;

public class Passajer {
    private String nif;
    private String name;
    private String surName;
    private String seat;

    public Passajer(String nif, String name, String surName, String seat) {
        this.nif = nif;
        this.name = name;
        this.surName = surName;
        this.seat = seat;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getNif() {
        return nif;
    }

    public void setNif(String nif) {
        this.nif = nif;
    }

    public String getSurName() {
        return surName;
    }

    public void setSurName(String surName) {
        this.surName = surName;
    }

    public String getSeat() {
        return seat;
    }

    public void setSeat(String seat) {
        this.seat = seat;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Passajer passajer = (Passajer) o;
        return Objects.equals(nif, passajer.nif) && Objects.equals(name, passajer.name) && Objects.equals(surName, passajer.surName) && Objects.equals(seat, passajer.seat);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nif, name, surName, seat);
    }

    @Override
    public String toString() {
        return "Passajer{" +
                "nif='" + nif + '\'' +
                ", name='" + name + '\'' +
                ", surName='" + surName + '\'' +
                ", seat='" + seat + '\'' +
                '}';
    }
}

