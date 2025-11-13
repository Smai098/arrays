package org.example.pojoa.Ej6.model;

import java.util.Arrays;
import java.util.Objects;

public class Flght {

    private int number;
    private String origin;
    private String destination;
    private String door;
    private Passajer[] passajers;

    public Flght(int number, String origin, String destination, String door, Passajer[] passajers) {
        this.number = number;
        this.origin = origin;
        this.destination = destination;
        this.door = door;
        this.passajers = passajers;
    }

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    public String getOrigin() {
        return origin;
    }

    public void setOrigin(String origin) {
        this.origin = origin;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public String getDoor() {
        return door;
    }

    public void setDoor(String door) {
        this.door = door;
    }

    public Passajer[] getPassajers() {
        return passajers;
    }

    public void setPassajers(Passajer[] passajers) {
        this.passajers = passajers;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Flght fly = (Flght) o;
        return number == fly.number && Objects.equals(origin, fly.origin) && Objects.equals(destination, fly.destination) && Objects.equals(door, fly.door) && Objects.deepEquals(passajers, fly.passajers);
    }

    @Override
    public int hashCode() {
        return Objects.hash(number, origin, destination, door, Arrays.hashCode(passajers));
    }

    @Override
    public String toString() {
        return "Fly{" +
                "number=" + number +
                ", origin='" + origin + '\'' +
                ", destiny='" + destination + '\'' +
                ", door='" + door + '\'' +
                ", passajers=" + Arrays.toString(passajers) +
                '}';
    }
}
